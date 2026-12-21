package com.couchbase.lite.internal.core.impl;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.internal.core.C4DocumentObserver;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class NativeC4DocumentObserver implements C4DocumentObserver.NativeImpl {
    private static native long create(long j, long j2, String str) throws LiteCoreException;

    private static native void free(long j);

    @Override // com.couchbase.lite.internal.core.C4DocumentObserver.NativeImpl
    public long nCreate(long j, long j2, String str) throws LiteCoreException {
        return create(j, j2, str);
    }

    @Override // com.couchbase.lite.internal.core.C4DocumentObserver.NativeImpl
    public void nFree(long j) {
        free(j);
    }
}
