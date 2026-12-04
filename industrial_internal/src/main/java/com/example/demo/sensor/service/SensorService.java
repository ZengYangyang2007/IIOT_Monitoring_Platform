
package com.example.demo.sensor.service;

import com.example.demo.device.entity.Device;
import com.example.demo.device.repository.DeviceRepository;
import com.example.demo.sensor.entity.Sensor;
import com.example.demo.sensor.repository.SensorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SensorService {

    private final SensorRepository sensorRepository;
    private final DeviceRepository deviceRepository;

    public SensorService(
            SensorRepository sensorRepository,
            DeviceRepository deviceRepository
    ) {
        this.sensorRepository = sensorRepository;
        this.deviceRepository = deviceRepository;
    }

    // 查询所有传感器
    public List<Sensor> getAllSensors() {
        return sensorRepository.findAll();
    }

    // 根据 ID 查询传感器
    public Sensor getSensorById(Long id) {
        return sensorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("传感器不存在"));
    }

    // 根据设备 ID 查询传感器
    public List<Sensor> getSensorsByDeviceId(Long deviceId) {
        if (!deviceRepository.existsById(deviceId)) {
            throw new RuntimeException("所属设备不存在");
        }

        return sensorRepository.findByDeviceId(deviceId);
    }

    // 新增传感器
    public Sensor createSensor(Sensor sensor, Long deviceId) {

        if (sensorRepository.existsBySensorCode(sensor.getSensorCode())) {
            throw new RuntimeException("传感器编号已存在");
        }

        Device device = deviceRepository.findById(deviceId)
                .orElseThrow(() -> new RuntimeException("所属设备不存在"));

        sensor.setDevice(device);

        return sensorRepository.save(sensor);
    }

    // 修改传感器
    public Sensor updateSensor(Long id, Sensor newSensor, Long deviceId) {

        Sensor oldSensor = getSensorById(id);

        if (!oldSensor.getSensorCode().equals(newSensor.getSensorCode())
                && sensorRepository.existsBySensorCode(newSensor.getSensorCode())) {
            throw new RuntimeException("传感器编号已存在");
        }

        Device device = deviceRepository.findById(deviceId)
                .orElseThrow(() -> new RuntimeException("所属设备不存在"));

        oldSensor.setSensorCode(newSensor.getSensorCode());
        oldSensor.setSensorName(newSensor.getSensorName());
        oldSensor.setSensorType(newSensor.getSensorType());
        oldSensor.setMeasurementPoint(newSensor.getMeasurementPoint());
        oldSensor.setUnit(newSensor.getUnit());
        oldSensor.setStatus(newSensor.getStatus());
        oldSensor.setDevice(device);

        return sensorRepository.save(oldSensor);
    }

    // 删除传感器
    public void deleteSensor(Long id) {
        Sensor sensor = getSensorById(id);
        sensorRepository.delete(sensor);
    }
}
