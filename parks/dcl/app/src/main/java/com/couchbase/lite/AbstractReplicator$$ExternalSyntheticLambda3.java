package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Replicator;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class AbstractReplicator$$ExternalSyntheticLambda3 implements C4Replicator.DocEndsListener {
    public final /* synthetic */ AbstractReplicator f$0;

    public /* synthetic */ AbstractReplicator$$ExternalSyntheticLambda3(AbstractReplicator abstractReplicator) {
        this.f$0 = abstractReplicator;
    }

    @Override // com.couchbase.lite.internal.core.C4Replicator.DocEndsListener
    public final void documentsEnded(List list, boolean z) {
        this.f$0.dispatchDocumentsEnded(list, z);
    }
}
