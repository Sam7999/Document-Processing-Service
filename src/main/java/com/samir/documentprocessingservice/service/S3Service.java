package com.samir.documentprocessingservice.service;

import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
@Service
public class S3Service {
    private final S3Client s3Client = S3Client.builder()
            .region(Region.US_EAST_2)
            .build();

    private final String bucketName = "samir-bucket-docs";

    public String uploadFile(String fileName, byte[] content) {

        PutObjectRequest request = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(fileName)
                .build();

        s3Client.putObject(request, RequestBody.fromBytes(content));

        return "s3://" + bucketName + "/" + fileName;
    }
}
