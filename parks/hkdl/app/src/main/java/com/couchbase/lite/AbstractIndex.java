package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Collection;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
abstract class AbstractIndex {
    protected AbstractIndex() {
    }

    abstract void createIndex(String str, C4Collection c4Collection) throws CouchbaseLiteException, LiteCoreException;

    abstract String getIndexSpec() throws CouchbaseLiteException;
}
