
import java.util.Random;

import com.zeroc.Ice.Current;

import iotCommons.ISensor;
import iotCommons.IotServicesPrx;

public class Sensor implements ISensor {
    private boolean isRunning;
    private String callbackUrl;
    private Random random;
    private IotServicesPrx server;

    public Sensor(IotServicesPrx server) {
        this.random = new Random();
        this.server = server;
    }

    @Override
    public void start(Current current) {
        isRunning = true;
        new Thread(() -> {
            while (isRunning) {
                int randomValue = random.nextInt(100);
                System.out.println("Sensor reading: " + randomValue + "\n sent to " + callbackUrl);
                server.saveMeasurement(randomValue);
                // Here you would send the reading to the callback URL
                try {
                    Thread.sleep(1000); // Simulate sensor reading every second
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }).start();
    }



    @Override
    public void stop(Current current) {
        this.isRunning = false;
        System.out.println("Sensor stopped.");
    }
    
}
