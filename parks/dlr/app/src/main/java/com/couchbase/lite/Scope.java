package com.couchbase.lite;

import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class Scope {
    public static final String DEFAULT_NAME = "_default";
    private final Database db;
    private final String name;

    Scope(Database database) {
        this("_default", database);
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

    public Collection getCollection(String str) throws CouchbaseLiteException {
        return this.db.getCollection(str, this.name);
    }

    public Set<Collection> getCollections() throws CouchbaseLiteException {
        return this.db.getCollections(this.name);
    }

    public Database getDatabase() {
        return this.db;
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return Objects.hash(this.name, this.db);
    }

    public String toString() {
        return this.db.getName() + APCommerceConstants.POINT + this.name;
    }

    Scope(String str, Database database) {
        this.name = str;
        this.db = database;
    }
}
