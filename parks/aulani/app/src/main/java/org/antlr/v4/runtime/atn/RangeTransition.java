package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.misc.IntervalSet;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public final class RangeTransition extends Transition {
    public final int from;
    public final int to;

    @Override // org.antlr.v4.runtime.atn.Transition
    public int getSerializationType() {
        return 2;
    }

    public RangeTransition(ATNState aTNState, int i, int i2) {
        super(aTNState);
        this.from = i;
        this.to = i2;
    }

    @Override // org.antlr.v4.runtime.atn.Transition
    public IntervalSet label() {
        return IntervalSet.of(this.from, this.to);
    }

    @Override // org.antlr.v4.runtime.atn.Transition
    public boolean matches(int i, int i2, int i3) {
        return i >= this.from && i <= this.to;
    }

    public String toString() {
        return "'" + ((char) this.from) + "'..'" + ((char) this.to) + "'";
    }
}
