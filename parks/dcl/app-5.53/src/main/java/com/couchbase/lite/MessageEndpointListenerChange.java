package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4ReplicatorStatus;
import com.couchbase.lite.internal.replicator.ReplicationStatusChange;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
