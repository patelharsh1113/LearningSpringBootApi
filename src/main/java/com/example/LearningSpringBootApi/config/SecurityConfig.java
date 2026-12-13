
package com.example.LearningSpringBootApi.config;

import com.example.LearningSpringBootApi.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
// Enables method-level authorization annotations such as @PreAuthorize.
@EnableMethodSecurity
public class SecurityConfig {


    // Demo accounts are stored in memory; replace this with a persistent user store for production.
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {

        UserDetails normalUser = User.builder()
                .username("harsh")
                .password(passwordEncoder.encode("user123"))
                .roles("USER")
                .build();

        UserDetails adminUser = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin123"))
                .roles("USER", "ADMIN")
                .build();

        return new InMemoryUserDetailsManager(normalUser, adminUser);
    }

    // Hashes configured passwords before they are stored or compared.
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtAuthenticationFilter jwtAuthenticationFilter) throws Exception {

        http
                // CSRF protection is disabled because this API uses stateless credentials, not browser cookies.
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // Public endpoint.
                        .requestMatchers("/hello").permitAll()
                        // Requires a valid authenticated user.
                        .requestMatchers("/debug/auth").authenticated()
                        // Authentication endpoints must be accessible before sign-in.
                        .requestMatchers("/auth/**").permitAll()
                        // Only users with the ADMIN role can access admin endpoints.
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        // Protect every route not explicitly permitted above.
                        .anyRequest().authenticated()
                )
                // Allows username/password authentication in addition to the JWT login flow.
                .httpBasic(Customizer.withDefaults())
                // Inspect JWTs before Spring Security's username/password authentication.
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                )
                // Clients must send credentials or a bearer token with each request; no login session is stored.
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                );

        return http.build();
    }

    // Exposes Spring Security's configured authentication manager for authentication services.
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration) throws Exception {

        return configuration.getAuthenticationManager();
    }
}
