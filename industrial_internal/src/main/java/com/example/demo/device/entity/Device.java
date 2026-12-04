
package com.example.demo.device.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 工业设备实体类
 * 用于保存平台中的设备基础信息
 */
@Entity
@Table(
        name = "device",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_device_code",
                        columnNames = "device_code"
                )
        }
)
public class Device {

    // 数据库主键
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 设备编号
    @Column(name = "device_code", nullable = false, length = 50)
    private String deviceCode;

    // 设备名称
    @Column(name = "device_name", nullable = false, length = 100)
    private String deviceName;

    // 设备类型：电机、泵、风机等
    @Column(name = "device_type", length = 50)
    private String deviceType;

    // 安装位置
    @Column(name = "installation_location", length = 200)
    private String installationLocation;

    // 生产厂商
    @Column(name = "manufacturer", length = 100)
    private String manufacturer;

    // 设备型号
    @Column(name = "model", length = 100)
    private String model;

    // 设备来源：REAL（真实设备）、SIMULATED（仿真设备）
    @Column(name = "device_source", nullable = false, length = 20)
    private String deviceSource = "SIMULATED";

    // 设备状态：ONLINE、OFFLINE、NOT_CONNECTED
    @Column(name = "status", nullable = false, length = 30)
    private String status = "NOT_CONNECTED";

    // 是否启用
    @Column(name = "enabled", nullable = false)
    private Boolean enabled = true;

    // 设备描述
    @Column(name = "description", length = 500)
    private String description;

    // 创建时间
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    // 更新时间
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    // 保存前自动设置时间
    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        createdAt = now;
        updatedAt = now;
    }

    // 更新前自动更新时间
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // 无参构造方法
    public Device() {
    }

    // Getter 和 Setter
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDeviceCode() {
        return deviceCode;
    }

    public void setDeviceCode(String deviceCode) {
        this.deviceCode = deviceCode;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }

    public String getInstallationLocation() {
        return installationLocation;
    }

    public void setInstallationLocation(String installationLocation) {
        this.installationLocation = installationLocation;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getDeviceSource() {
        return deviceSource;
    }

    public void setDeviceSource(String deviceSource) {
        this.deviceSource = deviceSource;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
