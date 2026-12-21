package com.couchbase.lite;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
