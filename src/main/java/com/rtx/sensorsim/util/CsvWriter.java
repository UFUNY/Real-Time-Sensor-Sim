package com.rtx.sensorsim.util;

import java.io.FileWriter;
import java.io.IOException;

public class CsvWriter {
    private final FileWriter writer;
    private final String[] headers;
    private boolean headerWritten = false;

    public CsvWriter(String filePath, String[] headers) throws IOException {
        this.writer = new FileWriter(filePath, true);
        this.headers = headers;
    }

    public synchronized void writeRow(String[] row) {
        try {
            if (!headerWritten) {
                writer.write(String.join(",", headers) + "\n");
                headerWritten = true;
            }
            writer.write(String.join(",", row) + "\n");
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
