package com.couchbase.lite.internal.core.peers;

import com.couchbase.lite.CouchbaseLiteError;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class PeerBinding<T> {
    public abstract void clear();

    protected abstract boolean exists(long j);

    protected abstract T get(long j);

    public abstract Set<Long> keySet();

    protected abstract void preBind(long j, T t);

    protected abstract void preGetBinding(long j);

    protected abstract void remove(long j);

    protected abstract void set(long j, T t);

    public abstract int size();

    PeerBinding() {
    }

    public synchronized void bind(long j, T t) {
        preBind(j, t);
        T t2 = get(j);
        if (t2 == t) {
            return;
        }
        if (t2 == null) {
            set(j, t);
            return;
        }
        throw new CouchbaseLiteError("Attempt to rebind peer @x" + Long.toHexString(j));
    }

    public synchronized T getBinding(long j) {
        preGetBinding(j);
        return get(j);
    }

    public synchronized void unbind(long j) {
        remove(j);
    }
}
