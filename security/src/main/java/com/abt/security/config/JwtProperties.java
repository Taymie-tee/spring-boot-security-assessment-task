package com.abt.security.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;

@Data
@ComponentScan
@ConfigurationProperties("security.jwt")
public class JwtProperties {

    private String secret;
    private long expirationMinutes;
}
