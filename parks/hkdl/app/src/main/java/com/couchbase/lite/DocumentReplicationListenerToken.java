package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class DocumentReplicationListenerToken extends ListenerToken {
    private final DocumentReplicationListener listener;

    DocumentReplicationListenerToken(Executor executor, DocumentReplicationListener documentReplicationListener, Fn.Consumer<ListenerToken> consumer) {
        super(executor, consumer);
        this.listener = (DocumentReplicationListener) Preconditions.assertNotNull(documentReplicationListener, "listener");
    }

    void postChange(final DocumentReplication documentReplication) {
        send(new Runnable() { // from class: com.couchbase.lite.a1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.listener.replication(documentReplication);
            }
        });
    }

    @Override // com.couchbase.lite.ListenerToken
    public String toString() {
        return "DocumentReplicationListenerToken{" + this.listener + super.toString() + "}";
    }
}
