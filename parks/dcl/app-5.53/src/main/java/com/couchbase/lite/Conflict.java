package com.couchbase.lite;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Conflict {
    private final Document localDoc;
    private final Document remoteDoc;

    Conflict(Document document, Document document2) {
        this.localDoc = document;
        this.remoteDoc = document2;
    }

    public String getDocumentId() {
        Document document = this.localDoc;
        if (document != null) {
            return document.getId();
        }
        Document document2 = this.remoteDoc;
        if (document2 != null) {
            return document2.getId();
        }
        return null;
    }

    public Document getLocalDocument() {
        return this.localDoc;
    }

    public Document getRemoteDocument() {
        return this.remoteDoc;
    }
}
