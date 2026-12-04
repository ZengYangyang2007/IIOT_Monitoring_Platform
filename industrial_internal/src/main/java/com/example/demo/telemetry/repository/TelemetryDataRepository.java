
package com.example.demo.telemetry.repository;

import com.example.demo.telemetry.entity.TelemetryData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TelemetryDataRepository extends JpaRepository<TelemetryData, Long> {

    List<TelemetryData> findBySensorId(Long sensorId);

    List<TelemetryData> findBySensorIdOrderByCollectedAtDesc(Long sensorId);

    Optional<TelemetryData> findFirstBySensorIdOrderByCollectedAtDesc(Long sensorId);

    List<TelemetryData> findTop20BySensorIdOrderByCollectedAtDesc(Long sensorId);

    // 统计不同质量状态的数据数量
    long countByQualityStatus(String qualityStatus);
}
