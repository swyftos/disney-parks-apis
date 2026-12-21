package com.couchbase.lite.internal.sockets;

import java.net.URI;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface SocketToRemote extends AutoCloseable {
    void cancelRemote();

    boolean closeRemote(CloseStatus closeStatus);

    void init(SocketFromRemote socketFromRemote);

    boolean openRemote(URI uri, Map<String, Object> map);

    boolean writeToRemote(byte[] bArr);
}
