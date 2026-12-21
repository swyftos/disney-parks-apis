package com.couchbase.lite;

import com.couchbase.lite.internal.replicator.ReplicationStatusChange;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ReplicatorChange extends ReplicationStatusChange {
    private final Replicator replicator;

    ReplicatorChange(Replicator replicator, ReplicatorStatus replicatorStatus) {
        super(replicatorStatus);
        this.replicator = replicator;
    }

    public Replicator getReplicator() {
        return this.replicator;
    }

    public String toString() {
        return "ReplicatorChange{" + this.replicator + " => " + this.status + '}';
    }
}
