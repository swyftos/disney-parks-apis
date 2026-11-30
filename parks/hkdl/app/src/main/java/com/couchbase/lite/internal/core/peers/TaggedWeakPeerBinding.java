package com.couchbase.lite.internal.core.peers;

import com.couchbase.lite.CouchbaseLiteError;
import com.couchbase.lite.Defaults;
import com.couchbase.lite.internal.utils.MathUtils;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class TaggedWeakPeerBinding<T> extends WeakPeerBinding<T> {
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

    public synchronized long reserveKey() {
        long jNextInt;
        do {
            jNextInt = MathUtils.RANDOM.get().nextInt(Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS);
        } while (exists(jNextInt));
        super.set(jNextInt, null);
        return jNextInt;
    }
}
