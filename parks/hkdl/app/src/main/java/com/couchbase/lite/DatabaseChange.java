package com.couchbase.lite;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Deprecated
public class DatabaseChange {
    private final Collection collection;
    private final List<String> documentIDs;

    DatabaseChange(Collection collection, List<String> list) {
        this.collection = collection;
        this.documentIDs = Collections.unmodifiableList(list);
    }

    private static Collection getDefaultCollection(Database database) {
        try {
            return database.getDefaultCollection();
        } catch (CouchbaseLiteException e) {
            throw new CouchbaseLiteError("Failed retrieving default collection for database: " + database.getName(), e);
        }
    }

    public Collection getCollection() {
        return this.collection;
    }

    public Database getDatabase() {
        return this.collection.getDatabase();
    }

    public List<String> getDocumentIDs() {
        return this.documentIDs;
    }

    public String toString() {
        return "DatabaseChange{" + getDatabase() + ", " + this.documentIDs + '}';
    }

    @Deprecated
    DatabaseChange(Database database, List<String> list) {
        this(getDefaultCollection(database), list);
    }
}
