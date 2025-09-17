package com.rtx.sensorsim.sensors;

import com.rtx.sensorsim.core.*;
import java.time.Instant;
import java.util.Map;
import java.util.Random;

public class PressureSensor implements Sensor {
    private final String id;
    private final SensorPublisher publisher;
    private volatile boolean running = false;
    private final Random rand = new Random();

    public PressureSensor(String id, SensorPublisher publisher) {
        this.id = id;
        this.publisher = publisher;
    }

    @Override
    public String id() { return id; }

    @Override
    public SensorType type() { return SensorType.PRESSURE; }

    @Override
    public void run() {
        running = true;
        while (running) {
            double value = 1000 + rand.nextDouble() * 50; // 1000-1050 hPa
            SensorReading reading = new SensorReading(id, type(), Instant.now(), Map.of("hPa", value));
            publisher.publish(reading);
            try { Thread.sleep(800); } catch (InterruptedException ignored) {}
        }
    }

    @Override
    public void start() { new Thread(this).start(); }

    @Override
    public void stop() { running = false; }
}
