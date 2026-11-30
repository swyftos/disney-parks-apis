package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DatabaseEndpoint implements Endpoint {
    private final Database database;

    public DatabaseEndpoint(Database database) {
        this.database = (Database) Preconditions.assertNotNull(database, "database");
    }

    public Database getDatabase() {
        return this.database;
    }

    public String toString() {
        return "DatabaseEndpoint{database=" + this.database + '}';
    }
}
