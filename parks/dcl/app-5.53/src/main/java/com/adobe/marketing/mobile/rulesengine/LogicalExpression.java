package com.adobe.marketing.mobile.rulesengine;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class LogicalExpression implements Evaluable {
    public final List<Evaluable> operands;
    public final String operationName;

    public LogicalExpression(List<Evaluable> list, String str) {
        this.operands = list;
        this.operationName = str;
    }

    @Override // com.adobe.marketing.mobile.rulesengine.Evaluable
    public RulesResult evaluate(Context context) {
        String str = this.operationName;
        if (str == null || str.isEmpty()) {
            return new RulesResult(RulesResult.FailureType.MISSING_OPERATOR, "Null or empty operator for logical expression");
        }
        String str2 = this.operationName;
        str2.getClass();
        if (str2.equals("or")) {
            return performOrOperation(context, this.operands);
        }
        if (str2.equals("and")) {
            return performAndOperation(context, this.operands);
        }
        return new RulesResult(RulesResult.FailureType.MISSING_OPERATOR, String.format("Unknown conjunction operator - %s.", this.operationName));
    }

    private RulesResult performAndOperation(Context context, List<Evaluable> list) {
        for (Evaluable evaluable : list) {
            if (evaluable != null && !evaluable.evaluate(context).isSuccess()) {
                return new RulesResult(RulesResult.FailureType.CONDITION_FAILED, "AND operation returned false.");
            }
        }
        return RulesResult.SUCCESS;
    }

    private RulesResult performOrOperation(Context context, List<Evaluable> list) {
        for (Evaluable evaluable : list) {
            if (evaluable != null && evaluable.evaluate(context).isSuccess()) {
                return RulesResult.SUCCESS;
            }
        }
        return new RulesResult(RulesResult.FailureType.CONDITION_FAILED, "OR operation returned false.");
    }
}
