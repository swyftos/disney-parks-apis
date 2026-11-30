package com.couchbase.lite.internal.replicator;

import com.couchbase.lite.ReplicatorStatus;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class ReplicationStatusChange {
    protected final ReplicatorStatus status;

    public ReplicationStatusChange(ReplicatorStatus replicatorStatus) {
        this.status = replicatorStatus;
    }

    public ReplicatorStatus getStatus() {
        return this.status;
    }
}
