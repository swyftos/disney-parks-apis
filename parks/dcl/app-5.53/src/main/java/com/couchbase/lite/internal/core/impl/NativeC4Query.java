package com.couchbase.lite.internal.core.impl;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.internal.core.C4Query;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class NativeC4Query implements C4Query.NativeImpl {
    private static native int columnCount(long j);

    private static native String columnName(long j, int i);

    private static native long createQuery(long j, int i, String str) throws LiteCoreException;

    private static native String explain(long j);

    private static native void free(long j);

    private static native long run(long j, long j2, long j3) throws LiteCoreException;

    private static native void setParameters(long j, long j2, long j3);

    @Override // com.couchbase.lite.internal.core.C4Query.NativeImpl
    public long nCreateQuery(long j, int i, String str) throws LiteCoreException {
        return createQuery(j, i, str);
    }

    @Override // com.couchbase.lite.internal.core.C4Query.NativeImpl
    public void nSetParameters(long j, long j2, long j3) {
        setParameters(j, j2, j3);
    }

    @Override // com.couchbase.lite.internal.core.C4Query.NativeImpl
    public String nExplain(long j) {
        return explain(j);
    }

    @Override // com.couchbase.lite.internal.core.C4Query.NativeImpl
    public long nRun(long j, long j2, long j3) throws LiteCoreException {
        return run(j, j2, j3);
    }

    @Override // com.couchbase.lite.internal.core.C4Query.NativeImpl
    public int nColumnCount(long j) {
        return columnCount(j);
    }

    @Override // com.couchbase.lite.internal.core.C4Query.NativeImpl
    public String nColumnName(long j, int i) {
        return columnName(j, i);
    }

    @Override // com.couchbase.lite.internal.core.C4Query.NativeImpl
    public void nFree(long j) {
        free(j);
    }
}
