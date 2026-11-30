package com.couchbase.lite;

import com.couchbase.lite.internal.DbContext;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class ResultContext extends DbContext {
    private final ResultSet rs;

    public ResultContext(AbstractDatabase abstractDatabase, ResultSet resultSet) {
        super(abstractDatabase);
        this.rs = resultSet;
    }

    public ResultSet getResultSet() {
        return this.rs;
    }

    @Override // com.couchbase.lite.internal.fleece.MContext
    public boolean isClosed() {
        return this.rs.isClosed();
    }

    @Override // com.couchbase.lite.internal.DbContext, com.couchbase.lite.internal.fleece.MContext
    public AbstractDatabase getDatabase() {
        return (AbstractDatabase) super.getDatabase();
    }
}
