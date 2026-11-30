package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class ValueIndexItem {
    final Expression viExpression;

    public static ValueIndexItem property(String str) {
        Preconditions.assertNotNull(str, "property");
        return new ValueIndexItem(Expression.property(str));
    }

    public static ValueIndexItem expression(Expression expression) {
        Preconditions.assertNotNull(expression, "expression");
        return new ValueIndexItem(expression);
    }

    private ValueIndexItem(Expression expression) {
        this.viExpression = expression;
    }
}
