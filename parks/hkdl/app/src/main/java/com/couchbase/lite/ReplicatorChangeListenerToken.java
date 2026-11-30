package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class ReplicatorChangeListenerToken extends ListenerToken {
    private final ReplicatorChangeListener listener;

    ReplicatorChangeListenerToken(Executor executor, ReplicatorChangeListener replicatorChangeListener, Fn.Consumer<ListenerToken> consumer) {
        super(executor, consumer);
        this.listener = (ReplicatorChangeListener) Preconditions.assertNotNull(replicatorChangeListener, "listener");
    }

    void postChange(final ReplicatorChange replicatorChange) {
        send(new Runnable() { // from class: com.couchbase.lite.k1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.listener.changed(replicatorChange);
            }
        });
    }

    @Override // com.couchbase.lite.ListenerToken
    public String toString() {
        return "ReplicatorChangeListenerToken{" + this.listener + super.toString() + "}";
    }
}
