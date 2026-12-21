package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DataSource {
    protected String alias;
    private final Collection source;

    public static class As extends DataSource {
        As(Collection collection) {
            super(collection);
        }

        public DataSource as(String str) {
            Preconditions.assertNotNull(str, "alias");
            this.alias = str;
            return this;
        }
    }

    @SuppressFBWarnings({"NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE"})
    @Deprecated
    public static As database(Database database) {
        Preconditions.assertNotNull(database, "database");
        try {
            As as = new As(database.getDefaultCollection());
            as.as(database.getName());
            return as;
        } catch (CouchbaseLiteException e) {
            throw new IllegalArgumentException("Database not open", e);
        }
    }

    public static As collection(Collection collection) {
        Preconditions.assertNotNull(collection, "collection");
        return new As(collection);
    }

    private DataSource(Collection collection) {
        this.source = collection;
    }

    AbstractDatabase getDatabase() {
        return this.source.getDatabase();
    }

    Map<String, Object> asJSON() {
        HashMap map = new HashMap();
        map.put("COLLECTION", this.source.getFullName());
        String str = this.alias;
        if (str != null) {
            map.put("AS", str);
        }
        return map;
    }
}
