package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4QueryEnumerator;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ResultSet implements Iterable<Result>, AutoCloseable {
    private static final LogDomain DOMAIN = LogDomain.QUERY;
    private C4QueryEnumerator c4enum;
    private final Map<String, Integer> columnNames;
    private final ResultContext context;
    private boolean isAllEnumerated;
    private final Object lock = new Object();
    private final AbstractQuery query;

    ResultSet(AbstractQuery abstractQuery, C4QueryEnumerator c4QueryEnumerator, Map<String, Integer> map) {
        this.query = (AbstractQuery) Preconditions.assertNotNull(abstractQuery, "query");
        this.columnNames = (Map) Preconditions.assertNotNull(map, "columns");
        this.context = new ResultContext(abstractQuery.getDatabase(), this);
        this.c4enum = c4QueryEnumerator;
    }

    public Result next() {
        synchronized (this.lock) {
            C4QueryEnumerator c4QueryEnumerator = this.c4enum;
            if (c4QueryEnumerator == null || this.isAllEnumerated) {
                return null;
            }
            try {
                if (!c4QueryEnumerator.next()) {
                    this.isAllEnumerated = true;
                    return null;
                }
                return new Result(this.context, this.c4enum);
            } catch (LiteCoreException e) {
                com.couchbase.lite.internal.logging.Log.i(DOMAIN, "Error enumerating query", e);
                return null;
            }
        }
    }

    public List<Result> allResults() {
        ArrayList arrayList = new ArrayList();
        while (true) {
            Result next = next();
            if (next == null) {
                return arrayList;
            }
            arrayList.add(next);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<Result> iterator() {
        return allResults().iterator();
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        C4QueryEnumerator c4QueryEnumerator;
        synchronized (this.lock) {
            c4QueryEnumerator = this.c4enum;
            this.c4enum = null;
        }
        if (c4QueryEnumerator == null) {
            return;
        }
        AbstractDatabase database = this.context.getDatabase();
        if (database == null) {
            throw new CouchbaseLiteError("Could not obtain db lock");
        }
        synchronized (database.getDbLock()) {
            c4QueryEnumerator.close();
        }
    }

    protected void finalize() throws Throwable {
        try {
            C4QueryEnumerator c4QueryEnumerator = this.c4enum;
            if (c4QueryEnumerator != null) {
                c4QueryEnumerator.close();
            }
        } finally {
            super.finalize();
        }
    }

    AbstractQuery getQuery() {
        return this.query;
    }

    int getColumnCount() {
        return this.columnNames.size();
    }

    List<String> getColumnNames() {
        return new ArrayList(this.columnNames.keySet());
    }

    int getColumnIndex(String str) {
        Integer num = this.columnNames.get(str);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    boolean isClosed() {
        boolean z;
        synchronized (this.lock) {
            z = this.c4enum == null;
        }
        return z;
    }
}
