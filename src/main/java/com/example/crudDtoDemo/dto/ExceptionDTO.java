package com.example.crudDtoDemo.dto;

import java.time.LocalDateTime;

public class ExceptionDTO {

    private LocalDateTime timestamp;
    private String error;
    private String message;
    private String path;
    private int errorCode;

    public ExceptionDTO(LocalDateTime timestamp, String error, String message, String path, int errorCode) {
        this.timestamp = timestamp;
        this.error = error;
        this.message = message;
        this.path = path;
        this.errorCode = errorCode;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public int getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }
}
