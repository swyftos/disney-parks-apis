package com.couchbase.lite;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Deprecated
public class DatabaseChange {
    private final Collection collection;
    private final List<String> documentIDs;

    private static Collection getDefaultCollection(Database database) {
        try {
            return database.getDefaultCollection();
        } catch (CouchbaseLiteException e) {
            throw new CouchbaseLiteError("Failed retrieving default collection for database: " + database.getName(), e);
        }
    }

    DatabaseChange(Collection collection, List<String> list) {
        this.collection = collection;
        this.documentIDs = Collections.unmodifiableList(list);
    }

    @Deprecated
    DatabaseChange(Database database, List<String> list) {
        this(getDefaultCollection(database), list);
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
}
