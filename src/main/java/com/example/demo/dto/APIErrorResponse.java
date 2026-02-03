package com.example.demo.dto;

public class APIErrorResponse {
    private String message;
    private int code;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public APIErrorResponse(String message, int code) {
        this.message = message;
        this.code = code;
    }
}
