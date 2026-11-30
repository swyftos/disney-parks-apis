package androidx.camera.core;

import android.util.Log;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class Logger {
    static final int DEFAULT_MIN_LOG_LEVEL = 3;
    private static final int MAX_TAG_LENGTH = 23;
    private static int sMinLogLevel = 3;

    private Logger() {
    }

    public static void d(String str, String str2) {
        d(str, str2, null);
    }

    public static void e(String str, String str2) {
        e(str, str2, null);
    }

    public static void i(String str, String str2) {
        i(str, str2, null);
    }

    public static boolean isDebugEnabled(String str) {
        return sMinLogLevel <= 3 || Log.isLoggable(truncateTag(str), 3);
    }

    public static boolean isErrorEnabled(String str) {
        return sMinLogLevel <= 6 || Log.isLoggable(truncateTag(str), 6);
    }

    public static boolean isInfoEnabled(String str) {
        return sMinLogLevel <= 4 || Log.isLoggable(truncateTag(str), 4);
    }

    public static boolean isWarnEnabled(String str) {
        return sMinLogLevel <= 5 || Log.isLoggable(truncateTag(str), 5);
    }

    static void resetMinLogLevel() {
        sMinLogLevel = 3;
    }

    static void setMinLogLevel(int i6) {
        sMinLogLevel = i6;
    }

    private static String truncateTag(String str) {
        str.length();
        return str;
    }

    public static void w(String str, String str2) {
        w(str, str2, null);
    }

    public static void d(String str, String str2, Throwable th) {
        if (isDebugEnabled(str)) {
            truncateTag(str);
        }
    }

    public static void e(String str, String str2, Throwable th) {
        if (isErrorEnabled(str)) {
            truncateTag(str);
        }
    }

    public static void i(String str, String str2, Throwable th) {
        if (isInfoEnabled(str)) {
            truncateTag(str);
        }
    }

    public static void w(String str, String str2, Throwable th) {
        if (isWarnEnabled(str)) {
            truncateTag(str);
        }
    }
}
