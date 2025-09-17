package com.rtx.sensorsim.sensors;

import com.rtx.sensorsim.core.*;
import java.time.Instant;
import java.util.Map;
import java.util.Random;

public class GPSSensor implements Sensor {
    private final String id;
    private final SensorPublisher publisher;
    private volatile boolean running = false;
    private final Random rand = new Random();

    private double lat = 40.0;
    private double lon = -74.0;

    public GPSSensor(String id, SensorPublisher publisher) {
        this.id = id;
        this.publisher = publisher;
    }

    @Override
    public String id() { return id; }

    @Override
    public SensorType type() { return SensorType.GPS; }

    @Override
    public void run() {
        running = true;
        while (running) {
            lat += (rand.nextDouble() - 0.5) * 0.001;
            lon += (rand.nextDouble() - 0.5) * 0.001;
            SensorReading reading = new SensorReading(id, type(), Instant.now(), Map.of("lat", lat, "lon", lon));
            publisher.publish(reading);
            try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        }
    }

    @Override
    public void start() { new Thread(this).start(); }

    @Override
    public void stop() { running = false; }
}
