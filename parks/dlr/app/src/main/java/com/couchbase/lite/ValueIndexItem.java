package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ValueIndexItem {
    final Expression viExpression;

    private ValueIndexItem(Expression expression) {
        this.viExpression = expression;
    }

    public static ValueIndexItem expression(Expression expression) {
        Preconditions.assertNotNull(expression, "expression");
        return new ValueIndexItem(expression);
    }

    public static ValueIndexItem property(String str) {
        Preconditions.assertNotNull(str, "property");
        return new ValueIndexItem(Expression.property(str));
    }
}
