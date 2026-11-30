package com.couchbase.lite;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@FunctionalInterface
public interface QueryChangeListener extends ChangeListener<QueryChange> {
    @Override // com.couchbase.lite.ChangeListener
    void changed(QueryChange queryChange);
}
