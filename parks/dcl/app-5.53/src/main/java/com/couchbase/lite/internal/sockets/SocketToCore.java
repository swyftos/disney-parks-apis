package com.couchbase.lite.internal.sockets;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface SocketToCore extends AutoCloseable {
    void ackOpenToCore(int i, byte[] bArr);

    void ackWriteToCore(long j);

    void closeCore(CloseStatus closeStatus);

    Object getLock();

    void init(SocketFromCore socketFromCore);

    void requestCoreClose(CloseStatus closeStatus);

    void writeToCore(byte[] bArr);
}
