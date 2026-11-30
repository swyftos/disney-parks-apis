package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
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
        return getPredictionFunction(this.model, this.input, Expression.string(APCommerceConstants.POINT + ((String) Preconditions.assertNotNull(str, "path"))));
    }
}
