package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class ReplicatorChangeListenerToken extends ListenerToken {
    private final ReplicatorChangeListener listener;

    ReplicatorChangeListenerToken(Executor executor, ReplicatorChangeListener replicatorChangeListener, Fn.Consumer<ListenerToken> consumer) {
        super(executor, consumer);
        this.listener = (ReplicatorChangeListener) Preconditions.assertNotNull(replicatorChangeListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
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
