package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
