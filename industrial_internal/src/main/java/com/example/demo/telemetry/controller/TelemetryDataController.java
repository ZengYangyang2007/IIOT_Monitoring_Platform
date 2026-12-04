
package com.example.demo.telemetry.controller;

import com.example.demo.telemetry.dto.QualityStatistics;
import com.example.demo.telemetry.entity.TelemetryData;
import com.example.demo.telemetry.service.TelemetryDataService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/telemetry")
@CrossOrigin(origins = "*")
public class TelemetryDataController {

    private final TelemetryDataService telemetryDataService;

    public TelemetryDataController(TelemetryDataService telemetryDataService) {
        this.telemetryDataService = telemetryDataService;
    }

    // 上传设备数据
    @PostMapping
    public TelemetryData saveTelemetry(
            @RequestParam Long sensorId,
            @RequestParam BigDecimal value) {

        return telemetryDataService.saveTelemetry(sensorId, value);
    }

    // 查询全部数据
    @GetMapping
    public List<TelemetryData> getAllTelemetry() {
        return telemetryDataService.getAllTelemetry();
    }

    // 根据传感器查询数据
    @GetMapping("/sensor/{sensorId}")
    public List<TelemetryData> getTelemetryBySensorId(
            @PathVariable Long sensorId) {
        return telemetryDataService.getTelemetryBySensorId(sensorId);
    }

    // 查询最新数据
    @GetMapping("/sensor/{sensorId}/latest")
    public TelemetryData getLatestTelemetry(
            @PathVariable Long sensorId) {
        return telemetryDataService.getLatestTelemetry(sensorId);
    }

    // 查询最近20条数据
    @GetMapping("/sensor/{sensorId}/recent")
    public List<TelemetryData> getRecentTelemetry(
            @PathVariable Long sensorId) {
        return telemetryDataService.getRecentTelemetry(sensorId);
    }

    // 数据质量统计接口
    @GetMapping("/quality-statistics")
    public QualityStatistics getQualityStatistics() {
        return telemetryDataService.getQualityStatistics();
    }
}
