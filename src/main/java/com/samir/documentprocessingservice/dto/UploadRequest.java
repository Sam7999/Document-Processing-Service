package com.samir.documentprocessingservice.dto;

import lombok.Data;

@Data
public class UploadRequest {
    private String customerId;
    private String fileName;
    private String document; // base64
}