package com.couchbase.lite;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@FunctionalInterface
public interface ReplicatorChangeListener extends ChangeListener<ReplicatorChange> {
    @Override // com.couchbase.lite.ChangeListener
    void changed(ReplicatorChange replicatorChange);
}
