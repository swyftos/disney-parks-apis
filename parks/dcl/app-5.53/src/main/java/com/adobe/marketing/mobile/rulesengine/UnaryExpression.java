package com.adobe.marketing.mobile.rulesengine;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class UnaryExpression<A> implements Evaluable {
    private final Operand<A> lhs;
    private final String operationName;

    public UnaryExpression(Operand<A> operand, String str) {
        this.lhs = operand;
        this.operationName = str;
    }

    @Override // com.adobe.marketing.mobile.rulesengine.Evaluable
    public RulesResult evaluate(Context context) {
        Operand<A> operand = this.lhs;
        A aResolve = operand != null ? operand.resolve(context) : null;
        String str = this.operationName;
        if (str == null || str.isEmpty()) {
            return new RulesResult(RulesResult.FailureType.INVALID_OPERAND, String.format("Evaluating %s %s returned false", aResolve, this.operationName));
        }
        return context.evaluator.evaluate(this.operationName, aResolve);
    }
}
