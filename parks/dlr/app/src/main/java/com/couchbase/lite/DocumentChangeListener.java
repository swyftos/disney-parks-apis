package com.couchbase.lite;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@FunctionalInterface
public interface DocumentChangeListener extends ChangeListener<DocumentChange> {
    @Override // com.couchbase.lite.ChangeListener
    void changed(DocumentChange documentChange);
}
