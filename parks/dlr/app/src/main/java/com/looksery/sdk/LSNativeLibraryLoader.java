package com.looksery.sdk;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.snap.nloader.android.NLOader;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Instrumented
public final class LSNativeLibraryLoader {
    private static final String TAG = "LSNativeLibraryLoader";
    private static String sLastLoadErrorMessage = "";
    private static Boolean sNativeLibLoadedSuccessfully;

    private LSNativeLibraryLoader() {
        throw new AssertionError("No instances.");
    }

    public static synchronized boolean checkIfLoadedOrTryToLoad() {
        try {
            if (sNativeLibLoadedSuccessfully == null) {
                try {
                    NLOader.initializeNativeComponent(BuildConfig.LENSCORE_COMPONENT_NAME);
                    sNativeLibLoadedSuccessfully = Boolean.TRUE;
                } catch (Throwable th) {
                    LogInstrumentation.e(TAG, "loadNative failed", th);
                    sLastLoadErrorMessage = th.getMessage();
                    sNativeLibLoadedSuccessfully = Boolean.FALSE;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sNativeLibLoadedSuccessfully.booleanValue();
    }

    public static void ensureAllAreLoaded() {
        if (checkIfLoadedOrTryToLoad()) {
            return;
        }
        throw new IllegalStateException("Native libraries aren't loaded: " + sLastLoadErrorMessage);
    }

    public static String getLastLoadError() {
        return sLastLoadErrorMessage;
    }
}
