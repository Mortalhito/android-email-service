package com.example.emailservice.client.model;

public class ApiResponse {
    private String result;

    public ApiResponse() {}

    public ApiResponse(String result) {
        this.result = result;
    }

    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }

}