package org.example.webtraffic.service;

import lombok.RequiredArgsConstructor;
import org.example.webtraffic.repository.WebTrafficRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class ChartService {

    private final WebTrafficRepository repository;

    public List<Map<String, Object>> getYearlyRecordCounts() {
        List<Object[]> rawData = repository.getYearlyRecordCounts();
        List<Map<String, Object>> result = new ArrayList<>();

        for (Object[] row : rawData) {
            Map<String, Object> map = new HashMap<>();
            map.put("year", ((Number) row[0]).intValue());
            map.put("count", ((Number) row[1]).longValue());
            result.add(map);
        }
        return result;
    }
}
