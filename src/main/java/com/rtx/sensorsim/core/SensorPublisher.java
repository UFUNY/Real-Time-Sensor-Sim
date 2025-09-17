package com.rtx.sensorsim.core;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SensorPublisher {
    private final List<Subscriber> subscribers = new CopyOnWriteArrayList<>();

    public void subscribe(Subscriber s) { subscribers.add(s); }
    public void unsubscribe(Subscriber s) { subscribers.remove(s); }

    public void publish(SensorReading reading) {
        for (Subscriber s : subscribers) s.onReading(reading);
    }
}
