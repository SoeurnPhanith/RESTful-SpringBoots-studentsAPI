package com.example.student_api.utils;

public class ApiRespone <T> {
    private boolean respone;
    private String message;
    private T data;

    public ApiRespone(boolean respone, String message, T data) {
        this.respone = respone;
        this.message = message;
        this.data = data;
    }

    public ApiRespone () {}

    public boolean isRespone() {
        return respone;
    }

    public void setRespone(boolean respone) {
        this.respone = respone;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
