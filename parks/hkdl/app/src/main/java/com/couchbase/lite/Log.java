package com.couchbase.lite;

import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.logging.BaseLogSink;
import com.couchbase.lite.logging.LogSinks;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Deprecated
public final class Log {
    private Logger customLogger;
    private final ConsoleLogger consoleLogger = new ConsoleLogger();
    private final FileLogger fileLogger = new FileLogger();

    private final class ShimLogger extends BaseLogSink {
        ShimLogger(LogLevel logLevel, Set<LogDomain> set) {
            super(logLevel, set);
        }

        @Override // com.couchbase.lite.internal.logging.AbstractLogSink
        protected boolean isLegacy() {
            return true;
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

    /* JADX INFO: Access modifiers changed from: private */
    public void installCustomLogger(Logger logger) {
        LogSinks.get().setCustom(logger == null ? null : new ShimLogger(logger.getLevel(), LogDomain.ALL));
    }

    @Deprecated
    public ConsoleLogger getConsole() {
        CouchbaseLiteInternal.requireInit("Console logging not initialized");
        return this.consoleLogger;
    }

    @Deprecated
    public Logger getCustom() {
        return this.customLogger;
    }

    @Deprecated
    public FileLogger getFile() {
        CouchbaseLiteInternal.requireInit("File logging not initialized");
        return this.fileLogger;
    }

    @Deprecated
    public void setCustom(Logger logger) {
        this.customLogger = logger;
        installCustomLogger(logger);
    }
}
