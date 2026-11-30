package org.antlr.v4.runtime.atn;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public final class WildcardTransition extends Transition {
    @Override // org.antlr.v4.runtime.atn.Transition
    public int getSerializationType() {
        return 9;
    }

    @Override // org.antlr.v4.runtime.atn.Transition
    public boolean matches(int i, int i2, int i3) {
        return i >= i2 && i <= i3;
    }

    public WildcardTransition(ATNState aTNState) {
        super(aTNState);
    }

    public String toString() {
        return ".";
    }
}
