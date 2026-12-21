package com.couchbase.lite;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DocumentReplication {
    private final List<ReplicatedDocument> documents;
    private final boolean pushing;
    private final Replicator replicator;

    DocumentReplication(Replicator replicator, boolean z, List<ReplicatedDocument> list) {
        this.replicator = replicator;
        this.pushing = z;
        this.documents = list;
    }

    public Replicator getReplicator() {
        return this.replicator;
    }

    public boolean isPush() {
        return this.pushing;
    }

    public List<ReplicatedDocument> getDocuments() {
        return this.documents;
    }

    public String toString() {
        return "DocumentReplication{#" + this.documents.size() + " @" + this.replicator + "}";
    }
}
