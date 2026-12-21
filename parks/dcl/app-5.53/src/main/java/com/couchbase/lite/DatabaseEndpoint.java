package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
