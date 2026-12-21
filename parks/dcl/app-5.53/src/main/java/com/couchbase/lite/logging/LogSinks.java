package com.couchbase.lite.logging;

import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.logging.LogSinksImpl;
import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface LogSinks {
    ConsoleLogSink getConsole();

    BaseLogSink getCustom();

    FileLogSink getFile();

    void setConsole(ConsoleLogSink consoleLogSink);

    void setCustom(BaseLogSink baseLogSink);

    void setFile(FileLogSink fileLogSink);

    static LogSinks get() {
        CouchbaseLiteInternal.requireInit("Logging not initialized");
        return (LogSinks) Preconditions.assertNotNull(LogSinksImpl.getLogSinks(), "loggers");
    }
}
