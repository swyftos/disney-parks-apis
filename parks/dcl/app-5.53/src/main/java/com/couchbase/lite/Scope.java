package com.couchbase.lite;

import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Scope {
    public static final String DEFAULT_NAME = "_default";
    private final Database db;
    private final String name;

    Scope(Database database) {
        this("_default", database);
    }

    Scope(String str, Database database) {
        this.name = str;
        this.db = database;
    }

    public String getName() {
        return this.name;
    }

    public Set<Collection> getCollections() throws CouchbaseLiteException {
        return this.db.getCollections(this.name);
    }

    public Collection getCollection(String str) throws CouchbaseLiteException {
        return this.db.getCollection(str, this.name);
    }

    public Database getDatabase() {
        return this.db;
    }

    public String toString() {
        return this.db.getName() + "." + this.name;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        Scope scope = (Scope) obj;
        return this.db == scope.db && this.name.equals(scope.name);
    }

    public int hashCode() {
        return Objects.hash(this.name, this.db);
    }
}
