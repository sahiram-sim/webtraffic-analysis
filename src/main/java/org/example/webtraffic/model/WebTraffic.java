package org.example.webtraffic.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "web_traffic")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WebTraffic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String pageUrl;
    private String userId;
    private double sessionDuration; // in minutes

    private LocalDateTime timestamp;
}
