package com.rtx.sensorsim.core;

import java.time.Instant;
import java.util.Map;

public record SensorReading(
        String sensorId,
        SensorType type,
        Instant timestamp,
        Map<String, Double> values
) {}
