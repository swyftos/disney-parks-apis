package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ArrayExpressionIn {
    private final ArrayExpression.QuantifiesType type;
    private final VariableExpression variable;

    ArrayExpressionIn(ArrayExpression.QuantifiesType quantifiesType, VariableExpression variableExpression) {
        this.type = quantifiesType;
        this.variable = variableExpression;
    }

    public ArrayExpressionSatisfies in(Expression expression) {
        Preconditions.assertNotNull(expression, "expression");
        return new ArrayExpressionSatisfies(this.type, this.variable, expression);
    }
}
