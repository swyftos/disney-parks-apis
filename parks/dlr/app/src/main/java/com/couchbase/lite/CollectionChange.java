package com.couchbase.lite;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class CollectionChange extends DatabaseChange {
    CollectionChange(Collection collection, List<String> list) {
        super(collection, list);
    }

    @Override // com.couchbase.lite.DatabaseChange
    public String toString() {
        return "CollectionChange{" + getCollection() + ": " + getDocumentIDs() + '}';
    }
}
