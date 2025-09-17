package com.rtx.sensorsim.subscribers;

import com.rtx.sensorsim.core.*;
import com.rtx.sensorsim.util.CsvWriter;
import java.io.IOException;

public class CsvLoggerSubscriber implements Subscriber {
    private final CsvWriter writer;

    public CsvLoggerSubscriber(String filePath) throws IOException {
        this.writer = new CsvWriter(filePath, new String[]{"sensorId","type","timestamp","values"});
    }

    @Override
    public void onReading(SensorReading reading) {
        writer.writeRow(new String[]{
            reading.sensorId(),
            reading.type().toString(),
            reading.timestamp().toString(),
            reading.values().toString()
        });
    }
}
