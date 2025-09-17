package com.rtx.sensorsim;

import com.rtx.sensorsim.core.*;
import com.rtx.sensorsim.sensors.*;
import com.rtx.sensorsim.subscribers.*;

public class Main {
    public static void main(String[] args) throws Exception {
        SensorPublisher publisher = new SensorPublisher();
        CsvLoggerSubscriber logger = new CsvLoggerSubscriber("sensor_log.csv");
        AlertSubscriber alert = new AlertSubscriber();

        publisher.subscribe(logger);
        publisher.subscribe(alert);

        Sensor temp = new TemperatureSensor("temp-1", publisher);
        Sensor press = new PressureSensor("press-1", publisher);
        Sensor gps = new GPSSensor("gps-1", publisher);

        temp.start();
        press.start();
        gps.start();

        // Run for ~1 minute demo
        Thread.sleep(60000);

        temp.stop();
        press.stop();
        gps.stop();

        System.out.println("Simulation complete. Check sensor_log.csv for output.");
    }
}
