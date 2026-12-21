package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import com.couchbase.lite.internal.utils.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class IndexConfiguration extends AbstractIndex {
    private final List<String> expressions;

    IndexConfiguration(String... strArr) {
        this((List<String>) Arrays.asList(strArr));
    }

    IndexConfiguration(List<String> list) {
        List<String> listFilterToList = Fn.filterToList(Preconditions.assertNotEmpty(list, "expressions"), new Fn.NullablePredicate() { // from class: com.couchbase.lite.IndexConfiguration$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.NullablePredicate
            public final boolean test(Object obj) {
                return IndexConfiguration.$r8$lambda$JbzrKPjgAuGt08OUqgNAdDPlXXw((String) obj);
            }
        });
        this.expressions = listFilterToList;
        if (list.size() != listFilterToList.size()) {
            throw new IllegalArgumentException("Expressions may not be null");
        }
    }

    public static /* synthetic */ boolean $r8$lambda$JbzrKPjgAuGt08OUqgNAdDPlXXw(String str) {
        return str != null;
    }

    public final List<String> getExpressions() {
        return new ArrayList(this.expressions);
    }

    @Override // com.couchbase.lite.AbstractIndex
    final String getIndexSpec() {
        return StringUtils.join(",", this.expressions);
    }
}
