
package com.example.demo.sensor.entity;

import com.example.demo.device.entity.Device;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "sensor",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_sensor_code",
                        columnNames = "sensor_code"
                )
        }
)
public class Sensor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 传感器编号
    @Column(name = "sensor_code", nullable = false, length = 50)
    private String sensorCode;

    // 传感器名称
    @Column(name = "sensor_name", nullable = false, length = 100)
    private String sensorName;

    // 传感器类型
    @Column(name = "sensor_type", nullable = false, length = 50)
    private String sensorType;

    // 监测点名称
    @Column(name = "measurement_point", length = 100)
    private String measurementPoint;

    // 数据单位
    @Column(length = 20)
    private String unit;

    // 所属设备
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "device_id", nullable = false)
    private Device device;

    // 传感器状态
    @Column(nullable = false, length = 30)
    private String status = "ENABLED";

    // 创建时间
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Sensor() {}

    public Long getId() {
        return id;
    }

    public String getSensorCode() {
        return sensorCode;
    }

    public void setSensorCode(String sensorCode) {
        this.sensorCode = sensorCode;
    }

    public String getSensorName() {
        return sensorName;
    }

    public void setSensorName(String sensorName) {
        this.sensorName = sensorName;
    }

    public String getSensorType() {
        return sensorType;
    }

    public void setSensorType(String sensorType) {
        this.sensorType = sensorType;
    }

    public String getMeasurementPoint() {
        return measurementPoint;
    }

    public void setMeasurementPoint(String measurementPoint) {
        this.measurementPoint = measurementPoint;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Device getDevice() {
        return device;
    }

    public void setDevice(Device device) {
        this.device = device;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
