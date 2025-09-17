package com.rtx.sensorsim.core;

public interface Subscriber {
    void onReading(SensorReading reading);
}
