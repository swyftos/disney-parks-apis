package org.antlr.v4.runtime.atn;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public final class StarLoopbackState extends ATNState {
    @Override // org.antlr.v4.runtime.atn.ATNState
    public int getStateType() {
        return 9;
    }

    public final StarLoopEntryState getLoopEntryState() {
        return (StarLoopEntryState) transition(0).target;
    }
}
