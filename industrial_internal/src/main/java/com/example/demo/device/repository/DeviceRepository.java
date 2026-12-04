
package com.example.demo.device.repository;

import com.example.demo.device.entity.Device;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DeviceRepository extends JpaRepository<Device, Long> {

    // 根据设备编号查询设备
    Optional<Device> findByDeviceCode(String deviceCode);

    // 检查设备编号是否已经存在
    boolean existsByDeviceCode(String deviceCode);
}
