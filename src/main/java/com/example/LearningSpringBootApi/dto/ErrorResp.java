package com.example.LearningSpringBootApi.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class ErrorResp {
    private String message;
    private int status;
    private LocalDateTime localDateTime;
    private String path;
    private String serverName;
    private Map<String, String> errors;


    public ErrorResp(String message, int status, LocalDateTime localDateTime, String path , String serverName, Map<String, String> errors)   {
        this.message = message;
        this.status = status;
        this.localDateTime = localDateTime;
        this.path = path;
        this.serverName = serverName;
        this.errors = errors;
    }

    public String getMessage() {
        return message;
    }

    public int getStatus() {
        return status;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public String getPath() {
        return path;
    }

    public String getServerName() {
        return serverName;
    }

    public Map<String, String> getErrors() {
        return errors;
    }
}
