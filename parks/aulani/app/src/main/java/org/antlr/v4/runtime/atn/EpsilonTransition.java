package org.antlr.v4.runtime.atn;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public final class EpsilonTransition extends Transition {
    @Override // org.antlr.v4.runtime.atn.Transition
    public int getSerializationType() {
        return 1;
    }

    @Override // org.antlr.v4.runtime.atn.Transition
    public boolean isEpsilon() {
        return true;
    }

    @Override // org.antlr.v4.runtime.atn.Transition
    public boolean matches(int i, int i2, int i3) {
        return false;
    }

    public EpsilonTransition(ATNState aTNState) {
        super(aTNState);
    }

    public String toString() {
        return "epsilon";
    }
}
