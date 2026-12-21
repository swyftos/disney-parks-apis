package com.couchbase.lite;

import com.couchbase.lite.internal.DbContext;
import com.couchbase.lite.internal.core.C4Document;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
class DocContext extends DbContext {
    private final C4Document c4Document;

    DocContext(Database database, C4Document c4Document) {
        super(database);
        this.c4Document = c4Document;
    }

    C4Document getDocument() {
        return this.c4Document;
    }
}
