
package com.example.demo.device.service;

import com.example.demo.device.entity.Device;
import com.example.demo.device.repository.DeviceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceService {

    private final DeviceRepository deviceRepository;

    // 构造方法：注入设备数据库访问对象
    public DeviceService(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    // 查询所有设备
    public List<Device> getAllDevices() {
        return deviceRepository.findAll();
    }

    // 根据ID查询设备
    public Device getDeviceById(Long id) {
        return deviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("设备不存在"));
    }

    // 新增设备
    public Device createDevice(Device device) {

        if (deviceRepository.existsByDeviceCode(device.getDeviceCode())) {
            throw new RuntimeException("设备编号已存在");
        }

        return deviceRepository.save(device);
    }

    // 修改设备
    public Device updateDevice(Long id, Device newDevice) {

        Device oldDevice = getDeviceById(id);

        if (!oldDevice.getDeviceCode().equals(newDevice.getDeviceCode())
                && deviceRepository.existsByDeviceCode(newDevice.getDeviceCode())) {
            throw new RuntimeException("设备编号已存在");
        }

        oldDevice.setDeviceCode(newDevice.getDeviceCode());
        oldDevice.setDeviceName(newDevice.getDeviceName());
        oldDevice.setDeviceType(newDevice.getDeviceType());
        oldDevice.setInstallationLocation(newDevice.getInstallationLocation());
        oldDevice.setManufacturer(newDevice.getManufacturer());
        oldDevice.setModel(newDevice.getModel());
        oldDevice.setDeviceSource(newDevice.getDeviceSource());
        oldDevice.setStatus(newDevice.getStatus());
        oldDevice.setEnabled(newDevice.getEnabled());
        oldDevice.setDescription(newDevice.getDescription());

        return deviceRepository.save(oldDevice);
    }

    // 删除设备
    public void deleteDevice(Long id) {
        Device device = getDeviceById(id);
        deviceRepository.delete(device);
    }
}
