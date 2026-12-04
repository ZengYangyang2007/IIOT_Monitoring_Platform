
package com.example.demo.telemetry.entity;

import com.example.demo.sensor.entity.Sensor;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "telemetry_data")
public class TelemetryData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 关联传感器
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sensor_id", nullable = false)
    private Sensor sensor;

    // 采集数值
    @Column(name = "measurement_value", nullable = false, precision = 12, scale = 4)
    private BigDecimal measurementValue;

    // 采集时间
    @Column(name = "collected_at", nullable = false)
    private LocalDateTime collectedAt;

    // 数据质量状态
    @Column(name = "quality_status", length = 30)
    private String qualityStatus = "NORMAL";

    // 数据质量检测说明
    @Column(name = "quality_message", length = 255)
    private String qualityMessage;

    // 数据来源
    @Column(name = "data_source", length = 30)
    private String dataSource = "SIMULATED";

    public TelemetryData() {}

    @PrePersist
    protected void onCreate() {
        if (collectedAt == null) {
            collectedAt = LocalDateTime.now();
        }
    }

    public Long getId() {
        return id;
    }

    public Sensor getSensor() {
        return sensor;
    }

    public void setSensor(Sensor sensor) {
        this.sensor = sensor;
    }

    public BigDecimal getMeasurementValue() {
        return measurementValue;
    }

    public void setMeasurementValue(BigDecimal measurementValue) {
        this.measurementValue = measurementValue;
    }

    public LocalDateTime getCollectedAt() {
        return collectedAt;
    }

    public void setCollectedAt(LocalDateTime collectedAt) {
        this.collectedAt = collectedAt;
    }

    public String getQualityStatus() {
        return qualityStatus;
    }

    public void setQualityStatus(String qualityStatus) {
        this.qualityStatus = qualityStatus;
    }

    public String getQualityMessage() {
        return qualityMessage;
    }

    public void setQualityMessage(String qualityMessage) {
        this.qualityMessage = qualityMessage;
    }

    public String getDataSource() {
        return dataSource;
    }

    public void setDataSource(String dataSource) {
        this.dataSource = dataSource;
    }
}
