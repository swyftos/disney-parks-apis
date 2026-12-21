package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Query;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.Preconditions;
import com.couchbase.lite.internal.utils.StringUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
final class N1qlQuery extends AbstractQuery {
    private final AbstractDatabase db;
    private final String n1ql;

    N1qlQuery(AbstractDatabase abstractDatabase, String str) {
        this.n1ql = (String) Preconditions.assertNotNull(str, "query");
        this.db = (AbstractDatabase) Preconditions.assertNotNull(abstractDatabase, "database");
    }

    public String toString() {
        return "N1qlQuery{" + ClassUtils.objId(this) + ", n1ql=" + this.n1ql + "}";
    }

    @Override // com.couchbase.lite.AbstractQuery
    protected AbstractDatabase getDatabase() {
        return this.db;
    }

    @Override // com.couchbase.lite.AbstractQuery
    protected C4Query prepQueryLocked(AbstractDatabase abstractDatabase) throws CouchbaseLiteException {
        com.couchbase.lite.internal.logging.Log.d(AbstractQuery.DOMAIN, "N1QL query: %s", this.n1ql);
        if (StringUtils.isEmpty(this.n1ql)) {
            throw new CouchbaseLiteException("Query is null or empty.");
        }
        try {
            return abstractDatabase.createN1qlQuery(this.n1ql);
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }
}
