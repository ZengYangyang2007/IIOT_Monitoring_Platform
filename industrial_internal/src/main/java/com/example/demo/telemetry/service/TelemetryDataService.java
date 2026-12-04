
package com.example.demo.telemetry.service;

import com.example.demo.sensor.entity.Sensor;
import com.example.demo.sensor.repository.SensorRepository;
import com.example.demo.telemetry.dto.QualityStatistics;
import com.example.demo.telemetry.entity.TelemetryData;
import com.example.demo.telemetry.repository.TelemetryDataRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TelemetryDataService {

    private final TelemetryDataRepository telemetryDataRepository;
    private final SensorRepository sensorRepository;

    public TelemetryDataService(
            TelemetryDataRepository telemetryDataRepository,
            SensorRepository sensorRepository) {
        this.telemetryDataRepository = telemetryDataRepository;
        this.sensorRepository = sensorRepository;
    }

    public TelemetryData saveTelemetry(Long sensorId, BigDecimal measurementValue) {

        Sensor sensor = sensorRepository.findById(sensorId)
                .orElseThrow(() ->
                        new RuntimeException("传感器不存在，ID：" + sensorId));

        TelemetryData telemetryData = new TelemetryData();

        telemetryData.setSensor(sensor);
        telemetryData.setMeasurementValue(measurementValue);
        telemetryData.setCollectedAt(LocalDateTime.now());
        telemetryData.setDataSource("SIMULATED");

        checkDataQuality(telemetryData);

        return telemetryDataRepository.save(telemetryData);
    }

    // 数据质量检测
    private void checkDataQuality(TelemetryData data) {

        BigDecimal value = data.getMeasurementValue();

        BigDecimal minValid = new BigDecimal("-20");
        BigDecimal maxValid = new BigDecimal("100");

        BigDecimal minNormal = new BigDecimal("30");
        BigDecimal maxNormal = new BigDecimal("45");

        if (value.compareTo(minValid) < 0
                || value.compareTo(maxValid) > 0) {

            data.setQualityStatus("INVALID");
            data.setQualityMessage("温度超出合理范围（-20～100℃）");

        } else if (value.compareTo(minNormal) < 0
                || value.compareTo(maxNormal) > 0) {

            data.setQualityStatus("OUT_OF_RANGE");
            data.setQualityMessage("温度超出设备业务范围（30～45℃）");

        } else {

            data.setQualityStatus("NORMAL");
            data.setQualityMessage("数据正常");
        }
    }

    // 查询全部数据
    public List<TelemetryData> getAllTelemetry() {
        return telemetryDataRepository.findAll();
    }

    // 根据传感器查询数据
    public List<TelemetryData> getTelemetryBySensorId(Long sensorId) {
        return telemetryDataRepository.findBySensorId(sensorId);
    }

    // 查询最新数据
    public TelemetryData getLatestTelemetry(Long sensorId) {
        return telemetryDataRepository
                .findFirstBySensorIdOrderByCollectedAtDesc(sensorId)
                .orElse(null);
    }

    // 查询最近20条数据
    public List<TelemetryData> getRecentTelemetry(Long sensorId) {
        return telemetryDataRepository
                .findTop20BySensorIdOrderByCollectedAtDesc(sensorId);
    }

    // 统计数据质量
    public QualityStatistics getQualityStatistics() {

        QualityStatistics statistics = new QualityStatistics();

        long total = telemetryDataRepository.count();

        long normal = telemetryDataRepository.countByQualityStatus("NORMAL");

        long outOfRange = telemetryDataRepository.countByQualityStatus("OUT_OF_RANGE");

        long invalid = telemetryDataRepository.countByQualityStatus("INVALID");

        statistics.setTotalCount(total);
        statistics.setNormalCount(normal);
        statistics.setOutOfRangeCount(outOfRange);
        statistics.setInvalidCount(invalid);

        // 合格率 = 正常数据数量 / 总数据数量 × 100%
        double rate = total == 0
                ? 0
                : normal * 100.0 / total;

        statistics.setQualifiedRate(
                Math.round(rate * 100.0) / 100.0
        );

        return statistics;
    }
}
