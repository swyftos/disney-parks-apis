package org.antlr.v4.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.antlr.v4.runtime.misc.Interval;
import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.ErrorNodeImpl;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeListener;
import org.antlr.v4.runtime.tree.TerminalNode;
import org.antlr.v4.runtime.tree.TerminalNodeImpl;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class ParserRuleContext extends RuleContext {
    public List<ParseTree> children;
    public RecognitionException exception;
    public Token start;
    public Token stop;

    public void enterRule(ParseTreeListener parseTreeListener) {
    }

    public void exitRule(ParseTreeListener parseTreeListener) {
    }

    public ParserRuleContext() {
    }

    public void copyFrom(ParserRuleContext parserRuleContext) {
        this.parent = parserRuleContext.parent;
        this.invokingState = parserRuleContext.invokingState;
        this.start = parserRuleContext.start;
        this.stop = parserRuleContext.stop;
    }

    public ParserRuleContext(ParserRuleContext parserRuleContext, int i) {
        super(parserRuleContext, i);
    }

    public TerminalNode addChild(TerminalNode terminalNode) {
        if (this.children == null) {
            this.children = new ArrayList();
        }
        this.children.add(terminalNode);
        return terminalNode;
    }

    public RuleContext addChild(RuleContext ruleContext) {
        if (this.children == null) {
            this.children = new ArrayList();
        }
        this.children.add(ruleContext);
        return ruleContext;
    }

    public void removeLastChild() {
        List<ParseTree> list = this.children;
        if (list != null) {
            list.remove(list.size() - 1);
        }
    }

    public TerminalNode addChild(Token token) {
        TerminalNodeImpl terminalNodeImpl = new TerminalNodeImpl(token);
        addChild(terminalNodeImpl);
        terminalNodeImpl.parent = this;
        return terminalNodeImpl;
    }

    public ErrorNode addErrorNode(Token token) {
        ErrorNodeImpl errorNodeImpl = new ErrorNodeImpl(token);
        addChild(errorNodeImpl);
        errorNodeImpl.parent = this;
        return errorNodeImpl;
    }

    @Override // org.antlr.v4.runtime.RuleContext, org.antlr.v4.runtime.tree.Tree
    public ParserRuleContext getParent() {
        return (ParserRuleContext) super.getParent();
    }

    @Override // org.antlr.v4.runtime.RuleContext, org.antlr.v4.runtime.tree.Tree
    public ParseTree getChild(int i) {
        List<ParseTree> list = this.children;
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return this.children.get(i);
    }

    public <T extends ParseTree> T getChild(Class<? extends T> cls, int i) {
        List<ParseTree> list = this.children;
        if (list != null && i >= 0 && i < list.size()) {
            int i2 = -1;
            for (ParseTree parseTree : this.children) {
                if (cls.isInstance(parseTree) && (i2 = i2 + 1) == i) {
                    return cls.cast(parseTree);
                }
            }
        }
        return null;
    }

    public TerminalNode getToken(int i, int i2) {
        List<ParseTree> list = this.children;
        if (list != null && i2 >= 0 && i2 < list.size()) {
            int i3 = -1;
            for (ParseTree parseTree : this.children) {
                if (parseTree instanceof TerminalNode) {
                    TerminalNode terminalNode = (TerminalNode) parseTree;
                    if (terminalNode.getSymbol().getType() == i && (i3 = i3 + 1) == i2) {
                        return terminalNode;
                    }
                }
            }
        }
        return null;
    }

    public List<TerminalNode> getTokens(int i) {
        List<ParseTree> list = this.children;
        if (list == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = null;
        for (ParseTree parseTree : list) {
            if (parseTree instanceof TerminalNode) {
                TerminalNode terminalNode = (TerminalNode) parseTree;
                if (terminalNode.getSymbol().getType() == i) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(terminalNode);
                }
            }
        }
        return arrayList == null ? Collections.emptyList() : arrayList;
    }

    public <T extends ParserRuleContext> T getRuleContext(Class<? extends T> cls, int i) {
        return (T) getChild(cls, i);
    }

    public <T extends ParserRuleContext> List<T> getRuleContexts(Class<? extends T> cls) {
        List<ParseTree> list = this.children;
        if (list == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = null;
        for (ParseTree parseTree : list) {
            if (cls.isInstance(parseTree)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(cls.cast(parseTree));
            }
        }
        return arrayList == null ? Collections.emptyList() : arrayList;
    }

    @Override // org.antlr.v4.runtime.RuleContext, org.antlr.v4.runtime.tree.Tree
    public int getChildCount() {
        List<ParseTree> list = this.children;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // org.antlr.v4.runtime.RuleContext, org.antlr.v4.runtime.tree.SyntaxTree
    public Interval getSourceInterval() {
        Token token = this.start;
        if (token == null || this.stop == null) {
            return Interval.INVALID;
        }
        return Interval.of(token.getTokenIndex(), this.stop.getTokenIndex());
    }

    public Token getStart() {
        return this.start;
    }

    public Token getStop() {
        return this.stop;
    }

    public String toInfoString(Parser parser) {
        List<String> ruleInvocationStack = parser.getRuleInvocationStack(this);
        Collections.reverse(ruleInvocationStack);
        return "ParserRuleContext" + ruleInvocationStack + "{start=" + this.start + ", stop=" + this.stop + '}';
    }
}
