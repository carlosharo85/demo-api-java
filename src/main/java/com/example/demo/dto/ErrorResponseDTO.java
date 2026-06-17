package com.example.demo.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

public class ErrorResponseDTO {
    private Integer status;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timeDate;
    private List<String> errors;


    public ErrorResponseDTO(Integer status, LocalDateTime timeDate, List<String> errors) {
        this.status = status;
        this.timeDate = timeDate;
        this.errors = errors;
    }


    public Integer getStatus() { return this.status; }
    public LocalDateTime getTimeDate() { return this.timeDate; }
    public List<String> getErrors() { return this.errors; };
}
