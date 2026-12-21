package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
final class ReplicatorChangeListenerToken extends ListenerToken {
    private final ReplicatorChangeListener listener;

    ReplicatorChangeListenerToken(Executor executor, ReplicatorChangeListener replicatorChangeListener, Fn.Consumer<ListenerToken> consumer) {
        super(executor, consumer);
        this.listener = (ReplicatorChangeListener) Preconditions.assertNotNull(replicatorChangeListener, "listener");
    }

    @Override // com.couchbase.lite.ListenerToken
    public String toString() {
        return "ReplicatorChangeListenerToken{" + this.listener + super.toString() + "}";
    }

    void postChange(final ReplicatorChange replicatorChange) {
        send(new Runnable() { // from class: com.couchbase.lite.ReplicatorChangeListenerToken$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.listener.changed(replicatorChange);
            }
        });
    }
}
