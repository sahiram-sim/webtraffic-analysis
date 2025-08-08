package org.example.webtraffic.repository;

import org.example.webtraffic.model.WebTraffic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface WebTrafficRepository extends JpaRepository<WebTraffic, Long> {

    // Quarterly session count
    @Query(value = """
        SELECT time_bucket('3 months', timestamp) AS bucket,
               COUNT(*) AS session_count
        FROM web_traffic
        WHERE timestamp BETWEEN :start AND :end
        GROUP BY bucket
        ORDER BY bucket;
        """, nativeQuery = true)
    List<Object[]> getQuarterlySessions(LocalDateTime start, LocalDateTime end);

    // Annual average session duration
    @Query(value = """
        SELECT time_bucket('1 year', timestamp) AS bucket,
               AVG(session_duration) AS avg_duration
        FROM web_traffic
        WHERE timestamp BETWEEN :start AND :end
        GROUP BY bucket
        ORDER BY bucket;
        """, nativeQuery = true)
    List<Object[]> getAnnualAverageDuration(LocalDateTime start, LocalDateTime end);


    // Year vs number of records (for scatter plot)
    @Query(value = """
        SELECT EXTRACT(YEAR FROM timestamp) AS year,
               COUNT(*) AS record_count
        FROM web_traffic
        GROUP BY year
        ORDER BY year;
        """, nativeQuery = true)
    List<Object[]> getYearlyRecordCounts();
}
