package com.couchbase.lite.internal.sockets;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface SocketFromCore {
    void coreAcksWrite(long j);

    void coreClosed();

    void coreRequestsClose(CloseStatus closeStatus);

    void coreRequestsOpen();

    void coreWrites(byte[] bArr);
}
