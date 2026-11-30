package com.couchbase.lite;

/* JADX INFO: loaded from: classes32.dex */
@FunctionalInterface
public interface ReplicatorChangeListener extends ChangeListener<ReplicatorChange> {
    @Override // com.couchbase.lite.ChangeListener
    void changed(ReplicatorChange replicatorChange);
}
