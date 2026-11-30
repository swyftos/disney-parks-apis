package org.antlr.v4.runtime.atn;

import org.apache.tika.metadata.TikaCoreProperties;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public final class ActionTransition extends Transition {
    public final int actionIndex;
    public final boolean isCtxDependent;
    public final int ruleIndex;

    @Override // org.antlr.v4.runtime.atn.Transition
    public int getSerializationType() {
        return 6;
    }

    @Override // org.antlr.v4.runtime.atn.Transition
    public boolean isEpsilon() {
        return true;
    }

    @Override // org.antlr.v4.runtime.atn.Transition
    public boolean matches(int i, int i2, int i3) {
        return false;
    }

    public ActionTransition(ATNState aTNState, int i) {
        this(aTNState, i, -1, false);
    }

    public ActionTransition(ATNState aTNState, int i, int i2, boolean z) {
        super(aTNState);
        this.ruleIndex = i;
        this.actionIndex = i2;
        this.isCtxDependent = z;
    }

    public String toString() {
        return "action_" + this.ruleIndex + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + this.actionIndex;
    }
}
