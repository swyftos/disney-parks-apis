package org.antlr.v4.runtime.tree;

import org.antlr.v4.runtime.Parser;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.misc.Interval;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class TerminalNodeImpl implements TerminalNode {
    public ParseTree parent;
    public Token symbol;

    @Override // org.antlr.v4.runtime.tree.Tree
    public ParseTree getChild(int i) {
        return null;
    }

    @Override // org.antlr.v4.runtime.tree.Tree
    public int getChildCount() {
        return 0;
    }

    public TerminalNodeImpl(Token token) {
        this.symbol = token;
    }

    @Override // org.antlr.v4.runtime.tree.TerminalNode
    public Token getSymbol() {
        return this.symbol;
    }

    @Override // org.antlr.v4.runtime.tree.Tree
    public ParseTree getParent() {
        return this.parent;
    }

    @Override // org.antlr.v4.runtime.tree.Tree
    public Token getPayload() {
        return this.symbol;
    }

    @Override // org.antlr.v4.runtime.tree.SyntaxTree
    public Interval getSourceInterval() {
        Token token = this.symbol;
        if (token == null) {
            return Interval.INVALID;
        }
        int tokenIndex = token.getTokenIndex();
        return new Interval(tokenIndex, tokenIndex);
    }

    @Override // org.antlr.v4.runtime.tree.ParseTree
    public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
        return parseTreeVisitor.visitTerminal(this);
    }

    @Override // org.antlr.v4.runtime.tree.ParseTree
    public String getText() {
        return this.symbol.getText();
    }

    @Override // org.antlr.v4.runtime.tree.ParseTree
    public String toStringTree(Parser parser) {
        return toString();
    }

    public String toString() {
        return this.symbol.getType() == -1 ? "<EOF>" : this.symbol.getText();
    }

    @Override // org.antlr.v4.runtime.tree.Tree
    public String toStringTree() {
        return toString();
    }
}
