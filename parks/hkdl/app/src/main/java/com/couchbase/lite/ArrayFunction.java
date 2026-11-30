package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ArrayFunction {
    private ArrayFunction() {
    }

    public static Expression contains(Expression expression, Expression expression2) {
        return new Expression.FunctionExpression("ARRAY_CONTAINS()", (Expression) Preconditions.assertNotNull(expression, "expression"), (Expression) Preconditions.assertNotNull(expression2, "value"));
    }

    public static Expression length(Expression expression) {
        return new Expression.FunctionExpression("ARRAY_LENGTH()", (Expression) Preconditions.assertNotNull(expression, "expression"));
    }
}
