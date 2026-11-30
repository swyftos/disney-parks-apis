package com.couchbase.lite;

import com.couchbase.lite.internal.QueryLanguage;
import com.couchbase.lite.internal.core.C4Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ValueIndex extends Index {
    private final List<ValueIndexItem> indexItems;

    ValueIndex(ValueIndexItem... valueIndexItemArr) {
        this.indexItems = Arrays.asList(valueIndexItemArr);
    }

    @Override // com.couchbase.lite.AbstractIndex
    void createIndex(String str, C4Collection c4Collection) throws Exception {
        c4Collection.createValueIndex(str, QueryLanguage.JSON.getCode(), getIndexSpec(), null);
    }

    @Override // com.couchbase.lite.Index
    List<Object> getJson() {
        ArrayList arrayList = new ArrayList();
        Iterator<ValueIndexItem> it = this.indexItems.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().viExpression.asJSON());
        }
        return arrayList;
    }
}
