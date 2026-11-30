package com.couchbase.lite.internal.fleece.impl;

import com.couchbase.lite.internal.fleece.FLDict;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class NativeFLDict implements FLDict.NativeImpl {
    private static native long count(long j);

    private static native void free(long j);

    private static native long get(long j, byte[] bArr);

    private static native long getCount(long j);

    private static native String getKey(long j);

    private static native long getValue(long j);

    private static native long init(long j);

    private static native boolean next(long j);

    @Override // com.couchbase.lite.internal.fleece.FLDict.NativeImpl
    public long nCount(long j) {
        return count(j);
    }

    @Override // com.couchbase.lite.internal.fleece.FLDict.NativeImpl
    public void nFree(long j) {
        free(j);
    }

    @Override // com.couchbase.lite.internal.fleece.FLDict.NativeImpl
    public long nGet(long j, byte[] bArr) {
        return get(j, bArr);
    }

    @Override // com.couchbase.lite.internal.fleece.FLDict.NativeImpl
    public long nGetCount(long j) {
        return getCount(j);
    }

    @Override // com.couchbase.lite.internal.fleece.FLDict.NativeImpl
    public String nGetKey(long j) {
        return getKey(j);
    }

    @Override // com.couchbase.lite.internal.fleece.FLDict.NativeImpl
    public long nGetValue(long j) {
        return getValue(j);
    }

    @Override // com.couchbase.lite.internal.fleece.FLDict.NativeImpl
    public long nInit(long j) {
        return init(j);
    }

    @Override // com.couchbase.lite.internal.fleece.FLDict.NativeImpl
    public boolean nNext(long j) {
        return next(j);
    }
}
