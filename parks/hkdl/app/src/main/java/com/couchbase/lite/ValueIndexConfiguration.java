package com.couchbase.lite;

import com.couchbase.lite.internal.QueryLanguage;
import com.couchbase.lite.internal.core.C4Collection;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ValueIndexConfiguration extends IndexConfiguration {
    private String where;

    public ValueIndexConfiguration(String... strArr) {
        this((List<String>) Arrays.asList(strArr));
    }

    @Override // com.couchbase.lite.AbstractIndex
    void createIndex(String str, C4Collection c4Collection) throws Exception {
        c4Collection.createValueIndex(str, QueryLanguage.N1QL.getCode(), getIndexSpec(), this.where);
    }

    public String getWhere() {
        return this.where;
    }

    public ValueIndexConfiguration setWhere(String str) {
        this.where = str;
        return this;
    }

    public ValueIndexConfiguration(List<String> list) {
        super(list);
    }
}
