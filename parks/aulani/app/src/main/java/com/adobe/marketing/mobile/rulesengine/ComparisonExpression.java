package com.adobe.marketing.mobile.rulesengine;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ComparisonExpression<A, B> implements Evaluable {
    private final Operand<A> lhs;
    private final String operationName;
    private final Operand<B> rhs;

    public ComparisonExpression(Operand<A> operand, String str, Operand<B> operand2) {
        this.lhs = operand;
        this.operationName = str;
        this.rhs = operand2;
    }

    @Override // com.adobe.marketing.mobile.rulesengine.Evaluable
    public RulesResult evaluate(Context context) {
        if (this.operationName == null) {
            return new RulesResult(RulesResult.FailureType.MISSING_OPERATOR, "Operator is null, Comparison returned false");
        }
        Operand<A> operand = this.lhs;
        if (operand == null || this.rhs == null) {
            return new RulesResult(RulesResult.FailureType.INVALID_OPERAND, "Operand is null, Comparison returned false.");
        }
        A aResolve = operand.resolve(context);
        B bResolve = this.rhs.resolve(context);
        if (aResolve == null || bResolve == null) {
            return new RulesResult(RulesResult.FailureType.INVALID_OPERAND, String.format("Comparison %s %s %s returned false", aResolve, this.operationName, bResolve));
        }
        return context.evaluator.evaluate(aResolve, this.operationName, bResolve);
    }
}
