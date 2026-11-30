package com.couchbase.lite;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class DocumentChange {
    private final Collection collection;
    private final String documentID;

    DocumentChange(Collection collection, String str) {
        this.collection = collection;
        this.documentID = str;
    }

    public Collection getCollection() {
        return this.collection;
    }

    @Deprecated
    public Database getDatabase() {
        return this.collection.getDatabase();
    }

    public String getDocumentID() {
        return this.documentID;
    }

    public String toString() {
        return "DocumentChange{" + this.collection + ", " + this.documentID + "}";
    }
}
