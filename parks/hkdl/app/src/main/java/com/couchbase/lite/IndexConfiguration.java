package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import com.couchbase.lite.internal.utils.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class IndexConfiguration extends AbstractIndex {
    private final List<String> expressions;

    IndexConfiguration(String... strArr) {
        this((List<String>) Arrays.asList(strArr));
    }

    public static /* synthetic */ boolean a(String str) {
        return str != null;
    }

    public final List<String> getExpressions() {
        return new ArrayList(this.expressions);
    }

    @Override // com.couchbase.lite.AbstractIndex
    final String getIndexSpec() {
        return StringUtils.join(",", this.expressions);
    }

    IndexConfiguration(List<String> list) {
        List<String> listFilterToList = Fn.filterToList(Preconditions.assertNotEmpty(list, "expressions"), new Fn.NullablePredicate() { // from class: com.couchbase.lite.c1
            @Override // com.couchbase.lite.internal.utils.Fn.NullablePredicate
            public final boolean test(Object obj) {
                return IndexConfiguration.a((String) obj);
            }
        });
        this.expressions = listFilterToList;
        if (list.size() != listFilterToList.size()) {
            throw new IllegalArgumentException("Expressions may not be null");
        }
    }
}
