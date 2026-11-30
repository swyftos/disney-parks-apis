package com.couchbase.lite.logging;

import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.logging.LogSinksImpl;
import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public interface LogSinks {
    static LogSinks get() {
        CouchbaseLiteInternal.requireInit("Logging not initialized");
        return (LogSinks) Preconditions.assertNotNull(LogSinksImpl.getLogSinks(), "loggers");
    }

    ConsoleLogSink getConsole();

    BaseLogSink getCustom();

    FileLogSink getFile();

    void setConsole(ConsoleLogSink consoleLogSink);

    void setCustom(BaseLogSink baseLogSink);

    void setFile(FileLogSink fileLogSink);
}
