package com.couchbase.lite.internal.core.peers;

import com.couchbase.lite.CouchbaseLiteError;
import com.couchbase.lite.internal.utils.MathUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
