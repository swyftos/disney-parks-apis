package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.internal.core.impl.NativeC4;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class C4 {
    private static final NativeImpl NATIVE_IMPL = new NativeC4();

    public interface NativeImpl {
        void nDebug(boolean z);

        void nEnableExtension(String str, String str2) throws LiteCoreException;

        String nGetBuildInfo();

        String nGetMessage(int i, int i2, int i3);

        String nGetVersion();

        void nSetTempDir(String str) throws LiteCoreException;

        void nSetenv(String str, String str2, int i);
    }

    private C4() {
    }

    public static void setEnv(String str, String str2, int i) {
        NATIVE_IMPL.nSetenv(str, str2, i);
    }

    public static String getBuildInfo() {
        return NATIVE_IMPL.nGetBuildInfo();
    }

    public static String getVersion() {
        return NATIVE_IMPL.nGetVersion();
    }

    public static void debug(boolean z) {
        NATIVE_IMPL.nDebug(z);
    }

    public static void setTempDir(String str) throws LiteCoreException {
        NATIVE_IMPL.nSetTempDir(str);
    }

    public static void enableExtension(String str, String str2) throws LiteCoreException {
        NATIVE_IMPL.nEnableExtension(str, str2);
    }

    public static String getMessage(int i, int i2, int i3) {
        return NATIVE_IMPL.nGetMessage(i, i2, i3);
    }
}
