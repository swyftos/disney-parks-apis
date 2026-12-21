package com.couchbase.lite.internal.core.impl;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.internal.core.C4IndexUpdater;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class NativeC4IndexUpdater implements C4IndexUpdater.NativeImpl {
    private static native void close(long j);

    private static native long count(long j);

    private static native void finish(long j) throws LiteCoreException;

    private static native void setVectorAt(long j, long j2, float[] fArr) throws LiteCoreException;

    private static native boolean skipVectorAt(long j, long j2);

    private static native long valueAt(long j, long j2);

    @Override // com.couchbase.lite.internal.core.C4IndexUpdater.NativeImpl
    public long nGetCount(long j) {
        return count(j);
    }

    @Override // com.couchbase.lite.internal.core.C4IndexUpdater.NativeImpl
    public long nGetValueAt(long j, long j2) {
        return valueAt(j, j2);
    }

    @Override // com.couchbase.lite.internal.core.C4IndexUpdater.NativeImpl
    public void nSetVectorAt(long j, long j2, float[] fArr) throws LiteCoreException {
        setVectorAt(j, j2, fArr);
    }

    @Override // com.couchbase.lite.internal.core.C4IndexUpdater.NativeImpl
    public boolean nSkipVectorAt(long j, long j2) {
        return skipVectorAt(j, j2);
    }

    @Override // com.couchbase.lite.internal.core.C4IndexUpdater.NativeImpl
    public void nFinish(long j) throws LiteCoreException {
        finish(j);
    }

    @Override // com.couchbase.lite.internal.core.C4IndexUpdater.NativeImpl
    public void nClose(long j) {
        close(j);
    }
}
