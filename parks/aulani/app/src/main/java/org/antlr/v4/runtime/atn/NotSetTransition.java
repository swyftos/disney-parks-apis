package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.misc.IntervalSet;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public final class NotSetTransition extends SetTransition {
    @Override // org.antlr.v4.runtime.atn.SetTransition, org.antlr.v4.runtime.atn.Transition
    public int getSerializationType() {
        return 8;
    }

    public NotSetTransition(ATNState aTNState, IntervalSet intervalSet) {
        super(aTNState, intervalSet);
    }

    @Override // org.antlr.v4.runtime.atn.SetTransition, org.antlr.v4.runtime.atn.Transition
    public boolean matches(int i, int i2, int i3) {
        return i >= i2 && i <= i3 && !super.matches(i, i2, i3);
    }

    @Override // org.antlr.v4.runtime.atn.SetTransition
    public String toString() {
        return "~" + super.toString();
    }
}
