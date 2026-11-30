package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.EnumSet;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ReplicatedDocument {
    private final String docId;
    private volatile CouchbaseLiteException error;
    private final EnumSet<DocumentFlag> flags;
    private final String name;
    private final String scope;

    ReplicatedDocument(String str, String str2, String str3, int i, CouchbaseLiteException couchbaseLiteException) {
        this.scope = str;
        this.name = str2;
        this.docId = str3;
        this.error = couchbaseLiteException;
        EnumSet<DocumentFlag> enumSetNoneOf = EnumSet.noneOf(DocumentFlag.class);
        this.flags = enumSetNoneOf;
        if (C4Constants.hasFlags(i, 1)) {
            enumSetNoneOf.add(DocumentFlag.DELETED);
        }
        if (C4Constants.hasFlags(i, 128)) {
            enumSetNoneOf.add(DocumentFlag.ACCESS_REMOVED);
        }
    }

    public String getCollection() {
        return this.name;
    }

    @Deprecated
    public String getCollectionName() {
        return this.name;
    }

    @Deprecated
    public String getCollectionScope() {
        return this.scope;
    }

    public CouchbaseLiteException getError() {
        return this.error;
    }

    public EnumSet<DocumentFlag> getFlags() {
        return this.flags;
    }

    public String getID() {
        return this.docId;
    }

    public String getScope() {
        return this.scope;
    }

    public void setError(CouchbaseLiteException couchbaseLiteException) {
        this.error = couchbaseLiteException;
    }

    public String toString() {
        return "ReplicatedDocument{@" + this.docId + ", " + this.error + "}";
    }
}
