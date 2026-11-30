package com.couchbase.lite.internal.logging;

import androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0;
import com.couchbase.lite.CouchbaseLiteError;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.LogLevel;
import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.core.C4Log;
import com.couchbase.lite.internal.core.CBLVersion;
import com.couchbase.lite.logging.BaseLogSink;
import com.couchbase.lite.logging.ConsoleLogSink;
import com.couchbase.lite.logging.FileLogSink;
import com.couchbase.lite.logging.LogSinks;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class LogSinksImpl implements LogSinks {
    private static final int LOG_QUEUE_MAX = 16;
    private static final AtomicReference<LogSinksImpl> LOG_SINKS = new AtomicReference<>();
    private final C4Log c4Log;
    private final AtomicReference<LogLevel> callbackLevel;
    private ConsoleLogSink consoleLogSink;
    private final AtomicReference<ExecutorService> customLogQueue;
    private BaseLogSink customLogSink;
    private FileLogSink fileLogSink;
    private final AtomicReference<Set<LogDomain>> logDomains;
    private final AtomicReference<LogLevel> logLevel;
    private Boolean usedLegacyLogging;
    private final AtomicBoolean warned;

    public static LogSinksImpl getLogSinks() {
        return LOG_SINKS.get();
    }

    public static void initLogging() {
        Log.init();
        LogSinksImpl logSinksImpl = new LogSinksImpl(C4Log.create());
        ConsoleLogSink consoleLogSink = new ConsoleLogSink(CouchbaseLiteInternal.debugging() ? LogLevel.DEBUG : LogLevel.WARNING, LogDomain.ALL);
        logSinksImpl.setConsole(consoleLogSink);
        consoleLogSink.writeLog(LogLevel.INFO, LogDomain.DATABASE, "CBL-ANDROID Initialized: " + CBLVersion.getVersionInfo());
        LOG_SINKS.set(logSinksImpl);
        logSinksImpl.usedLegacyLogging = null;
    }

    public static void logToCore(LogLevel logLevel, LogDomain logDomain, String str) {
        LogSinksImpl logSinksImpl = LOG_SINKS.get();
        if (logSinksImpl == null) {
            return;
        }
        logSinksImpl.c4Log.logToCore(logDomain, logLevel, str);
    }

    public static void logFromCore(LogLevel logLevel, LogDomain logDomain, String str) {
        LogSinksImpl logSinksImpl = LOG_SINKS.get();
        if (logSinksImpl == null) {
            return;
        }
        logSinksImpl.writeToLocalLogSinks(logLevel, logDomain, str);
    }

    public static void warnNoFileLogSink() {
        LogSinksImpl logSinksImpl = LOG_SINKS.get();
        if (logSinksImpl == null) {
            return;
        }
        logSinksImpl.warnIfNoFileLogSink();
    }

    public static void logFailure(String str, String str2, Exception exc) {
        ConsoleLogSink consoleLogSink;
        String str3 = "Logging failure in " + str;
        if (str2 != null) {
            str3 = str3 + ": " + str2;
        }
        if (exc != null && CouchbaseLiteInternal.debugging()) {
            str3 = str3 + "\n" + Log.formatStackTrace(exc);
        }
        LogSinksImpl logSinksImpl = LOG_SINKS.get();
        if (logSinksImpl != null && (consoleLogSink = logSinksImpl.consoleLogSink) != null) {
            try {
                consoleLogSink.log(LogLevel.WARNING, LogDomain.DATABASE, str3);
                return;
            } catch (Exception unused) {
            }
        }
        System.err.println("WARNING: " + str3);
    }

    private LogSinksImpl(C4Log c4Log) {
        LogLevel logLevel = LogLevel.NONE;
        this.logLevel = new AtomicReference<>(logLevel);
        this.callbackLevel = new AtomicReference<>(logLevel);
        this.logDomains = new AtomicReference<>(new HashSet());
        this.warned = new AtomicBoolean();
        this.customLogQueue = new AtomicReference<>();
        this.c4Log = c4Log;
    }

    @Override // com.couchbase.lite.logging.LogSinks
    public FileLogSink getFile() {
        return this.fileLogSink;
    }

    @Override // com.couchbase.lite.logging.LogSinks
    public void setFile(FileLogSink fileLogSink) {
        if (Objects.equals(this.fileLogSink, fileLogSink)) {
            return;
        }
        forbidNewAndLegacyLogging(fileLogSink);
        if (fileLogSink == null) {
            this.c4Log.initFileLogging("", LogLevel.NONE, 0, 0L, false, "");
        } else {
            LogLevel level = fileLogSink.getLevel();
            if (fileLogSink.similar(this.fileLogSink)) {
                this.c4Log.setFileLogLevel(level);
            } else {
                this.c4Log.initFileLogging(fileLogSink.getDirectory(), level, fileLogSink.getMaxKeptFiles(), fileLogSink.getMaxFileSize(), fileLogSink.isPlainText(), CBLVersion.getVersionInfo());
            }
        }
        this.fileLogSink = fileLogSink;
        setLogFilter();
        warnIfNoFileLogSink();
    }

    @Override // com.couchbase.lite.logging.LogSinks
    public ConsoleLogSink getConsole() {
        return this.consoleLogSink;
    }

    @Override // com.couchbase.lite.logging.LogSinks
    public void setConsole(ConsoleLogSink consoleLogSink) {
        forbidNewAndLegacyLogging(consoleLogSink);
        this.consoleLogSink = consoleLogSink;
        setLogFilter();
    }

    @Override // com.couchbase.lite.logging.LogSinks
    public BaseLogSink getCustom() {
        return this.customLogSink;
    }

    @Override // com.couchbase.lite.logging.LogSinks
    public void setCustom(BaseLogSink baseLogSink) {
        forbidNewAndLegacyLogging(baseLogSink);
        this.customLogSink = baseLogSink;
        if (baseLogSink == null) {
            ExecutorService andSet = this.customLogQueue.getAndSet(null);
            if (andSet != null) {
                andSet.shutdown();
            }
        } else if (this.customLogQueue.get() == null) {
            MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.customLogQueue, null, new ThreadPoolExecutor(1, 1, 0L, TimeUnit.SECONDS, new ArrayBlockingQueue(16)));
        }
        setLogFilter();
    }

    public void writeToSinks(LogLevel logLevel, LogDomain logDomain, String str) {
        try {
            log(this.fileLogSink, logLevel, logDomain, str);
        } catch (Exception e) {
            logFailure("FileSink", str, e);
        }
        writeToLocalLogSinks(logLevel, logDomain, str);
    }

    public void writeToLocalLogSinks(final LogLevel logLevel, final LogDomain logDomain, final String str) {
        if (str == null) {
            str = "";
        }
        try {
            log(this.consoleLogSink, logLevel, logDomain, str);
        } catch (Exception e) {
            logFailure("ConsoleSink", str, e);
        }
        ExecutorService executorService = this.customLogQueue.get();
        final BaseLogSink baseLogSink = this.customLogSink;
        if (executorService == null || baseLogSink == null || baseLogSink.getLevel().compareTo(logLevel) > 0) {
            return;
        }
        try {
            executorService.execute(new Runnable() { // from class: com.couchbase.lite.internal.logging.LogSinksImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    LogSinksImpl.$r8$lambda$y2mYZA5_y1_Ne5PbOS_8xB6BEwU(baseLogSink, logLevel, logDomain, str);
                }
            });
        } catch (Exception e2) {
            logFailure("CustomSinkQueue", str, e2);
        }
    }

    public static /* synthetic */ void $r8$lambda$y2mYZA5_y1_Ne5PbOS_8xB6BEwU(BaseLogSink baseLogSink, LogLevel logLevel, LogDomain logDomain, String str) {
        try {
            baseLogSink.log(logLevel, logDomain, str);
        } catch (Exception e) {
            logFailure("CustomSink", str, e);
        }
    }

    public boolean shouldLog(LogLevel logLevel, LogDomain logDomain) {
        return this.logLevel.get().compareTo(logLevel) <= 0 && this.logDomains.get().contains(logDomain);
    }

    public C4Log getC4Log() {
        return this.c4Log;
    }

    private void forbidNewAndLegacyLogging(AbstractLogSink abstractLogSink) {
        if (abstractLogSink == null) {
            return;
        }
        Boolean bool = this.usedLegacyLogging;
        Boolean boolValueOf = Boolean.valueOf(abstractLogSink.isLegacy());
        this.usedLegacyLogging = boolValueOf;
        if (bool != null && !bool.equals(boolValueOf)) {
            throw new CouchbaseLiteError("Cannot mix new and legacy logging");
        }
    }

    private void setLogFilter() {
        LogLevel level;
        HashSet hashSet = new HashSet();
        LogLevel level2 = LogLevel.NONE;
        ConsoleLogSink consoleLogSink = this.consoleLogSink;
        if (consoleLogSink != null) {
            level = consoleLogSink.getLevel();
            if (level.compareTo(level2) >= 0) {
                level = level2;
            }
            hashSet.addAll(consoleLogSink.getDomains());
        } else {
            level = level2;
        }
        BaseLogSink baseLogSink = this.customLogSink;
        if (baseLogSink != null) {
            LogLevel level3 = baseLogSink.getLevel();
            if (level3.compareTo(level) < 0) {
                level = level3;
            }
            hashSet.addAll(baseLogSink.getDomains());
        }
        FileLogSink fileLogSink = this.fileLogSink;
        if (fileLogSink != null) {
            level2 = fileLogSink.getLevel();
        }
        if (level.compareTo(level2) < 0) {
            level2 = level;
        }
        if (this.callbackLevel.getAndSet(level) != level) {
            this.c4Log.setCallbackLevel(level);
        }
        this.logLevel.set(level2);
        this.logDomains.set(hashSet);
        this.c4Log.setLogFilter(level2, level, hashSet);
    }

    private void warnIfNoFileLogSink() {
        FileLogSink fileLogSink = this.fileLogSink;
        if (fileLogSink == null || fileLogSink.getLevel() == LogLevel.NONE || this.warned.getAndSet(true)) {
            LogLevel logLevel = LogLevel.WARNING;
            LogDomain logDomain = LogDomain.DATABASE;
            new ConsoleLogSink(logLevel, logDomain, new LogDomain[0]).writeLog(logLevel, logDomain, "Database.log.getFile().getConfig() is now null: logging is disabled.  Log files required for product support are not being generated.");
        }
    }

    private void log(AbstractLogSink abstractLogSink, LogLevel logLevel, LogDomain logDomain, String str) {
        if (abstractLogSink != null) {
            abstractLogSink.log(logLevel, logDomain, str);
        }
    }
}
