package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.Lexer;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface LexerAction {
    void execute(Lexer lexer);

    LexerActionType getActionType();

    boolean isPositionDependent();
}
