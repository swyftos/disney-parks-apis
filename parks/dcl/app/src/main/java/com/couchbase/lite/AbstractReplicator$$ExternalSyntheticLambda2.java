package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.core.C4ReplicatorStatus;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class AbstractReplicator$$ExternalSyntheticLambda2 implements C4Replicator.StatusListener {
    public final /* synthetic */ AbstractReplicator f$0;

    public /* synthetic */ AbstractReplicator$$ExternalSyntheticLambda2(AbstractReplicator abstractReplicator) {
        this.f$0 = abstractReplicator;
    }

    @Override // com.couchbase.lite.internal.core.C4Replicator.StatusListener
    public final void statusChanged(C4Replicator c4Replicator, C4ReplicatorStatus c4ReplicatorStatus) {
        this.f$0.dispatchStatusChange(c4Replicator, c4ReplicatorStatus);
    }
}
