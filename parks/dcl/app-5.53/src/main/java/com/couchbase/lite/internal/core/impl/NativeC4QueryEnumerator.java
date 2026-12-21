package com.couchbase.lite.internal.core.impl;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.internal.core.C4QueryEnumerator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class NativeC4QueryEnumerator implements C4QueryEnumerator.NativeImpl {
    private static native void free(long j);

    private static native long getColumns(long j);

    private static native long getMissingColumns(long j);

    private static native boolean next(long j) throws LiteCoreException;

    @Override // com.couchbase.lite.internal.core.C4QueryEnumerator.NativeImpl
    public boolean nNext(long j) throws LiteCoreException {
        return next(j);
    }

    @Override // com.couchbase.lite.internal.core.C4QueryEnumerator.NativeImpl
    public void nFree(long j) {
        free(j);
    }

    @Override // com.couchbase.lite.internal.core.C4QueryEnumerator.NativeImpl
    public long nGetColumns(long j) {
        return getColumns(j);
    }

    @Override // com.couchbase.lite.internal.core.C4QueryEnumerator.NativeImpl
    public long nGetMissingColumns(long j) {
        return getMissingColumns(j);
    }
}
