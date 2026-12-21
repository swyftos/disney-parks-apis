package com.couchbase.lite.internal.fleece.impl;

import com.couchbase.lite.internal.fleece.FLArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class NativeFLArray implements FLArray.NativeImpl {
    private static native long count(long j);

    private static native void free(long j);

    private static native long get(long j, long j2);

    private static native long getValue(long j);

    private static native long getValueAt(long j, int i);

    private static native long init(long j);

    private static native boolean next(long j);

    @Override // com.couchbase.lite.internal.fleece.FLArray.NativeImpl
    public long nCount(long j) {
        return count(j);
    }

    @Override // com.couchbase.lite.internal.fleece.FLArray.NativeImpl
    public long nGet(long j, long j2) {
        return get(j, j2);
    }

    @Override // com.couchbase.lite.internal.fleece.FLArray.NativeImpl
    public long nInit(long j) {
        return init(j);
    }

    @Override // com.couchbase.lite.internal.fleece.FLArray.NativeImpl
    public long nGetValue(long j) {
        return getValue(j);
    }

    @Override // com.couchbase.lite.internal.fleece.FLArray.NativeImpl
    public long nGetValueAt(long j, int i) {
        return getValueAt(j, i);
    }

    @Override // com.couchbase.lite.internal.fleece.FLArray.NativeImpl
    public boolean nNext(long j) {
        return next(j);
    }

    @Override // com.couchbase.lite.internal.fleece.FLArray.NativeImpl
    public void nFree(long j) {
        free(j);
    }
}
