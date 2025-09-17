package com.rtx.sensorsim.core;

public interface Sensor extends Runnable {
    String id();
    SensorType type();
    void start();
    void stop();
}
