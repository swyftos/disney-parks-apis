package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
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

    public static As collection(Collection collection) {
        Preconditions.assertNotNull(collection, "collection");
        return new As(collection);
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

    Map<String, Object> asJSON() {
        HashMap map = new HashMap();
        map.put("COLLECTION", this.source.getFullName());
        String str = this.alias;
        if (str != null) {
            map.put("AS", str);
        }
        return map;
    }

    AbstractDatabase getDatabase() {
        return this.source.getDatabase();
    }

    private DataSource(Collection collection) {
        this.source = collection;
    }
}
