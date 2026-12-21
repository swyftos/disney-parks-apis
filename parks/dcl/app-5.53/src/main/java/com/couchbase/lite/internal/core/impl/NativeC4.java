package com.couchbase.lite.internal.core.impl;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.internal.core.C4;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class NativeC4 implements C4.NativeImpl {
    private static native void debug(boolean z);

    private static native void enableExtension(String str, String str2) throws LiteCoreException;

    public static native String getBuildInfo();

    private static native String getMessage(int i, int i2, int i3);

    public static native String getVersion();

    private static native void setTempDir(String str) throws LiteCoreException;

    public static native void setenv(String str, String str2, int i);

    @Override // com.couchbase.lite.internal.core.C4.NativeImpl
    public void nSetenv(String str, String str2, int i) {
        setenv(str, str2, i);
    }

    @Override // com.couchbase.lite.internal.core.C4.NativeImpl
    public String nGetBuildInfo() {
        return getBuildInfo();
    }

    @Override // com.couchbase.lite.internal.core.C4.NativeImpl
    public String nGetVersion() {
        return getVersion();
    }

    @Override // com.couchbase.lite.internal.core.C4.NativeImpl
    public void nDebug(boolean z) {
        debug(z);
    }

    @Override // com.couchbase.lite.internal.core.C4.NativeImpl
    public void nSetTempDir(String str) throws LiteCoreException {
        setTempDir(str);
    }

    @Override // com.couchbase.lite.internal.core.C4.NativeImpl
    public void nEnableExtension(String str, String str2) throws LiteCoreException {
        enableExtension(str, str2);
    }

    @Override // com.couchbase.lite.internal.core.C4.NativeImpl
    public String nGetMessage(int i, int i2, int i3) {
        return getMessage(i, i2, i3);
    }
}
