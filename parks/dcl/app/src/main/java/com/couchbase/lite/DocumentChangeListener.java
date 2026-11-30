package com.couchbase.lite;

/* JADX INFO: loaded from: classes3.dex */
@FunctionalInterface
public interface DocumentChangeListener extends ChangeListener<DocumentChange> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.couchbase.lite.ChangeListener
    void changed(DocumentChange documentChange);
}
