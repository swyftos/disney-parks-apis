package com.couchbase.lite.internal.sockets;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public interface SocketFromCore {
    void coreAcksWrite(long j);

    void coreClosed();

    void coreRequestsClose(CloseStatus closeStatus);

    void coreRequestsOpen();

    void coreWrites(byte[] bArr);
}
