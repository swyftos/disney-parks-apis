package org.slf4j;

/* JADX INFO: loaded from: classes10.dex */
public class LoggerFactoryFriend {
    public static void reset() {
        LoggerFactory.g();
    }

    public static void setDetectLoggerNameMismatch(boolean z) {
        LoggerFactory.d = z;
    }
}
