package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Replicator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final /* synthetic */ class m implements C4Replicator.DocEndsListener {
    public final /* synthetic */ AbstractReplicator a;

    public /* synthetic */ m(AbstractReplicator abstractReplicator) {
        this.a = abstractReplicator;
    }

    @Override // com.couchbase.lite.internal.core.C4Replicator.DocEndsListener
    public final void documentsEnded(List list, boolean z) {
        this.a.dispatchDocumentsEnded(list, z);
    }
}
