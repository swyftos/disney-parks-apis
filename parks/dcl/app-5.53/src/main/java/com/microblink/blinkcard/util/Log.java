package com.microblink.blinkcard.util;

import android.annotation.SuppressLint;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SuppressLint({"NewApi"})
@Instrumented
public class Log {
    private static int llIIlIlIIl = LogLevel.LOG_WARNINGS_AND_ERRORS.ordinal();
    private static LogWriter IlIllIlIIl = null;

    /* JADX INFO: compiled from: line */
    public enum LogLevel {
        LOG_QUIET,
        LOG_WARNINGS_AND_ERRORS,
        LOG_INFORMATION,
        LOG_DEBUG,
        LOG_VERBOSE
    }

    /* JADX INFO: compiled from: line */
    public interface LogWriter {
        void writeLog(String str, String str2, String str3, Throwable th);
    }

    public static void d(Object obj, String str, Object... objArr) {
        if (llIIlIlIIl >= LogLevel.LOG_DEBUG.ordinal()) {
            String strLlIIlIlIIl = llIIlIlIIl(obj);
            String strLlIIlIlIIl2 = llIIlIlIIl(str, objArr);
            LogInstrumentation.d(strLlIIlIlIIl, strLlIIlIlIIl2);
            llIIlIlIIl("[D]", strLlIIlIlIIl, strLlIIlIlIIl2, null);
        }
    }

    public static void e(Object obj, String str, Object... objArr) {
        if (llIIlIlIIl >= LogLevel.LOG_WARNINGS_AND_ERRORS.ordinal()) {
            String strLlIIlIlIIl = llIIlIlIIl(obj);
            String strLlIIlIlIIl2 = llIIlIlIIl(str, objArr);
            LogInstrumentation.e(strLlIIlIlIIl, strLlIIlIlIIl2);
            llIIlIlIIl("[E]", strLlIIlIlIIl, strLlIIlIlIIl2, null);
        }
    }

    public static LogLevel getCurrentLogLevel() {
        return LogLevel.values()[llIIlIlIIl];
    }

    public static int getLineNumber() {
        if (Thread.currentThread().getStackTrace().length > 5) {
            return Thread.currentThread().getStackTrace()[5].getLineNumber();
        }
        return -1;
    }

    public static LogWriter getLogWriter() {
        return IlIllIlIIl;
    }

    public static String getThreadName() {
        return "@" + Thread.currentThread().getName();
    }

    public static void i(Object obj, String str, Object... objArr) {
        if (llIIlIlIIl >= LogLevel.LOG_INFORMATION.ordinal()) {
            String strLlIIlIlIIl = llIIlIlIIl(obj);
            String strLlIIlIlIIl2 = llIIlIlIIl(str, objArr);
            LogInstrumentation.i(strLlIIlIlIIl, strLlIIlIlIIl2);
            llIIlIlIIl("[I]", strLlIIlIlIIl, strLlIIlIlIIl2, null);
        }
    }

