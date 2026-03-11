package com.jsp.esop.Esop.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


public class AppResponseDto {
    private String statusCode;
    private String errorMessage;
    private String status;

    public AppResponseDto(String statusCode, String errorMessage, String status, Object data) {
        this.data = data;
        this.errorMessage = errorMessage;
        this.status = status;
        this.statusCode = statusCode;
    }

    private Object data;

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }
}
