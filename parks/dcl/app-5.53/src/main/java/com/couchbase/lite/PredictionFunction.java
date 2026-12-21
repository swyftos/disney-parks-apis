package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class PredictionFunction extends Expression {
    private final Expression input;
    private final Expression model;

    PredictionFunction(String str, Expression expression) {
        this.model = Expression.string((String) Preconditions.assertNotNull(str, "model"));
        this.input = (Expression) Preconditions.assertNotNull(expression, "input");
    }

    public Expression propertyPath(String str) {
        return getPredictionFunction(this.model, this.input, Expression.string("." + ((String) Preconditions.assertNotNull(str, "path"))));
    }

    @Override // com.couchbase.lite.Expression
    Object asJSON() {
        return getPredictionFunction(this.model, this.input).asJSON();
    }

    private Expression.FunctionExpression getPredictionFunction(Expression... expressionArr) {
        return new Expression.FunctionExpression("PREDICTION()", expressionArr);
    }
}
