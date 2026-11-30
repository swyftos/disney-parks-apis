package com.couchbase.lite;

import com.couchbase.lite.internal.replicator.ReplicationStatusChange;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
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
