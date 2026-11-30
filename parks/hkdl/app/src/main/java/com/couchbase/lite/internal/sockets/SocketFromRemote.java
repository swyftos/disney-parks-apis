package com.couchbase.lite.internal.sockets;

import java.util.Map;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public interface SocketFromRemote {

    public enum Constants implements SocketFromRemote {
        NULL;

        @Override // com.couchbase.lite.internal.sockets.SocketFromRemote
        public Object getLock() {
            throw new UnsupportedOperationException();
        }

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
    }

    Object getLock();

    void remoteClosed(CloseStatus closeStatus);

    void remoteFailed(Throwable th);

    void remoteOpened(int i, Map<String, Object> map);

    void remoteRequestsClose(CloseStatus closeStatus);

    void remoteWrites(byte[] bArr);

    void setupRemoteSocketFactory(OkHttpClient.Builder builder);
}
