package com.couchbase.lite;

import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.logging.BaseLogSink;
import com.couchbase.lite.logging.LogSinks;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Deprecated
public final class Log {
    private Logger customLogger;
    private final ConsoleLogger consoleLogger = new ConsoleLogger();
    private final FileLogger fileLogger = new FileLogger();

    private final class ShimLogger extends BaseLogSink {
        @Override // com.couchbase.lite.internal.logging.AbstractLogSink
        protected boolean isLegacy() {
            return true;
        }

        ShimLogger(LogLevel logLevel, Set<LogDomain> set) {
            super(logLevel, set);
        }

        @Override // com.couchbase.lite.internal.logging.AbstractLogSink
        protected void writeLog(LogLevel logLevel, LogDomain logDomain, String str) {
            Logger logger;
            if (this == LogSinks.get().getCustom() && (logger = Log.this.customLogger) != null) {
                logger.log(logLevel, logDomain, str);
                if (getLevel() != logger.getLevel()) {
                    Log.this.installCustomLogger(logger);
                }
            }
        }
    }

    Log() {
    }

    @Deprecated
    public ConsoleLogger getConsole() {
        CouchbaseLiteInternal.requireInit("Console logging not initialized");
        return this.consoleLogger;
    }

    @Deprecated
    public FileLogger getFile() {
        CouchbaseLiteInternal.requireInit("File logging not initialized");
        return this.fileLogger;
    }

    @Deprecated
    public Logger getCustom() {
        return this.customLogger;
    }

    @Deprecated
    public void setCustom(Logger logger) {
        this.customLogger = logger;
        installCustomLogger(logger);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void installCustomLogger(Logger logger) {
        LogSinks.get().setCustom(logger == null ? null : new ShimLogger(logger.getLevel(), LogDomain.ALL));
    }
}
