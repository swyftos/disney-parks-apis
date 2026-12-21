package com.adobe.marketing.mobile.services;

import com.adobe.marketing.mobile.LoggingMode;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Log {
    public static final String INVALID_FORMAT = "Invalid Format";
    public static final String UNEXPECTED_EMPTY_VALUE = "Unexpected Empty Value";
    public static final String UNEXPECTED_NULL_VALUE = "Unexpected Null Value";
    private static LoggingMode loggingMode = LoggingMode.ERROR;

    private Log() {
    }

    public static void setLogLevel(LoggingMode loggingMode2) {
        loggingMode = loggingMode2;
    }

    public static LoggingMode getLogLevel() {
        return loggingMode;
    }

    public static void trace(String str, String str2, String str3, Object... objArr) {
        Logging loggingService = ServiceProvider.getInstance().getLoggingService();
        if (loggingService == null || loggingMode.id < LoggingMode.VERBOSE.id) {
            return;
        }
        try {
            loggingService.trace(str + "/" + str2, String.format(str3, objArr));
        } catch (Exception unused) {
            loggingService.trace(str2, str3);
        }
    }

    public static void debug(String str, String str2, String str3, Object... objArr) {
        Logging loggingService = ServiceProvider.getInstance().getLoggingService();
        if (loggingService == null || loggingMode.id < LoggingMode.DEBUG.id) {
            return;
        }
        try {
            loggingService.debug(str + "/" + str2, String.format(str3, objArr));
        } catch (Exception unused) {
            loggingService.debug(str2, str3);
        }
    }

    public static void warning(String str, String str2, String str3, Object... objArr) {
        Logging loggingService = ServiceProvider.getInstance().getLoggingService();
        if (loggingService == null || loggingMode.ordinal() < LoggingMode.WARNING.id) {
            return;
        }
        try {
            loggingService.warning(str + "/" + str2, String.format(str3, objArr));
        } catch (Exception unused) {
            loggingService.warning(str2, str3);
        }
    }

    public static void error(String str, String str2, String str3, Object... objArr) {
        Logging loggingService = ServiceProvider.getInstance().getLoggingService();
        if (loggingService == null || loggingMode.ordinal() < LoggingMode.ERROR.id) {
            return;
        }
        try {
            loggingService.error(str + "/" + str2, String.format(str3, objArr));
        } catch (Exception unused) {
            loggingService.error(str2, str3);
        }
    }
}
