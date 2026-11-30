package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Collection;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ArrayIndexConfiguration extends IndexConfiguration {
    private final String path;

    public ArrayIndexConfiguration(String str) {
        this(str, null);
    }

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
            return Collections.singletonList(C4Constants.LogDomain.DEFAULT);
        }
        if (list.size() == 1 && (str = list.get(0)) != null && str.isEmpty()) {
            throw new IllegalArgumentException("An expression list should not contain a single empty string. Use null to specify no expressions.");
        }
        return list;
    }

    @Override // com.couchbase.lite.AbstractIndex
    void createIndex(String str, C4Collection c4Collection) throws Exception {
        c4Collection.createArrayIndex(str, this.path, getIndexSpec());
    }

    public String getPath() {
        return this.path;
    }

    public ArrayIndexConfiguration(String str, String str2, String... strArr) {
        this(str, aggregateExpressions(str2, strArr));
    }

    public ArrayIndexConfiguration(String str, List<String> list) {
        super(checkExpressions(list));
        this.path = (String) Preconditions.assertNotNull(str, "path");
    }
}
