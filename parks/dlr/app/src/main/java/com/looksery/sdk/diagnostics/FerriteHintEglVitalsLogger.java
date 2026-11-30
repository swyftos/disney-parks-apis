package com.looksery.sdk.diagnostics;

import com.looksery.sdk.LSNativeLibraryLoader;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class FerriteHintEglVitalsLogger implements EglVitalsLogger {
    private static FerriteHintEglVitalsLogger instance;

    private FerriteHintEglVitalsLogger() {
        LSNativeLibraryLoader.ensureAllAreLoaded();
    }

    public static synchronized FerriteHintEglVitalsLogger getInstance() {
        try {
            if (instance == null) {
                instance = new FerriteHintEglVitalsLogger();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    private native void nativeLog(String str, String str2);

    @Override // com.looksery.sdk.diagnostics.EglVitalsLogger
    public void log(String str, String str2) {
        nativeLog(str, str2);
    }
}
