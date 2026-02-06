package org.example.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsSessionCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;

@Configuration
@RequiredArgsConstructor
public class AwsConfig {

    private final AwsProperties props;

    @Bean
    public S3Presigner s3Presigner() {

        AwsSessionCredentials sessionCredentials = AwsSessionCredentials.create(
                props.getCredentials().getAccessKey(),
                props.getCredentials().getSecretKey(),
                props.getCredentials().getSessionToken()
        );

        return S3Presigner.builder()
                .region(Region.of(props.getRegion()))
                .credentialsProvider(StaticCredentialsProvider.create(sessionCredentials))
                .build();
    }
}
