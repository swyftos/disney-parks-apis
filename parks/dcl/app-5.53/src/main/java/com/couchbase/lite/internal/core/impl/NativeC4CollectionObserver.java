package com.couchbase.lite.internal.core.impl;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.internal.core.C4CollectionObserver;
import com.couchbase.lite.internal.core.C4DocumentChange;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class NativeC4CollectionObserver implements C4CollectionObserver.NativeImpl {
    private static native long create(long j, long j2) throws LiteCoreException;

    private static native void free(long j);

    private static native C4DocumentChange[] getChanges(long j, int i);

    @Override // com.couchbase.lite.internal.core.C4CollectionObserver.NativeImpl
    public long nCreate(long j, long j2) throws LiteCoreException {
        return create(j, j2);
    }

    @Override // com.couchbase.lite.internal.core.C4CollectionObserver.NativeImpl
    public C4DocumentChange[] nGetChanges(long j, int i) {
        return getChanges(j, i);
    }

    @Override // com.couchbase.lite.internal.core.C4CollectionObserver.NativeImpl
    public void nFree(long j) {
        free(j);
    }
}
