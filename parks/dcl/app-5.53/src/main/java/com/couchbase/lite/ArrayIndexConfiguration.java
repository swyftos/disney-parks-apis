package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Collection;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ArrayIndexConfiguration extends IndexConfiguration {
    private final String path;

    private static List<String> aggregateExpressions(String str, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        if (strArr != null) {
            arrayList.addAll(Arrays.asList(strArr));
        }
        return arrayList;
    }

    private static List<String> checkExpressions(List<String> list) {
        String str;
        if (list == null) {
            return Collections.singletonList("");
        }
        if (list.size() == 1 && (str = list.get(0)) != null && str.isEmpty()) {
            throw new IllegalArgumentException("An expression list should not contain a single empty string. Use null to specify no expressions.");
        }
        return list;
    }

    public ArrayIndexConfiguration(String str) {
        this(str, null);
    }

    public ArrayIndexConfiguration(String str, String str2, String... strArr) {
        this(str, aggregateExpressions(str2, strArr));
    }

    public ArrayIndexConfiguration(String str, List<String> list) {
        super(checkExpressions(list));
        this.path = (String) Preconditions.assertNotNull(str, "path");
    }

    public String getPath() {
        return this.path;
    }

    @Override // com.couchbase.lite.AbstractIndex
    void createIndex(String str, C4Collection c4Collection) throws Exception {
        c4Collection.createArrayIndex(str, this.path, getIndexSpec());
    }
}
