package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Collection;

/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractIndex {
    abstract void createIndex(String str, C4Collection c4Collection) throws CouchbaseLiteException, LiteCoreException;

    abstract String getIndexSpec() throws CouchbaseLiteException;

    protected AbstractIndex() {
    }
}
