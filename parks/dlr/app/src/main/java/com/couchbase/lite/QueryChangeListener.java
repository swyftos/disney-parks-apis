package com.couchbase.lite;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@FunctionalInterface
public interface QueryChangeListener extends ChangeListener<QueryChange> {
    @Override // com.couchbase.lite.ChangeListener
    void changed(QueryChange queryChange);
}
