package com.couchbase.lite.internal.logging;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.LogLevel;
import com.couchbase.lite.internal.CouchbaseLiteInternal;
import com.couchbase.lite.internal.core.C4Constants;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Collections;
import java.util.FormatterClosedException;
import java.util.HashMap;
import java.util.IllegalFormatException;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class Log {
    private static final String DEFAULT_MSG = "Unknown error";
    public static final String LOG_HEADER = "[JAVA] ";
    private static volatile Map<String, String> errorMessages;

    private Log() {
    }

    public static void d(LogDomain logDomain, String str) {
        log(LogLevel.DEBUG, logDomain, null, str, new Object[0]);
    }

    public static void e(LogDomain logDomain, String str) {
        log(LogLevel.ERROR, logDomain, null, str, new Object[0]);
    }

    private static String formatMessage(String str, Object... objArr) {
        try {
            return String.format(Locale.ENGLISH, str, objArr);
        } catch (FormatterClosedException | IllegalFormatException unused) {
            return str;
        }
    }

    public static String formatStackTrace(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return System.lineSeparator() + stringWriter;
    }

    public static String formatStandardMessage(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, lookupStandardMessage(str), objArr);
    }

    public static void i(LogDomain logDomain, String str) {
        log(LogLevel.INFO, logDomain, null, str, new Object[0]);
    }

    public static void info(LogDomain logDomain, String str, Throwable th) {
        i(logDomain, str, th);
    }

    public static void init() {
        setStandardErrorMessages(CouchbaseLiteInternal.loadErrorMessages());
    }

    private static void log(LogLevel logLevel, LogDomain logDomain, Throwable th, String str, Object... objArr) {
        String strLookupStandardMessage;
        if (logLevel == null) {
            logLevel = LogLevel.INFO;
        }
        LogSinksImpl logSinks = LogSinksImpl.getLogSinks();
        if (logSinks == null || !logSinks.shouldLog(logLevel, logDomain)) {
            return;
        }
        if (str == null) {
            strLookupStandardMessage = C4Constants.LogDomain.DEFAULT;
        } else {
            strLookupStandardMessage = lookupStandardMessage(str);
            if (objArr != null && objArr.length > 0) {
                strLookupStandardMessage = formatMessage(strLookupStandardMessage, objArr);
            }
        }
        if (th != null) {
            strLookupStandardMessage = strLookupStandardMessage + formatStackTrace(th);
        }
        if (logDomain == null) {
            logDomain = LogDomain.DATABASE;
        }
        logSinks.writeToSinks(logLevel, logDomain, LOG_HEADER + strLookupStandardMessage);
    }

    public static String lookupStandardMessage(String str) {
        if (str == null) {
            return DEFAULT_MSG;
        }
        String str2 = errorMessages == null ? str : errorMessages.get(str);
        return str2 == null ? str : str2;
    }

    public static void setStandardErrorMessages(Map<String, String> map) {
        errorMessages = Collections.unmodifiableMap(new HashMap(map));
    }

    public static void w(LogDomain logDomain, String str) {
        log(LogLevel.WARNING, logDomain, null, str, new Object[0]);
    }

    public static void d(LogDomain logDomain, String str, Throwable th) {
        log(LogLevel.DEBUG, logDomain, th, str, new Object[0]);
    }

    public static void e(LogDomain logDomain, String str, Throwable th) {
        log(LogLevel.ERROR, logDomain, th, str, new Object[0]);
    }

    public static void i(LogDomain logDomain, String str, Throwable th) {
        log(LogLevel.INFO, logDomain, th, str, new Object[0]);
    }

    public static void w(LogDomain logDomain, String str, Throwable th) {
        log(LogLevel.WARNING, logDomain, th, str, new Object[0]);
    }

    public static void d(LogDomain logDomain, String str, Object... objArr) {
        log(LogLevel.DEBUG, logDomain, null, str, objArr);
    }

    public static void e(LogDomain logDomain, String str, Object... objArr) {
        log(LogLevel.ERROR, logDomain, null, str, objArr);
    }

    public static void i(LogDomain logDomain, String str, Object... objArr) {
        log(LogLevel.INFO, logDomain, null, str, objArr);
    }

    public static void w(LogDomain logDomain, String str, Object... objArr) {
        log(LogLevel.WARNING, logDomain, null, str, objArr);
    }

    public static void d(LogDomain logDomain, String str, Throwable th, Object... objArr) {
        log(LogLevel.DEBUG, logDomain, th, str, objArr);
    }

    public static void e(LogDomain logDomain, String str, Throwable th, Object... objArr) {
        log(LogLevel.ERROR, logDomain, th, str, objArr);
    }

    public static void i(LogDomain logDomain, String str, Throwable th, Object... objArr) {
        log(LogLevel.INFO, logDomain, th, str, objArr);
    }

    public static void w(LogDomain logDomain, String str, Throwable th, Object... objArr) {
        log(LogLevel.WARNING, logDomain, th, str, objArr);
    }
}
