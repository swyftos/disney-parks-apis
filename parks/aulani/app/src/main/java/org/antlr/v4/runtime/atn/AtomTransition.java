package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.misc.IntervalSet;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public final class AtomTransition extends Transition {
    public final int label;

    @Override // org.antlr.v4.runtime.atn.Transition
    public int getSerializationType() {
        return 5;
    }

    public AtomTransition(ATNState aTNState, int i) {
        super(aTNState);
        this.label = i;
    }

    @Override // org.antlr.v4.runtime.atn.Transition
    public IntervalSet label() {
        return IntervalSet.of(this.label);
    }

    @Override // org.antlr.v4.runtime.atn.Transition
    public boolean matches(int i, int i2, int i3) {
        return this.label == i;
    }

    public String toString() {
        return String.valueOf(this.label);
    }
}
