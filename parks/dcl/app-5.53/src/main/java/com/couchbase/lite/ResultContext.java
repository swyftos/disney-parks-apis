package com.couchbase.lite;

import com.couchbase.lite.internal.DbContext;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ResultContext extends DbContext {
    private final ResultSet rs;

    public ResultContext(AbstractDatabase abstractDatabase, ResultSet resultSet) {
        super(abstractDatabase);
        this.rs = resultSet;
    }

    @Override // com.couchbase.lite.internal.DbContext, com.couchbase.lite.internal.fleece.MContext
    public AbstractDatabase getDatabase() {
        return (AbstractDatabase) super.getDatabase();
    }

    @Override // com.couchbase.lite.internal.fleece.MContext
    public boolean isClosed() {
        return this.rs.isClosed();
    }

    public ResultSet getResultSet() {
        return this.rs;
    }
}
