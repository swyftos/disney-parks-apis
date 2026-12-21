package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
final class DocumentReplicationListenerToken extends ListenerToken {
    private final DocumentReplicationListener listener;

    DocumentReplicationListenerToken(Executor executor, DocumentReplicationListener documentReplicationListener, Fn.Consumer<ListenerToken> consumer) {
        super(executor, consumer);
        this.listener = (DocumentReplicationListener) Preconditions.assertNotNull(documentReplicationListener, "listener");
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
