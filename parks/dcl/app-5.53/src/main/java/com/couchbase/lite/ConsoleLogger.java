package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import com.couchbase.lite.logging.ConsoleLogSink;
import com.couchbase.lite.logging.LogSinks;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Deprecated
public class ConsoleLogger implements Logger {
    private ShimLogger logger;

    static class ShimLogger extends ConsoleLogSink {
        @Override // com.couchbase.lite.internal.logging.AbstractLogSink
        protected boolean isLegacy() {
            return true;
        }

        ShimLogger(LogLevel logLevel, EnumSet<LogDomain> enumSet) {
            super(logLevel, enumSet);
        }

        @Override // com.couchbase.lite.logging.ConsoleLogSink, com.couchbase.lite.internal.logging.AbstractLogSink
        protected void writeLog(LogLevel logLevel, LogDomain logDomain, String str) {
            doWriteLog(logLevel, logDomain, str);
        }

        protected void doWriteLog(LogLevel logLevel, LogDomain logDomain, String str) {
            if (this == LogSinks.get().getConsole()) {
                super.writeLog(logLevel, logDomain, str);
            }
        }

        void doLog(LogLevel logLevel, LogDomain logDomain, String str) {
            super.log(logLevel, logDomain, str);
        }
    }

    ConsoleLogger() {
    }

    @Override // com.couchbase.lite.Logger
    public LogLevel getLevel() {
        ConsoleLogSink console = LogSinks.get().getConsole();
        return console == null ? LogLevel.NONE : console.getLevel();
    }

    public void setLevel(LogLevel logLevel) {
        Preconditions.assertNotNull(logLevel, "level");
        if (getLevel() == logLevel) {
            return;
        }
        this.logger = shimFactory(logLevel, getDomains());
        LogSinks.get().setConsole(this.logger);
    }

    public EnumSet<LogDomain> getDomains() {
        ConsoleLogSink console = LogSinks.get().getConsole();
        if (console == null) {
            return EnumSet.noneOf(LogDomain.class);
        }
        Set<LogDomain> domains = console.getDomains();
        if (domains.isEmpty()) {
            return EnumSet.noneOf(LogDomain.class);
        }
        return EnumSet.copyOf((java.util.Collection) domains);
    }

    public void setDomains(EnumSet<LogDomain> enumSet) {
        LogSinks logSinks = LogSinks.get();
        ConsoleLogSink console = logSinks.getConsole();
        if (console == null || !enumSet.equals(console.getDomains())) {
            ShimLogger shimLoggerShimFactory = shimFactory(getLevel(), (EnumSet) Preconditions.assertNotNull(enumSet, "domains"));
            this.logger = shimLoggerShimFactory;
            logSinks.setConsole(shimLoggerShimFactory);
        }
    }

    public void setDomains(LogDomain... logDomainArr) {
        Preconditions.assertNotNull(logDomainArr, "domains");
        setDomains(logDomainArr.length <= 0 ? EnumSet.noneOf(LogDomain.class) : EnumSet.copyOf((java.util.Collection) Arrays.asList(logDomainArr)));
    }

    @Override // com.couchbase.lite.Logger
    public void log(LogLevel logLevel, LogDomain logDomain, String str) {
        ShimLogger shimLogger = this.logger;
        if (shimLogger != null) {
            shimLogger.doLog(logLevel, logDomain, str);
        }
    }

    ShimLogger shimFactory(LogLevel logLevel, EnumSet<LogDomain> enumSet) {
        return new ShimLogger(logLevel, enumSet);
    }
}
