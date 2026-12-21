package com.couchbase.lite.internal;

import com.couchbase.lite.BaseDatabase;
import com.couchbase.lite.internal.fleece.MContext;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DbContext extends MContext {
    private final BaseDatabase db;

    public DbContext(BaseDatabase baseDatabase) {
        this.db = baseDatabase;
    }

    @Override // com.couchbase.lite.internal.fleece.MContext
    public BaseDatabase getDatabase() {
        return this.db;
    }
}
