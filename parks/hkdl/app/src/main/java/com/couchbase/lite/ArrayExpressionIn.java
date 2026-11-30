package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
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
