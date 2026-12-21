package com.couchbase.lite.internal.core.impl;

import com.couchbase.lite.internal.core.C4Log;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class NativeC4Log implements C4Log.NativeImpl {
    private static native void log(String str, int i, String str2);

    private static native void setBinaryFileLevel(int i);

    private static native void setCallbackLevel(int i);

    private static native void setLevel(String str, int i);

    private static native void writeToBinaryFile(String str, int i, int i2, long j, boolean z, String str2);

    @Override // com.couchbase.lite.internal.core.C4Log.NativeImpl
    public void nLog(String str, int i, String str2) {
        log(str, i, str2);
    }

    @Override // com.couchbase.lite.internal.core.C4Log.NativeImpl
    public void nSetLevel(String str, int i) {
        setLevel(str, i);
    }

    @Override // com.couchbase.lite.internal.core.C4Log.NativeImpl
    public void nSetCallbackLevel(int i) {
        setCallbackLevel(i);
    }

    @Override // com.couchbase.lite.internal.core.C4Log.NativeImpl
    public void nSetBinaryFileLevel(int i) {
        setBinaryFileLevel(i);
    }

    @Override // com.couchbase.lite.internal.core.C4Log.NativeImpl
    public void nWriteToBinaryFile(String str, int i, int i2, long j, boolean z, String str2) {
        writeToBinaryFile(str, i, i2, j, z, str2);
    }
}
