package org.example.webtraffic.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class WebTrafficRequest {
    private String userId;
    private String pageUrl;
    private int sessionDuration;
    private LocalDateTime timestamp;
}
