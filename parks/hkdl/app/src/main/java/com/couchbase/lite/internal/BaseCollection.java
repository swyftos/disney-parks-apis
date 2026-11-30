package com.couchbase.lite.internal;

import com.couchbase.lite.Database;
import com.couchbase.lite.Document;
import com.couchbase.lite.internal.fleece.FLDict;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class BaseCollection {
    protected final Database db;

    protected BaseCollection(Database database) {
        this.db = database;
    }

    protected abstract Document createFilterDocument(String str, String str2, FLDict fLDict);
}
