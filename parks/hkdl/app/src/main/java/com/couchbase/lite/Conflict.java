package com.couchbase.lite;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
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
