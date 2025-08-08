package org.example.webtraffic.service;

import org.example.webtraffic.repository.WebTrafficRepository;
import org.knowm.xchart.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class ChartRunner implements CommandLineRunner {

    private final WebTrafficRepository repository;

    public ChartRunner(WebTrafficRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        LocalDateTime start = LocalDateTime.of(2010, 1, 1, 0, 0);
        LocalDateTime end = LocalDateTime.now();

        // Fetch annual data
        List<Object[]> results = repository.getAnnualAverageDuration(start, end);

        List<Integer> years = new ArrayList<>();
        List<Double> avgDurations = new ArrayList<>();

        for (Object[] row : results) {
            LocalDateTime bucket = (LocalDateTime) row[0];
            Double avg = ((Number) row[1]).doubleValue();
            years.add(bucket.getYear());
            avgDurations.add(avg);
        }

        // Create the scatter chart
        XYChart chart = new XYChartBuilder()
                .width(800)
                .height(600)
                .title("Annual Average Session Duration")
                .xAxisTitle("Year")
                .yAxisTitle("Avg Duration (seconds)")
                .build();

        chart.addSeries("Data", years, avgDurations);

        // Show chart in a window
        new SwingWrapper<>(chart).displayChart();

        // Or save as image
        try {
            BitmapEncoder.saveBitmap(chart, "./annual_avg_duration", BitmapEncoder.BitmapFormat.PNG);
            System.out.println("Chart saved to annual_avg_duration.png");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
