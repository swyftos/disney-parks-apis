package com.couchbase.lite.internal;

import com.couchbase.lite.internal.core.peers.TaggedWeakPeerBinding;
import com.couchbase.lite.internal.sockets.SocketFromCore;
import com.couchbase.lite.internal.sockets.SocketToCore;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface BaseSocketFactory {
    public static final TaggedWeakPeerBinding<BaseSocketFactory> BOUND_SOCKET_FACTORIES = new TaggedWeakPeerBinding<>();

    SocketFromCore createSocket(SocketToCore socketToCore, String str, String str2, int i, String str3, byte[] bArr);

    static long bindSocketFactory(BaseSocketFactory baseSocketFactory) {
        TaggedWeakPeerBinding<BaseSocketFactory> taggedWeakPeerBinding = BOUND_SOCKET_FACTORIES;
        long jReserveKey = taggedWeakPeerBinding.reserveKey();
        taggedWeakPeerBinding.bind(jReserveKey, baseSocketFactory);
        return jReserveKey;
    }

    static BaseSocketFactory getBoundSocketFactory(long j) {
        return BOUND_SOCKET_FACTORIES.getBinding(j);
    }

    static void unbindSocketFactory(long j) {
        BOUND_SOCKET_FACTORIES.unbind(j);
    }
}
