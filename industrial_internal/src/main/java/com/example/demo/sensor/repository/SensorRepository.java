
package com.example.demo.sensor.repository;

import com.example.demo.sensor.entity.Sensor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SensorRepository extends JpaRepository<Sensor, Long> {

    // 根据传感器编号查询
    Optional<Sensor> findBySensorCode(String sensorCode);

    // 判断传感器编号是否已经存在
    boolean existsBySensorCode(String sensorCode);

    // 查询某台设备关联的所有传感器
    List<Sensor> findByDeviceId(Long deviceId);
}
