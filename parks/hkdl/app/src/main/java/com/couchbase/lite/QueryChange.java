package com.couchbase.lite;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class QueryChange {
    private final Throwable error;
    private final Query query;
    private final ResultSet rs;

    QueryChange(Query query, ResultSet resultSet, Throwable th) {
        this.query = query;
        this.rs = resultSet;
        this.error = th;
    }

    public Throwable getError() {
        return this.error;
    }

    public Query getQuery() {
        return this.query;
    }

    public ResultSet getResults() {
        return this.rs;
    }

    public String toString() {
        return "QueryChange{" + this.error + ", " + this.query + ", " + this.rs + "}";
    }
}
