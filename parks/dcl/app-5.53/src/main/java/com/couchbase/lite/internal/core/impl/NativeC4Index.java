package com.couchbase.lite.internal.core.impl;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.internal.core.C4Index;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class NativeC4Index implements C4Index.NativeImpl {
    private static native long beginUpdate(long j, int i) throws LiteCoreException;

    private static native void releaseIndex(long j);

    @Override // com.couchbase.lite.internal.core.C4Index.NativeImpl
    public long nBeginUpdate(long j, int i) throws LiteCoreException {
        return beginUpdate(j, i);
    }

    @Override // com.couchbase.lite.internal.core.C4Index.NativeImpl
    public void nReleaseIndex(long j) {
        releaseIndex(j);
    }
}
