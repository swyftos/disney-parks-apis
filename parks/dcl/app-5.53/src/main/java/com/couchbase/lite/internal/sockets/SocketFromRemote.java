package com.couchbase.lite.internal.sockets;

import java.util.Map;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface SocketFromRemote {
    Object getLock();

    void remoteClosed(CloseStatus closeStatus);

    void remoteFailed(Throwable th);

    void remoteOpened(int i, Map<String, Object> map);

    void remoteRequestsClose(CloseStatus closeStatus);

    void remoteWrites(byte[] bArr);

    void setupRemoteSocketFactory(OkHttpClient.Builder builder);

    public enum Constants implements SocketFromRemote {
        NULL;

        @Override // com.couchbase.lite.internal.sockets.SocketFromRemote
        public void remoteClosed(CloseStatus closeStatus) {
        }

        @Override // com.couchbase.lite.internal.sockets.SocketFromRemote
        public void remoteFailed(Throwable th) {
        }

        @Override // com.couchbase.lite.internal.sockets.SocketFromRemote
        public void remoteOpened(int i, Map<String, Object> map) {
        }

        @Override // com.couchbase.lite.internal.sockets.SocketFromRemote
        public void remoteRequestsClose(CloseStatus closeStatus) {
        }

        @Override // com.couchbase.lite.internal.sockets.SocketFromRemote
        public void remoteWrites(byte[] bArr) {
        }

        @Override // com.couchbase.lite.internal.sockets.SocketFromRemote
        public void setupRemoteSocketFactory(OkHttpClient.Builder builder) {
        }

        @Override // com.couchbase.lite.internal.sockets.SocketFromRemote
        public Object getLock() {
            throw new UnsupportedOperationException();
        }
    }
}
