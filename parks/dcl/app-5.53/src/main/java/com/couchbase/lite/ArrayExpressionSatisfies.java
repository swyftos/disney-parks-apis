package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ArrayExpressionSatisfies {
    private final Expression inExpression;
    private final ArrayExpression.QuantifiesType type;
    private final VariableExpression variable;

    private static final class QuantifiedExpression extends Expression {
        private final Expression inExpression;
        private final Expression satisfiedExpression;
        private final ArrayExpression.QuantifiesType type;
        private final VariableExpression variable;

        QuantifiedExpression(ArrayExpression.QuantifiesType quantifiesType, VariableExpression variableExpression, Expression expression, Expression expression2) {
            this.type = quantifiesType;
            this.variable = variableExpression;
            this.inExpression = expression;
            this.satisfiedExpression = expression2;
        }

        @Override // com.couchbase.lite.Expression
        Object asJSON() {
            ArrayList arrayList = new ArrayList(4);
            int i = AnonymousClass1.$SwitchMap$com$couchbase$lite$ArrayExpression$QuantifiesType[this.type.ordinal()];
            if (i == 1) {
                arrayList.add("ANY");
            } else if (i == 2) {
                arrayList.add("ANY AND EVERY");
            } else if (i == 3) {
                arrayList.add("EVERY");
            }
            arrayList.add(this.variable.getName());
            arrayList.add(this.inExpression.asJSON());
            arrayList.add(this.satisfiedExpression.asJSON());
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: com.couchbase.lite.ArrayExpressionSatisfies$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$couchbase$lite$ArrayExpression$QuantifiesType;

        static {
            int[] iArr = new int[ArrayExpression.QuantifiesType.values().length];
            $SwitchMap$com$couchbase$lite$ArrayExpression$QuantifiesType = iArr;
            try {
                iArr[ArrayExpression.QuantifiesType.ANY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$couchbase$lite$ArrayExpression$QuantifiesType[ArrayExpression.QuantifiesType.ANY_AND_EVERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$couchbase$lite$ArrayExpression$QuantifiesType[ArrayExpression.QuantifiesType.EVERY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    ArrayExpressionSatisfies(ArrayExpression.QuantifiesType quantifiesType, VariableExpression variableExpression, Expression expression) {
        this.type = quantifiesType;
        this.variable = variableExpression;
        this.inExpression = expression;
    }

    public Expression satisfies(Expression expression) {
        Preconditions.assertNotNull(expression, "expression");
        return new QuantifiedExpression(this.type, this.variable, this.inExpression, expression);
    }
}
