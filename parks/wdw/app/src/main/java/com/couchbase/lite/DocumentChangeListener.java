package com.couchbase.lite;

/* JADX INFO: loaded from: classes32.dex */
@FunctionalInterface
public interface DocumentChangeListener extends ChangeListener<DocumentChange> {
    @Override // com.couchbase.lite.ChangeListener
    void changed(DocumentChange documentChange);
}
