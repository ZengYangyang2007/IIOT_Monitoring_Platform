
package com.example.demo.simulator;

import com.example.demo.telemetry.service.TelemetryDataService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

@Component
public class EquipmentSimulator {

    private final TelemetryDataService telemetryDataService;

    private final Random random = new Random();

    // 当前模拟温度
    private double currentTemperature = 36.5;

    // 对应温度传感器 SEN001 的数据库 ID
    private static final Long SENSOR_ID = 1L;

    public EquipmentSimulator(TelemetryDataService telemetryDataService) {
        this.telemetryDataService = telemetryDataService;
    }

    // 每隔 3 秒自动生成一条温度数据
    //@Scheduled(fixedRate = 3000)
    public void generateTemperatureData() {
        System.out.println("模拟器定时任务已触发！");
        // 生成小幅温度波动
        double change = (random.nextDouble() - 0.5) * 2;

        currentTemperature += change;

        // 限制模拟温度范围
        currentTemperature = Math.max(30.0,
                Math.min(45.0, currentTemperature));

        // 保留两位小数
        BigDecimal temperature = BigDecimal.valueOf(currentTemperature)
                .setScale(2, RoundingMode.HALF_UP);

        // 保存到数据库
        telemetryDataService.saveTelemetry(
                SENSOR_ID,
                temperature
        );

        System.out.println(
                "虚拟设备上传温度：" + temperature + " ℃"
        );
    }
}
