package com.microblink.blinkcard.util;

import com.microblink.blinkcard.secured.lIlIIllIll;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class LoggingSettings {
    static {
        lIlIIllIll.llIIlIlIIl();
    }

    public static final void disableMicroblinkLogging() {
        Log.setLogLevel(Log.LogLevel.LOG_QUIET);
        logEnabledNativeSet(false);
    }

    private static native void logEnabledNativeSet(boolean z);
}
