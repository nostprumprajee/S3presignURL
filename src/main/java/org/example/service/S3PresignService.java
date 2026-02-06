package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.config.AwsProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest;
import software.amazon.awssdk.services.s3.presigner.model.PresignedGetObjectRequest;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class S3PresignService {
    private final S3Presigner presigner;
    private final AwsProperties props;

    @Value("${aws.s3.bucket}")
    private String bucket;

    public String generateViewUrl(String key) {
        GetObjectRequest objectRequest = GetObjectRequest.builder()
                .bucket(props.getS3().getBucket())
                .key(key)
                .responseContentDisposition("inline")
                .build();

        GetObjectPresignRequest presignRequest = GetObjectPresignRequest.builder()
                .signatureDuration(Duration.ofMinutes(10))
                .getObjectRequest(objectRequest)
                .build();

        PresignedGetObjectRequest presigned = presigner.presignGetObject(presignRequest);
        return presigned.url().toString();
    }

    public String generateDownloadUrl(String key, String filename) {

        GetObjectRequest objectRequest = GetObjectRequest.builder()
                .bucket(props.getS3().getBucket())
                .key(key)
                .responseContentDisposition("attachment; filename=\"" + filename + "\"")
                .build();

        GetObjectPresignRequest presignRequest = GetObjectPresignRequest.builder()
                .signatureDuration(Duration.ofMinutes(10))
                .getObjectRequest(objectRequest)
                .build();

        return presigner.presignGetObject(presignRequest)
                .url()
                .toString();
    }
}
