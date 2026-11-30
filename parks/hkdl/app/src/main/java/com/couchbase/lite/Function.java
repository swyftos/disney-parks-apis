package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class Function extends AbstractFunction {
    public static Expression cosineDistance(Expression expression, Expression expression2) {
        return new Expression.FunctionExpression("COSINE_DISTANCE()", (Expression) Preconditions.assertNotNull(expression, "expression1"), (Expression) Preconditions.assertNotNull(expression2, "expression2"));
    }

    public static Expression euclideanDistance(Expression expression, Expression expression2) {
        Preconditions.assertNotNull(expression2, "expression2");
        return new Expression.FunctionExpression("EUCLIDEAN_DISTANCE()", (Expression) Preconditions.assertNotNull(expression, "expression1"), (Expression) Preconditions.assertNotNull(expression2, "expression2"));
    }

    public static PredictionFunction prediction(String str, Expression expression) {
        return new PredictionFunction(str, expression);
    }

    public static Expression squaredEuclideanDistance(Expression expression, Expression expression2) {
        return new Expression.FunctionExpression("EUCLIDEAN_DISTANCE()", (Expression) Preconditions.assertNotNull(expression, "expression1"), (Expression) Preconditions.assertNotNull(expression2, "expression2"), Expression.intValue(2));
    }
}
