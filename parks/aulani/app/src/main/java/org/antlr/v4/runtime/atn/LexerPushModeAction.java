package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.misc.MurmurHash;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public final class LexerPushModeAction implements LexerAction {
    private final int mode;

    @Override // org.antlr.v4.runtime.atn.LexerAction
    public boolean isPositionDependent() {
        return false;
    }

    public LexerPushModeAction(int i) {
        this.mode = i;
    }

    public int getMode() {
        return this.mode;
    }

    @Override // org.antlr.v4.runtime.atn.LexerAction
    public LexerActionType getActionType() {
        return LexerActionType.PUSH_MODE;
    }

    @Override // org.antlr.v4.runtime.atn.LexerAction
    public void execute(Lexer lexer) {
        lexer.pushMode(this.mode);
    }

    public int hashCode() {
        return MurmurHash.finish(MurmurHash.update(MurmurHash.update(MurmurHash.initialize(), getActionType().ordinal()), this.mode), 2);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof LexerPushModeAction) && this.mode == ((LexerPushModeAction) obj).mode;
    }

    public String toString() {
        return String.format("pushMode(%d)", Integer.valueOf(this.mode));
    }
}
