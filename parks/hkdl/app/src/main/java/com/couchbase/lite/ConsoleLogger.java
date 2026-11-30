package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import com.couchbase.lite.logging.ConsoleLogSink;
import com.couchbase.lite.logging.LogSinks;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Deprecated
public class ConsoleLogger implements Logger {
    private ShimLogger logger;

    static class ShimLogger extends ConsoleLogSink {
        ShimLogger(LogLevel logLevel, EnumSet<LogDomain> enumSet) {
            super(logLevel, enumSet);
        }

        void doLog(LogLevel logLevel, LogDomain logDomain, String str) {
            super.log(logLevel, logDomain, str);
        }

        protected void doWriteLog(LogLevel logLevel, LogDomain logDomain, String str) {
            if (this == LogSinks.get().getConsole()) {
                super.writeLog(logLevel, logDomain, str);
            }
        }

        @Override // com.couchbase.lite.internal.logging.AbstractLogSink
        protected boolean isLegacy() {
            return true;
        }

        @Override // com.couchbase.lite.logging.ConsoleLogSink, com.couchbase.lite.internal.logging.AbstractLogSink
        protected void writeLog(LogLevel logLevel, LogDomain logDomain, String str) {
            doWriteLog(logLevel, logDomain, str);
        }
    }

    ConsoleLogger() {
    }

    public EnumSet<LogDomain> getDomains() {
        ConsoleLogSink console = LogSinks.get().getConsole();
        if (console == null) {
            return EnumSet.noneOf(LogDomain.class);
        }
        Set<LogDomain> domains = console.getDomains();
        return domains.isEmpty() ? EnumSet.noneOf(LogDomain.class) : EnumSet.copyOf((java.util.Collection) domains);
    }

    @Override // com.couchbase.lite.Logger
    public LogLevel getLevel() {
        ConsoleLogSink console = LogSinks.get().getConsole();
        return console == null ? LogLevel.NONE : console.getLevel();
    }

    @Override // com.couchbase.lite.Logger
    public void log(LogLevel logLevel, LogDomain logDomain, String str) {
        ShimLogger shimLogger = this.logger;
        if (shimLogger != null) {
            shimLogger.doLog(logLevel, logDomain, str);
        }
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

    public void setLevel(LogLevel logLevel) {
        Preconditions.assertNotNull(logLevel, "level");
        if (getLevel() == logLevel) {
            return;
        }
        this.logger = shimFactory(logLevel, getDomains());
        LogSinks.get().setConsole(this.logger);
    }

    ShimLogger shimFactory(LogLevel logLevel, EnumSet<LogDomain> enumSet) {
        return new ShimLogger(logLevel, enumSet);
    }

    public void setDomains(LogDomain... logDomainArr) {
        Preconditions.assertNotNull(logDomainArr, "domains");
        setDomains(logDomainArr.length <= 0 ? EnumSet.noneOf(LogDomain.class) : EnumSet.copyOf((java.util.Collection) Arrays.asList(logDomainArr)));
    }
}
