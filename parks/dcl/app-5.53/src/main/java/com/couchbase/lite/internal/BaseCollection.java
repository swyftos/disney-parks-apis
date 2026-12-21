package com.couchbase.lite.internal;

import com.couchbase.lite.Database;
import com.couchbase.lite.Document;
import com.couchbase.lite.internal.fleece.FLDict;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class BaseCollection {
    protected final Database db;

    protected abstract Document createFilterDocument(String str, String str2, FLDict fLDict);

    protected BaseCollection(Database database) {
        this.db = database;
    }
}
