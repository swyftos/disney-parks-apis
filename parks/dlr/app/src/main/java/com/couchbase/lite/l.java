package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.core.C4ReplicatorStatus;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final /* synthetic */ class l implements C4Replicator.StatusListener {
    public final /* synthetic */ AbstractReplicator a;

    public /* synthetic */ l(AbstractReplicator abstractReplicator) {
        this.a = abstractReplicator;
    }

    @Override // com.couchbase.lite.internal.core.C4Replicator.StatusListener
    public final void statusChanged(C4Replicator c4Replicator, C4ReplicatorStatus c4ReplicatorStatus) {
        this.a.dispatchStatusChange(c4Replicator, c4ReplicatorStatus);
    }
}
