package com.couchbase.lite;

/* JADX INFO: loaded from: classes3.dex */
public final class QueryChange {
    private final Throwable error;
    private final Query query;
    private final ResultSet rs;

    QueryChange(Query query, ResultSet resultSet, Throwable th) {
        this.query = query;
        this.rs = resultSet;
        this.error = th;
    }

    public Query getQuery() {
        return this.query;
    }

    public ResultSet getResults() {
        return this.rs;
    }

    public Throwable getError() {
        return this.error;
    }

    public String toString() {
        return "QueryChange{" + this.error + ", " + this.query + ", " + this.rs + "}";
    }
}
