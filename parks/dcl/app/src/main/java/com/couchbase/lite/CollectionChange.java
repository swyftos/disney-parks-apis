package com.couchbase.lite;

import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes3.dex */
public final class CollectionChange extends DatabaseChange {
    CollectionChange(Collection collection, List<String> list) {
        super(collection, list);
    }

    @Override // com.couchbase.lite.DatabaseChange
    public String toString() {
        return "CollectionChange{" + getCollection() + ": " + getDocumentIDs() + AbstractJsonLexerKt.END_OBJ;
    }
}
