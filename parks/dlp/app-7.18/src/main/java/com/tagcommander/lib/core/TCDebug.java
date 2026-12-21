package com.tagcommander.lib.core;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class TCDebug {
    private static boolean blockHits = false;
    private static int logLevel = 10;
    private static boolean prettyFormat = false;

    public static void setDebugLevel(int i) {
        logLevel = i;
    }

    public static void enablePrettyFormat(boolean z) {
        prettyFormat = z;
    }

    public static void setNotificationLog(Boolean bool) {
        TCLogger.getInstance().setLogNotification(bool);
    }

    public static void blockHits(Boolean bool) {
        blockHits = bool.booleanValue();
    }

    static int getLogLevel() {
        return logLevel;
    }

    static boolean isPrettyFormatEnabled() {
        return prettyFormat;
    }

    public static boolean areHitBlocked() {
        return blockHits;
    }
}
