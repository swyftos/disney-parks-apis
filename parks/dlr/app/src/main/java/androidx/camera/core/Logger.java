package androidx.camera.core;

import android.util.Log;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class Logger {
    static final int DEFAULT_MIN_LOG_LEVEL = 3;
    private static final int MAX_TAG_LENGTH = 23;
    private static int sMinLogLevel = 3;

    private Logger() {
    }

    public static void d(String str, String str2) {
        isLogLevelEnabled(truncateTag(str), 3);
    }

    public static void e(String str, String str2) {
        isLogLevelEnabled(truncateTag(str), 6);
    }

    static int getMinLogLevel() {
        return sMinLogLevel;
    }

    public static void i(String str, String str2) {
        isLogLevelEnabled(truncateTag(str), 4);
    }

    public static boolean isDebugEnabled(String str) {
        return isLogLevelEnabled(truncateTag(str), 3);
    }

    public static boolean isErrorEnabled(String str) {
        return isLogLevelEnabled(truncateTag(str), 6);
    }

    public static boolean isInfoEnabled(String str) {
        return isLogLevelEnabled(truncateTag(str), 4);
    }

    private static boolean isLogLevelEnabled(String str, int i6) {
        return sMinLogLevel <= i6 || Log.isLoggable(str, i6);
    }

    public static boolean isVerboseEnabled(String str) {
        return isLogLevelEnabled(truncateTag(str), 2);
    }

    public static boolean isWarnEnabled(String str) {
        return isLogLevelEnabled(truncateTag(str), 5);
    }

    static void resetMinLogLevel() {
        sMinLogLevel = 3;
    }

    static void setMinLogLevel(int i6) {
        sMinLogLevel = i6;
    }

    private static String truncateTag(String str) {
        return str;
    }

    public static void w(String str, String str2) {
        isLogLevelEnabled(truncateTag(str), 5);
    }

    public static void d(String str, String str2, Throwable th) {
        isLogLevelEnabled(truncateTag(str), 3);
    }

    public static void e(String str, String str2, Throwable th) {
        isLogLevelEnabled(truncateTag(str), 6);
    }

    public static void i(String str, String str2, Throwable th) {
        isLogLevelEnabled(truncateTag(str), 4);
    }

    public static void w(String str, String str2, Throwable th) {
        isLogLevelEnabled(truncateTag(str), 5);
    }
}
