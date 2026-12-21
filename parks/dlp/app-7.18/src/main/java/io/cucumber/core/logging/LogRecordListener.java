package io.cucumber.core.logging;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.logging.LogRecord;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public final class LogRecordListener {
    private final ConcurrentLinkedDeque logRecords = new ConcurrentLinkedDeque();

    void logRecordSubmitted(LogRecord logRecord) {
        this.logRecords.add(logRecord);
    }

    public List<LogRecord> getLogRecords() {
        return Arrays.asList(this.logRecords.toArray(new LogRecord[0]));
    }
}
