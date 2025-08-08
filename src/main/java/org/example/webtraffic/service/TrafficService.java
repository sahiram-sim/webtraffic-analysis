package org.example.webtraffic.service;

import lombok.RequiredArgsConstructor;
import org.example.webtraffic.dto.WebTrafficRequest;
import org.example.webtraffic.model.WebTraffic;
import org.example.webtraffic.repository.WebTrafficRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TrafficService {

    private final WebTrafficRepository trafficRepository;

    public Map<String, Object> getAnalytics(LocalDateTime start, LocalDateTime end) {
        Map<String, Object> result = new HashMap<>();

        // Record time before quarterly query
        long startQuarterly = System.currentTimeMillis();
        var quarterlySessions = trafficRepository.getQuarterlySessions(start, end);
        long endQuarterly = System.currentTimeMillis();
        long quarterlyTimeTaken = endQuarterly - startQuarterly;

        // Record time before annual query
        long startAnnual = System.currentTimeMillis();
        var annualAverages = trafficRepository.getAnnualAverageDuration(start, end);
        long endAnnual = System.currentTimeMillis();
        long annualTimeTaken = endAnnual - startAnnual;

        // Put analytics results
        result.put("quarterlySessions", mapResult(quarterlySessions));
        result.put("annualAverageDuration", mapResult(annualAverages));

        // Put query execution times (in ms)
        result.put("timeTakenQuarterly in Ms", quarterlyTimeTaken);
        result.put("timeTakenAnnual in Ms", annualTimeTaken);

        return result;
    }


    private List<Map<String, Object>> mapResult(List<Object[]> rawData) {
        return rawData.stream().map(row -> {
            Map<String, Object> map = new HashMap<>();
            map.put("bucket", row[0].toString());
            map.put("value", row[1]);
            return map;
        }).toList();
    }

    public void saveTraffic(WebTrafficRequest request) {
        WebTraffic traffic = WebTraffic.builder()
                .userId(request.getUserId())
                .pageUrl(request.getPageUrl())
                .sessionDuration(request.getSessionDuration())
                .timestamp(request.getTimestamp())
                .build();

        trafficRepository.save(traffic);
    }

}
