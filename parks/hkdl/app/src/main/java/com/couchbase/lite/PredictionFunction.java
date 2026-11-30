package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class PredictionFunction extends Expression {
    private final Expression input;
    private final Expression model;

    PredictionFunction(String str, Expression expression) {
        this.model = Expression.string((String) Preconditions.assertNotNull(str, "model"));
        this.input = (Expression) Preconditions.assertNotNull(expression, "input");
    }

    private Expression.FunctionExpression getPredictionFunction(Expression... expressionArr) {
        return new Expression.FunctionExpression("PREDICTION()", expressionArr);
    }

    @Override // com.couchbase.lite.Expression
    Object asJSON() {
        return getPredictionFunction(this.model, this.input).asJSON();
    }

    public Expression propertyPath(String str) {
        return getPredictionFunction(this.model, this.input, Expression.string("." + ((String) Preconditions.assertNotNull(str, "path"))));
    }
}
