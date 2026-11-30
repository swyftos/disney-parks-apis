package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class DocumentReplicationListenerToken extends ListenerToken {
    private final DocumentReplicationListener listener;

    DocumentReplicationListenerToken(Executor executor, DocumentReplicationListener documentReplicationListener, Fn.Consumer<ListenerToken> consumer) {
        super(executor, consumer);
        this.listener = (DocumentReplicationListener) Preconditions.assertNotNull(documentReplicationListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    @Override // com.couchbase.lite.ListenerToken
    public String toString() {
        return "DocumentReplicationListenerToken{" + this.listener + super.toString() + "}";
    }

    void postChange(final DocumentReplication documentReplication) {
        send(new Runnable() { // from class: com.couchbase.lite.DocumentReplicationListenerToken$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.listener.replication(documentReplication);
            }
        });
    }
}
