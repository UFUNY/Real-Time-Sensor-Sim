package com.rtx.sensorsim.subscribers;

import com.rtx.sensorsim.core.*;

public class AlertSubscriber implements Subscriber {
    @Override
    public void onReading(SensorReading reading) {
        if (reading.type() == SensorType.TEMPERATURE && reading.values().get("celsius") > 24.0) {
            System.out.println("ALERT: High temperature from " + reading.sensorId() + ": " + reading.values());
        }
    }
}
