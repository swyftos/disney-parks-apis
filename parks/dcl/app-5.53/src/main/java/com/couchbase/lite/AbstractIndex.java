package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Collection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
abstract class AbstractIndex {
    abstract void createIndex(String str, C4Collection c4Collection) throws CouchbaseLiteException, LiteCoreException;

    abstract String getIndexSpec() throws CouchbaseLiteException;

    protected AbstractIndex() {
    }
}
