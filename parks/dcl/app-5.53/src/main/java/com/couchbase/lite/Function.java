package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class Function extends AbstractFunction {
    public static PredictionFunction prediction(String str, Expression expression) {
        return new PredictionFunction(str, expression);
    }

    public static Expression euclideanDistance(Expression expression, Expression expression2) {
        Preconditions.assertNotNull(expression2, "expression2");
        return new Expression.FunctionExpression("EUCLIDEAN_DISTANCE()", (Expression) Preconditions.assertNotNull(expression, "expression1"), (Expression) Preconditions.assertNotNull(expression2, "expression2"));
    }

    public static Expression squaredEuclideanDistance(Expression expression, Expression expression2) {
        return new Expression.FunctionExpression("EUCLIDEAN_DISTANCE()", (Expression) Preconditions.assertNotNull(expression, "expression1"), (Expression) Preconditions.assertNotNull(expression2, "expression2"), Expression.intValue(2));
    }

    public static Expression cosineDistance(Expression expression, Expression expression2) {
        return new Expression.FunctionExpression("COSINE_DISTANCE()", (Expression) Preconditions.assertNotNull(expression, "expression1"), (Expression) Preconditions.assertNotNull(expression2, "expression2"));
    }
}
