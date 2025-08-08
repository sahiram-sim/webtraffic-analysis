package org.example.webtraffic.controller;

import lombok.RequiredArgsConstructor;
import org.example.webtraffic.dto.WebTrafficRequest;
import org.example.webtraffic.service.ChartService;
import org.example.webtraffic.service.TrafficService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/traffic")
@RequiredArgsConstructor
public class TrafficController {

    private final TrafficService trafficService;
    private final ChartService chartService;

    @GetMapping("/analytics")
    public Map<String, Object> getTrafficAnalytics(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return trafficService.getAnalytics(start, end);
    }

    @PostMapping("/add")
    public String addTraffic(@RequestBody WebTrafficRequest request) {
        trafficService.saveTraffic(request);
        return "Traffic data saved successfully";
    }

    @GetMapping("/yearly-counts")
    public List<Map<String, Object>> getYearlyCounts() {
        return chartService.getYearlyRecordCounts();
    }
}
