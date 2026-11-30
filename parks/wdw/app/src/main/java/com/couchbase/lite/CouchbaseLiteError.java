package com.couchbase.lite;

/* JADX INFO: loaded from: classes32.dex */
public class CouchbaseLiteError extends IllegalStateException {
    public CouchbaseLiteError(String str) {
        this(str, null);
    }

    public CouchbaseLiteError(String str, Exception exc) {
        super(CouchbaseLiteException.getErrorMessage(str, exc), exc);
    }
}
