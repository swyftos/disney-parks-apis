package com.couchbase.lite;

import com.couchbase.lite.internal.DbContext;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
