package com.couchbase.lite.internal.fleece.impl;

import com.couchbase.lite.internal.fleece.FLSliceResult;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class NativeFLSliceResult implements FLSliceResult.NativeImpl {
    private static native byte[] getBuf(long j, long j2);

    private static native void release(long j, long j2);

    @Override // com.couchbase.lite.internal.fleece.FLSliceResult.NativeImpl
    public byte[] nGetBuf(long j, long j2) {
        return getBuf(j, j2);
    }

    @Override // com.couchbase.lite.internal.fleece.FLSliceResult.NativeImpl
    public void nRelease(long j, long j2) {
        release(j, j2);
    }
}
