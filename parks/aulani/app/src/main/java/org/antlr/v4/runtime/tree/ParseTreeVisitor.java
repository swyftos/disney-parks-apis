package org.antlr.v4.runtime.tree;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface ParseTreeVisitor<T> {
    T visit(ParseTree parseTree);

    T visitChildren(RuleNode ruleNode);

    T visitErrorNode(ErrorNode errorNode);

    T visitTerminal(TerminalNode terminalNode);
}
