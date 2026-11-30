package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4ReplicatorStatus;
import com.couchbase.lite.internal.replicator.ReplicationStatusChange;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class MessageEndpointListenerChange extends ReplicationStatusChange {
    private final MessageEndpointConnection connection;

    MessageEndpointListenerChange(MessageEndpointConnection messageEndpointConnection, C4ReplicatorStatus c4ReplicatorStatus) {
        super(new ReplicatorStatus(c4ReplicatorStatus));
        this.connection = messageEndpointConnection;
    }

    public MessageEndpointConnection getConnection() {
        return this.connection;
    }

    public String toString() {
        return "MessageEndpointListenerChange{" + this.connection + ", " + this.status + "}";
    }
}
