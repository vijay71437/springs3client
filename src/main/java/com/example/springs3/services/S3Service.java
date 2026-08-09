package com.example.springs3.services;

import com.example.springs3.config.S3config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;

@Service
public class S3Service {

    private final S3Client s3Client;

    @Value("${aws.s3.bucket-name}")
    private String bucketName;

    public S3Service(S3Client s3Client){
        this.s3Client=s3Client;
    }

    public String uploadFile(MultipartFile file) throws IOException{
        String filename=file.getOriginalFilename();
        PutObjectRequest request=PutObjectRequest.builder()
                .bucket(bucketName)
                .key(filename)
                .contentType(file.getContentType())
                .build();
        s3Client.putObject(request, RequestBody.fromBytes(file.getBytes()));
        return "Uploaded successfully "+filename;
    }

    public byte[] downloadFile(String filename){
        GetObjectRequest request=GetObjectRequest.builder()
                .bucket(bucketName)
                .key(filename)
                .build();
        return s3Client.getObjectAsBytes(request).asByteArray();
    }
}
