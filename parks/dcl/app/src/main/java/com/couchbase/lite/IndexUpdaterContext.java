package com.couchbase.lite;

import com.couchbase.lite.internal.DbContext;

/* JADX INFO: loaded from: classes3.dex */
public class IndexUpdaterContext extends DbContext {
    private final IndexUpdaterImpl updater;

    public IndexUpdaterContext(Database database, IndexUpdaterImpl indexUpdaterImpl) {
        super(database);
        this.updater = indexUpdaterImpl;
    }

    public Object getDbLock() {
        BaseDatabase database = getDatabase();
        if (database == null) {
            throw new CouchbaseLiteError("Database is null");
        }
        return database.getDbLock();
    }

    @Override // com.couchbase.lite.internal.fleece.MContext
    public boolean isClosed() {
        return this.updater.isClosed();
    }
}
