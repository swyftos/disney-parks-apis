package org.antlr.v4.runtime;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class InterpreterRuleContext extends ParserRuleContext {
    private final int ruleIndex;

    public InterpreterRuleContext(ParserRuleContext parserRuleContext, int i, int i2) {
        super(parserRuleContext, i);
        this.ruleIndex = i2;
    }

    @Override // org.antlr.v4.runtime.RuleContext
    public int getRuleIndex() {
        return this.ruleIndex;
    }
}
