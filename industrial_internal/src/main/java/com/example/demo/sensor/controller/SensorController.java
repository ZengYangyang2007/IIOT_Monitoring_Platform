
package com.example.demo.sensor.controller;

import com.example.demo.sensor.entity.Sensor;
import com.example.demo.sensor.service.SensorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sensors")
@CrossOrigin(origins = "*")
public class SensorController {

    private final SensorService sensorService;

    public SensorController(SensorService sensorService) {
        this.sensorService = sensorService;
    }

    // 查询所有传感器
    @GetMapping
    public List<Sensor> getAllSensors() {
        return sensorService.getAllSensors();
    }

    // 根据 ID 查询传感器
    @GetMapping("/{id}")
    public Sensor getSensorById(@PathVariable Long id) {
        return sensorService.getSensorById(id);
    }

    // 查询指定设备的所有传感器
    @GetMapping("/device/{deviceId}")
    public List<Sensor> getSensorsByDeviceId(
            @PathVariable Long deviceId
    ) {
        return sensorService.getSensorsByDeviceId(deviceId);
    }

    // 新增传感器
    @PostMapping
    public Sensor createSensor(
            @RequestBody Sensor sensor,
            @RequestParam Long deviceId
    ) {
        return sensorService.createSensor(sensor, deviceId);
    }

    // 修改传感器
    @PutMapping("/{id}")
    public Sensor updateSensor(
            @PathVariable Long id,
            @RequestBody Sensor sensor,
            @RequestParam Long deviceId
    ) {
        return sensorService.updateSensor(id, sensor, deviceId);
    }

    // 删除传感器
    @DeleteMapping("/{id}")
    public String deleteSensor(@PathVariable Long id) {
        sensorService.deleteSensor(id);
        return "传感器删除成功";
    }
}
