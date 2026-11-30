package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class FullTextIndexItem {
    final Expression expression;

    private FullTextIndexItem(Expression expression) {
        this.expression = expression;
    }

    public static FullTextIndexItem property(String str) {
        Preconditions.assertNotNull(str, "property");
        return new FullTextIndexItem(Expression.property(str));
    }
}
