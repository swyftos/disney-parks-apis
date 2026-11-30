package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import com.couchbase.lite.logging.FileLogSink;
import com.couchbase.lite.logging.LogSinks;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Deprecated
public final class FileLogger implements Logger {
    private LogFileConfiguration configuration;
    private ShimLogger logger;

    private static final class ShimLogger extends FileLogSink {
        ShimLogger(FileLogSink.Builder builder) {
            super(builder);
        }

        void doLog(LogLevel logLevel, LogDomain logDomain, String str) {
            super.log(logLevel, logDomain, str);
        }

        @Override // com.couchbase.lite.internal.logging.AbstractLogSink
        protected boolean isLegacy() {
            return true;
        }

        @Override // com.couchbase.lite.logging.FileLogSink, com.couchbase.lite.internal.logging.AbstractLogSink
        protected void writeLog(LogLevel logLevel, LogDomain logDomain, String str) {
            if (this == LogSinks.get().getFile()) {
                super.writeLog(logLevel, logDomain, str);
            }
        }
    }

    FileLogger() {
    }

    private void installLogger(LogFileConfiguration logFileConfiguration, LogLevel logLevel) {
        ShimLogger shimLogger = logFileConfiguration == null ? null : new ShimLogger(new FileLogSink.Builder().setDirectory(logFileConfiguration.getDirectory()).setLevel(logLevel).setMaxKeptFiles(logFileConfiguration.getMaxRotateCount() + 1).setMaxFileSize(logFileConfiguration.getMaxSize()).setPlainText(logFileConfiguration.usesPlaintext()));
        LogSinks.get().setFile(shimLogger);
        this.logger = shimLogger;
    }

    public LogFileConfiguration getConfig() {
        FileLogSink file = LogSinks.get().getFile();
        if (file == null) {
            return null;
        }
        return new LogFileConfiguration(file.getDirectory(), Long.valueOf(file.getMaxFileSize()), Integer.valueOf(file.getMaxKeptFiles() - 1), Boolean.valueOf(file.isPlainText()), true);
    }

    @Override // com.couchbase.lite.Logger
    public LogLevel getLevel() {
        FileLogSink file = LogSinks.get().getFile();
        return file == null ? LogLevel.NONE : file.getLevel();
    }

    @Override // com.couchbase.lite.Logger
    public void log(LogLevel logLevel, LogDomain logDomain, String str) {
        ShimLogger shimLogger = this.logger;
        if (shimLogger != null) {
            shimLogger.doLog(logLevel, logDomain, str);
        }
    }

    public void setConfig(LogFileConfiguration logFileConfiguration) {
        if (Objects.equals(getConfig(), logFileConfiguration)) {
            return;
        }
        LogFileConfiguration logFileConfiguration2 = logFileConfiguration == null ? null : new LogFileConfiguration(logFileConfiguration);
        installLogger(logFileConfiguration2, getLevel());
        this.configuration = logFileConfiguration2;
    }

    public void setLevel(LogLevel logLevel) {
        Preconditions.assertNotNull(logLevel, "level");
        LogFileConfiguration logFileConfiguration = this.configuration;
        if (logFileConfiguration == null) {
            throw new CouchbaseLiteError(com.couchbase.lite.internal.logging.Log.lookupStandardMessage("CannotSetLogLevel"));
        }
        if (getLevel() == logLevel) {
            return;
        }
        installLogger(logFileConfiguration, logLevel);
    }
}
