package com.example.LearningSpringBootApi.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.LearningSpringBootApi.dto.ErrorResp;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResp> handleValidationError(MethodArgumentNotValidException exception, HttpServletRequest httpServletRequest)
    {
        Map<String, String> errors = new HashMap<>();

        exception.getBindingResult().getFieldErrors().forEach( (error) ->  {
            errors.put(error.getField(), error.getDefaultMessage());
        });



        ErrorResp errorResp = new ErrorResp(" VALIDATION FAILED", HttpStatus.BAD_REQUEST.value(), LocalDateTime.now(), httpServletRequest.getRequestURI(), httpServletRequest.getServerName(), errors);

        return ResponseEntity.badRequest().body(errorResp);
    }

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<ErrorResp> handleEmployeeException(EmployeeNotFoundException enf, HttpServletRequest httpServletRequest)
    {
        ErrorResp err = new ErrorResp(enf.getMessage(), HttpStatus.NOT_FOUND.value(), LocalDateTime.now(), httpServletRequest.getRequestURI(), httpServletRequest.getServerName(), null);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err);
    }


    @ExceptionHandler(DepartmentNotFoundException.class)
    public ResponseEntity<ErrorResp> handleDepartmentException(DepartmentNotFoundException dnf, HttpServletRequest httpServletRequest)
    {
        ErrorResp err = new ErrorResp(dnf.getMessage(), HttpStatus.NOT_FOUND.value(), LocalDateTime.now(), httpServletRequest.getRequestURI(), httpServletRequest.getServerName(), null);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResp> illigalArgument(IllegalArgumentException e, HttpServletRequest httpServletRequest)
    {
   
        Map<String, String> errors = new HashMap<>();
        errors.put(e.getLocalizedMessage(),null);
            ErrorResp errorResp = new ErrorResp("ILLIGAL ARGUMENT", HttpStatus.BAD_REQUEST.value(),LocalDateTime.now(), httpServletRequest.getRequestURI(), httpServletRequest.getServerName(), errors);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResp);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<String> badCredentialsException(BadCredentialsException  e, HttpServletRequest httpServletRequest )
    {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body("Invalid username or password");
    }
}
