package org.antlr.v4.runtime.tree;

import org.antlr.v4.runtime.Token;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class ErrorNodeImpl extends TerminalNodeImpl implements ErrorNode {
    public ErrorNodeImpl(Token token) {
        super(token);
    }

    @Override // org.antlr.v4.runtime.tree.TerminalNodeImpl, org.antlr.v4.runtime.tree.ParseTree
    public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
        return parseTreeVisitor.visitErrorNode(this);
    }
}
