package com.couchbase.lite;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@FunctionalInterface
public interface ReplicatorChangeListener extends ChangeListener<ReplicatorChange> {
    @Override // com.couchbase.lite.ChangeListener
    void changed(ReplicatorChange replicatorChange);
}
