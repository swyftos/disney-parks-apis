package org.antlr.v4.runtime.atn;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public final class RuleStartState extends ATNState {
    public boolean isPrecedenceRule;
    public RuleStopState stopState;

    @Override // org.antlr.v4.runtime.atn.ATNState
    public int getStateType() {
        return 2;
    }
}
