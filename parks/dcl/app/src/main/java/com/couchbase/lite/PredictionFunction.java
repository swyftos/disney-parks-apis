package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import com.inmobile.MMEConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class PredictionFunction extends Expression {
    private final Expression input;
    private final Expression model;

    PredictionFunction(String str, Expression expression) {
        this.model = Expression.string((String) Preconditions.assertNotNull(str, MMEConstants.ML_MODEL));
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
