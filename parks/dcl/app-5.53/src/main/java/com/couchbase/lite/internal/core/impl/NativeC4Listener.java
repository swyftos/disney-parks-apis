package com.couchbase.lite.internal.core.impl;

import com.couchbase.lite.ConnectionStatus;
import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.internal.core.C4Listener;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class NativeC4Listener implements C4Listener.NativeImpl {
    private static native void free(long j);

    private static native ConnectionStatus getConnectionStatus(long j);

    private static native int getPort(long j);

    private static native String getUriFromPath(String str);

    private static native List<String> getUrls(long j, long j2) throws LiteCoreException;

    private static native void shareDbCollections(long j, String str, long j2, long[] jArr) throws LiteCoreException;

    private static native long startHttp(int i, String str, int i2, long j, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) throws LiteCoreException;

    private static native long startTls(int i, String str, int i2, long j, long j2, byte[] bArr, boolean z, byte[] bArr2, String str2, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) throws LiteCoreException;

    @Override // com.couchbase.lite.internal.core.C4Listener.NativeImpl
    public long nStartHttp(long j, int i, String str, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) throws LiteCoreException {
        return startHttp(i, str, i2, j, str2, z, z2, z3, z4, z5, z6);
    }

    @Override // com.couchbase.lite.internal.core.C4Listener.NativeImpl
    public long nStartTls(long j, int i, String str, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, long j2, byte[] bArr, boolean z6, byte[] bArr2, boolean z7) throws LiteCoreException {
        return startTls(i, str, i2, j, j2, bArr, z6, bArr2, str2, z, z2, z3, z4, z5, z7);
    }

    @Override // com.couchbase.lite.internal.core.C4Listener.NativeImpl
    public void nFree(long j) {
        free(j);
    }

    @Override // com.couchbase.lite.internal.core.C4Listener.NativeImpl
    public void nShareDbCollections(long j, String str, long j2, long[] jArr) throws LiteCoreException {
        shareDbCollections(j, str, j2, jArr);
    }

    @Override // com.couchbase.lite.internal.core.C4Listener.NativeImpl
    public List<String> nGetUrls(long j, long j2) throws LiteCoreException {
        return getUrls(j, j2);
    }

    @Override // com.couchbase.lite.internal.core.C4Listener.NativeImpl
    public int nGetPort(long j) {
        return getPort(j);
    }

    @Override // com.couchbase.lite.internal.core.C4Listener.NativeImpl
    public ConnectionStatus nGetConnectionStatus(long j) {
        return getConnectionStatus(j);
    }

    @Override // com.couchbase.lite.internal.core.C4Listener.NativeImpl
    public String nGetUriFromPath(String str) {
        return getUriFromPath(str);
    }
}
