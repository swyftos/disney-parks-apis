package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.core.C4ReplicatorStatus;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