    private static String llIIlIlIIl(String str, Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit = str.split("(?<!\\\\)\\{\\}", -1);
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            int i3 = i + 1;
            sb.append(strArrSplit[i]);
            if (i3 < strArrSplit.length) {
                if (i2 >= objArr.length) {
                    throw new RuntimeException("missing parameter for log message '" + str + "'");
                }
                sb.append(objArr[i2]);
                i2++;
            }
            i = i3;
        }
        return sb.toString();
    }

    public static void setLogLevel(LogLevel logLevel) {
        llIIlIlIIl = logLevel.ordinal();
    }

    public static void setLogWriter(LogWriter logWriter) {
        IlIllIlIIl = logWriter;
    }

    public static void v(Object obj, String str, Object... objArr) {
        if (llIIlIlIIl >= LogLevel.LOG_VERBOSE.ordinal()) {
            String strLlIIlIlIIl = llIIlIlIIl(obj);
            String strLlIIlIlIIl2 = llIIlIlIIl(str, objArr);
            LogInstrumentation.v(strLlIIlIlIIl, strLlIIlIlIIl2);
            llIIlIlIIl("[V]", strLlIIlIlIIl, strLlIIlIlIIl2, null);
        }
    }

    public static void w(Object obj, String str, Object... objArr) {
        if (llIIlIlIIl >= LogLevel.LOG_WARNINGS_AND_ERRORS.ordinal()) {
            String strLlIIlIlIIl = llIIlIlIIl(obj);
            String strLlIIlIlIIl2 = llIIlIlIIl(str, objArr);
            LogInstrumentation.w(strLlIIlIlIIl, strLlIIlIlIIl2);
            llIIlIlIIl("[W]", strLlIIlIlIIl, strLlIIlIlIIl2, null);
        }
    }

    @SuppressLint({"ObsoleteSdkInt"})
    public static void wtf(Object obj, String str, Object... objArr) {
        if (llIIlIlIIl >= LogLevel.LOG_WARNINGS_AND_ERRORS.ordinal()) {
            String strLlIIlIlIIl = llIIlIlIIl(obj);
            String strLlIIlIlIIl2 = llIIlIlIIl(str, objArr);
            android.util.Log.wtf(strLlIIlIlIIl, strLlIIlIlIIl2);
            llIIlIlIIl("[WTF]", strLlIIlIlIIl, strLlIIlIlIIl2, null);
        }
    }

    public static void d(Object obj, Throwable th, String str, Object... objArr) {
        if (llIIlIlIIl >= LogLevel.LOG_DEBUG.ordinal()) {
            String strLlIIlIlIIl = llIIlIlIIl(obj);
            String strLlIIlIlIIl2 = llIIlIlIIl(str, objArr);
            LogInstrumentation.d(strLlIIlIlIIl, strLlIIlIlIIl2, th);
            llIIlIlIIl("[D]", strLlIIlIlIIl, strLlIIlIlIIl2, th);
        }
    }

    public static void e(Object obj, Throwable th, String str, Object... objArr) {
        if (llIIlIlIIl >= LogLevel.LOG_WARNINGS_AND_ERRORS.ordinal()) {
            String strLlIIlIlIIl = llIIlIlIIl(obj);
            String strLlIIlIlIIl2 = llIIlIlIIl(str, objArr);
            LogInstrumentation.e(strLlIIlIlIIl, strLlIIlIlIIl2, th);
            llIIlIlIIl("[E]", strLlIIlIlIIl, strLlIIlIlIIl2, th);
        }
    }

    public static void i(Object obj, Throwable th, String str, Object... objArr) {
        if (llIIlIlIIl >= LogLevel.LOG_INFORMATION.ordinal()) {
            String strLlIIlIlIIl = llIIlIlIIl(obj);
            String strLlIIlIlIIl2 = llIIlIlIIl(str, objArr);
            LogInstrumentation.i(strLlIIlIlIIl, strLlIIlIlIIl2, th);
            llIIlIlIIl("[I]", strLlIIlIlIIl, strLlIIlIlIIl2, th);
        }
    }

    public static void v(Object obj, Throwable th, String str, Object... objArr) {
        if (llIIlIlIIl >= LogLevel.LOG_VERBOSE.ordinal()) {
            String strLlIIlIlIIl = llIIlIlIIl(obj);
            String strLlIIlIlIIl2 = llIIlIlIIl(str, objArr);
            LogInstrumentation.v(strLlIIlIlIIl, strLlIIlIlIIl2, th);
            llIIlIlIIl("[V]", strLlIIlIlIIl, strLlIIlIlIIl2, th);
        }
    }

    public static void w(Object obj, Throwable th, String str, Object... objArr) {
        if (llIIlIlIIl >= LogLevel.LOG_WARNINGS_AND_ERRORS.ordinal()) {
            String strLlIIlIlIIl = llIIlIlIIl(obj);
            String strLlIIlIlIIl2 = llIIlIlIIl(str, objArr);
            LogInstrumentation.w(strLlIIlIlIIl, strLlIIlIlIIl2, th);
            llIIlIlIIl("[W]", strLlIIlIlIIl, strLlIIlIlIIl2, th);
        }
    }

    @SuppressLint({"ObsoleteSdkInt"})
    public static void wtf(Object obj, Throwable th, String str, Object... objArr) {
        if (llIIlIlIIl >= LogLevel.LOG_WARNINGS_AND_ERRORS.ordinal()) {
            String strLlIIlIlIIl = llIIlIlIIl(obj);
            String strLlIIlIlIIl2 = llIIlIlIIl(str, objArr);
            android.util.Log.wtf(strLlIIlIlIIl, strLlIIlIlIIl2, th);
            llIIlIlIIl("[WTF]", strLlIIlIlIIl, strLlIIlIlIIl2, th);
        }
    }

    private static String llIIlIlIIl(Object obj) {
        String strConcat;
        if (obj == null) {
            strConcat = "";
        } else if (obj instanceof String) {
            strConcat = (String) obj;
        } else if (obj instanceof Class) {
            strConcat = ((Class) obj).getSimpleName().concat(".java");
        } else {
            strConcat = obj.getClass().getSimpleName().concat(".java");
        }
        return strConcat + ":" + getLineNumber() + getThreadName();
    }

    private static void llIIlIlIIl(String str, String str2, String str3, Throwable th) {
        LogWriter logWriter = IlIllIlIIl;
        if (logWriter != null) {
            logWriter.writeLog(str, str2, str3, th);
        }
    }
}
