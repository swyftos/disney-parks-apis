package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ArrayExpression {

    enum QuantifiesType {
        ANY,
        ANY_AND_EVERY,
        EVERY
    }

    public static ArrayExpressionIn any(VariableExpression variableExpression) {
        Preconditions.assertNotNull(variableExpression, "variable");
        return new ArrayExpressionIn(QuantifiesType.ANY, variableExpression);
    }

    public static ArrayExpressionIn every(VariableExpression variableExpression) {
        Preconditions.assertNotNull(variableExpression, "variable");
        return new ArrayExpressionIn(QuantifiesType.EVERY, variableExpression);
    }

    public static ArrayExpressionIn anyAndEvery(VariableExpression variableExpression) {
        Preconditions.assertNotNull(variableExpression, "variable");
        return new ArrayExpressionIn(QuantifiesType.ANY_AND_EVERY, variableExpression);
    }

    public static VariableExpression variable(String str) {
        Preconditions.assertNotNull(str, "name");
        return new VariableExpression(str);
    }

    private ArrayExpression() {
    }
}
