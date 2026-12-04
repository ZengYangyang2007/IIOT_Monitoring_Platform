
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Random;

public class DeviceSimulator {

    // 平台接收数据的 HTTP 接口
    private static final String API_URL =
            "http://localhost:8080/api/telemetry";

    // 当前模拟设备对应的传感器编号
    private static final long SENSOR_ID = 1L;

    // HTTP 客户端
    private static final HttpClient httpClient =
            HttpClient.newHttpClient();

    // 随机数生成器
    private static final Random random = new Random();

    // 当前模拟温度
    private static double currentTemperature = 36.5;

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("工业设备 HTTP 模拟客户端启动");
        System.out.println("设备编号：DEV001");
        System.out.println("传感器编号：SEN001");
        System.out.println("上传地址：" + API_URL);
        System.out.println("================================");

        while (true) {

            try {
                // 生成模拟温度
                generateTemperature();

                // 通过 HTTP 上传温度
                sendTemperature();

                // 等待3秒
                Thread.sleep(3000);

            } catch (Exception e) {

                System.out.println("数据上传失败：" + e.getMessage());

                try {
                    Thread.sleep(3000);
                } catch (InterruptedException interruptedException) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }

    // 生成温度数据
    private static void generateTemperature() {

        double change = (random.nextDouble() - 0.5) * 2;

        currentTemperature += change;

        currentTemperature = Math.max(
                30.0,
                Math.min(45.0, currentTemperature)
        );

        currentTemperature =
                Math.round(currentTemperature * 100.0) / 100.0;
    }

    // 通过 HTTP POST 上传数据
    private static void sendTemperature() throws Exception {

        String requestUrl =
                API_URL + "?sensorId=" + SENSOR_ID
                        + "&value=" + currentTemperature;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(requestUrl))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() >= 200
                && response.statusCode() < 300) {

            System.out.println(
                    "上传成功 | 温度：" + currentTemperature
                            + " ℃ | HTTP：" + response.statusCode()
            );

        } else {

            System.out.println(
                    "上传失败 | HTTP：" + response.statusCode()
                            + " | 返回：" + response.body()
            );
        }
    }
}
