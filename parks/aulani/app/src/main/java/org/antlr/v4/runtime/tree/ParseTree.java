package org.antlr.v4.runtime.tree;

import org.antlr.v4.runtime.Parser;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface ParseTree extends SyntaxTree {
    <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor);

    @Override // org.antlr.v4.runtime.tree.Tree
    ParseTree getChild(int i);

    @Override // org.antlr.v4.runtime.tree.Tree
    ParseTree getParent();

    String getText();

    String toStringTree(Parser parser);
}
