package com.couchbase.lite.internal.core.impl;

import com.couchbase.lite.internal.core.C4Socket;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class NativeC4Socket implements C4Socket.NativeImpl {
    private static native void closeRequested(long j, int i, String str);

    private static native void closed(long j, int i, int i2, String str);

    private static native void completedWrite(long j, long j2);

    private static native long fromNative(long j, String str, String str2, int i, String str3, int i2);

    private static native void gotHTTPResponse(long j, int i, byte[] bArr);

    private static native void opened(long j);

    private static native void received(long j, byte[] bArr);

    private static native void retain(long j);

    @Override // com.couchbase.lite.internal.core.C4Socket.NativeImpl
    public long nFromNative(long j, String str, String str2, int i, String str3, int i2) {
        return fromNative(j, str, str2, i, str3, i2);
    }

    @Override // com.couchbase.lite.internal.core.C4Socket.NativeImpl
    public void nRetain(long j) {
        retain(j);
    }

    @Override // com.couchbase.lite.internal.core.C4Socket.NativeImpl
    public void nOpened(long j) {
        opened(j);
    }

    @Override // com.couchbase.lite.internal.core.C4Socket.NativeImpl
    public void nGotHTTPResponse(long j, int i, byte[] bArr) {
        gotHTTPResponse(j, i, bArr);
    }

    @Override // com.couchbase.lite.internal.core.C4Socket.NativeImpl
    public void nCompletedWrite(long j, long j2) {
        completedWrite(j, j2);
    }

    @Override // com.couchbase.lite.internal.core.C4Socket.NativeImpl
    public void nReceived(long j, byte[] bArr) {
        received(j, bArr);
    }

    @Override // com.couchbase.lite.internal.core.C4Socket.NativeImpl
    public void nCloseRequested(long j, int i, String str) {
        closeRequested(j, i, str);
    }

    @Override // com.couchbase.lite.internal.core.C4Socket.NativeImpl
    public void nClosed(long j, int i, int i2, String str) {
        closed(j, i, i2, str);
    }
}
