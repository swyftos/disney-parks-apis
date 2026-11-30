package com.couchbase.lite.internal.core.peers;

import com.couchbase.lite.CouchbaseLiteError;
import com.couchbase.lite.internal.utils.MathUtils;

/* JADX INFO: loaded from: classes3.dex */
public class TaggedWeakPeerBinding<T> extends WeakPeerBinding<T> {
    public synchronized long reserveKey() {
        long jNextInt;
        do {
            jNextInt = MathUtils.RANDOM.get().nextInt(Integer.MAX_VALUE);
        } while (exists(jNextInt));
        super.set(jNextInt, null);
        return jNextInt;
    }

    @Override // com.couchbase.lite.internal.core.peers.PeerBinding
    public void preBind(long j, T t) {
        if (!exists(j)) {
            throw new CouchbaseLiteError("attempt to use un-reserved key");
        }
    }

    @Override // com.couchbase.lite.internal.core.peers.PeerBinding
    public void preGetBinding(long j) {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException("Key out of bounds: " + j);
        }
    }
}
