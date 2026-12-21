package com.couchbase.lite;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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

    public String getDocumentID() {
        return this.documentID;
    }

    public String toString() {
        return "DocumentChange{" + this.collection + ", " + this.documentID + "}";
    }

    @Deprecated
    public Database getDatabase() {
        return this.collection.getDatabase();
    }
}
