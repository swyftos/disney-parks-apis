package org.antlr.v4.runtime.atn;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public final class StarLoopEntryState extends DecisionState {
    public StarLoopbackState loopBackState;
    public boolean precedenceRuleDecision;

    @Override // org.antlr.v4.runtime.atn.ATNState
    public int getStateType() {
        return 10;
    }
}
