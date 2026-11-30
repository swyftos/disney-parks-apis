package com.couchbase.lite;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DocumentReplication {
    private final List<ReplicatedDocument> documents;
    private final boolean pushing;
    private final Replicator replicator;

    DocumentReplication(Replicator replicator, boolean z, List<ReplicatedDocument> list) {
        this.replicator = replicator;
        this.pushing = z;
        this.documents = list;
    }

    public List<ReplicatedDocument> getDocuments() {
        return this.documents;
    }

    public Replicator getReplicator() {
        return this.replicator;
    }

    public boolean isPush() {
        return this.pushing;
    }

    public String toString() {
        return "DocumentReplication{#" + this.documents.size() + " @" + this.replicator + "}";
    }
}
