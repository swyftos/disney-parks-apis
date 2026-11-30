package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Index;
import com.couchbase.lite.internal.core.C4IndexUpdater;
import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class QueryIndex {
    private final C4Index c4QueryIndex;
    private final Collection collection;
    private final String name;

    QueryIndex(Collection collection, String str, C4Index c4Index) {
        this.collection = collection;
        this.name = str;
        this.c4QueryIndex = c4Index;
    }

    public IndexUpdater beginUpdate(int i) throws CouchbaseLiteException {
        C4IndexUpdater c4IndexUpdaterBeginUpdate;
        Preconditions.assertPositive(i, "limit");
        try {
            synchronized (this.collection.getDbLock()) {
                c4IndexUpdaterBeginUpdate = this.c4QueryIndex.beginUpdate(i);
            }
            if (c4IndexUpdaterBeginUpdate == null) {
                return null;
            }
            return new IndexUpdaterImpl(c4IndexUpdaterBeginUpdate, this.collection.getDatabase());
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e, "Failed starting an index update");
        }
    }

    public Collection getCollection() {
        return this.collection;
    }

    public String getName() {
        return this.name;
    }
}
