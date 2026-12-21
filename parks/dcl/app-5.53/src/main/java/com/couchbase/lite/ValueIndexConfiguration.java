package com.couchbase.lite;

import com.couchbase.lite.internal.QueryLanguage;
import com.couchbase.lite.internal.core.C4Collection;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ValueIndexConfiguration extends IndexConfiguration {
    private String where;

    public ValueIndexConfiguration(String... strArr) {
        this((List<String>) Arrays.asList(strArr));
    }

    public ValueIndexConfiguration(List<String> list) {
        super(list);
    }

    public String getWhere() {
        return this.where;
    }

    public ValueIndexConfiguration setWhere(String str) {
        this.where = str;
        return this;
    }

    @Override // com.couchbase.lite.AbstractIndex
    void createIndex(String str, C4Collection c4Collection) throws Exception {
        c4Collection.createValueIndex(str, QueryLanguage.N1QL.getCode(), getIndexSpec(), this.where);
    }
}
