package org.antlr.v4.runtime;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Future;
import javax.print.PrintException;
import javax.swing.JDialog;
import org.antlr.v4.runtime.misc.Interval;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;
import org.antlr.v4.runtime.tree.RuleNode;
import org.antlr.v4.runtime.tree.Trees;
import org.antlr.v4.runtime.tree.gui.TreeViewer;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class RuleContext implements RuleNode {
    public static final ParserRuleContext EMPTY = new ParserRuleContext();
    public int invokingState;
    public RuleContext parent;

    @Override // org.antlr.v4.runtime.tree.Tree
    public ParseTree getChild(int i) {
        return null;
    }

    @Override // org.antlr.v4.runtime.tree.Tree
    public int getChildCount() {
        return 0;
    }

    @Override // org.antlr.v4.runtime.tree.Tree
    public RuleContext getPayload() {
        return this;
    }

    @Override // org.antlr.v4.runtime.tree.RuleNode
    public RuleContext getRuleContext() {
        return this;
    }

    public int getRuleIndex() {
        return -1;
    }

    public RuleContext() {
        this.invokingState = -1;
    }

    public RuleContext(RuleContext ruleContext, int i) {
        this.parent = ruleContext;
        this.invokingState = i;
    }

    public int depth() {
        int i = 0;
        while (this != null) {
            this = this.parent;
            i++;
        }
        return i;
    }

    public boolean isEmpty() {
        return this.invokingState == -1;
    }

    @Override // org.antlr.v4.runtime.tree.SyntaxTree
    public Interval getSourceInterval() {
        return Interval.INVALID;
    }

    @Override // org.antlr.v4.runtime.tree.Tree
    public RuleContext getParent() {
        return this.parent;
    }

    @Override // org.antlr.v4.runtime.tree.ParseTree
    public String getText() {
        if (getChildCount() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < getChildCount(); i++) {
            sb.append(getChild(i).getText());
        }
        return sb.toString();
    }

    @Override // org.antlr.v4.runtime.tree.ParseTree
    public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
        return parseTreeVisitor.visitChildren(this);
    }

    public Future<JDialog> inspect(Parser parser) {
        return inspect(parser != null ? Arrays.asList(parser.getRuleNames()) : null);
    }

    public Future<JDialog> inspect(List<String> list) {
        return new TreeViewer(list, this).open();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.print.PrintException */
    public void save(Parser parser, String str) throws IOException, PrintException {
        save(parser != null ? Arrays.asList(parser.getRuleNames()) : null, str);
    }

    public void save(Parser parser, String str, String str2, int i) throws IOException {
        save(parser != null ? Arrays.asList(parser.getRuleNames()) : null, str, str2, i);
    }

    public void save(List<String> list, String str) throws IOException, PrintException {
        Trees.writePS(this, list, str);
    }

    public void save(List<String> list, String str, String str2, int i) throws IOException {
        Trees.writePS(this, list, str, str2, i);
    }

    @Override // org.antlr.v4.runtime.tree.ParseTree
    public String toStringTree(Parser parser) {
        return Trees.toStringTree(this, parser);
    }

    public String toStringTree(List<String> list) {
        return Trees.toStringTree(this, list);
    }

    @Override // org.antlr.v4.runtime.tree.Tree
    public String toStringTree() {
        return toStringTree((List<String>) null);
    }

    public String toString() {
        return toString((List<String>) null, (RuleContext) null);
    }

    public final String toString(Recognizer<?, ?> recognizer) {
        return toString(recognizer, ParserRuleContext.EMPTY);
    }

    public final String toString(List<String> list) {
        return toString(list, (RuleContext) null);
    }

    public String toString(Recognizer<?, ?> recognizer, RuleContext ruleContext) {
        String[] ruleNames = recognizer != null ? recognizer.getRuleNames() : null;
        return toString(ruleNames != null ? Arrays.asList(ruleNames) : null, ruleContext);
    }

    public String toString(List<String> list, RuleContext ruleContext) {
        StringBuilder sb = new StringBuilder("[");
        while (this != null && this != ruleContext) {
            if (list == null) {
                if (!this.isEmpty()) {
                    sb.append(this.invokingState);
                }
            } else {
                int ruleIndex = this.getRuleIndex();
                sb.append((ruleIndex < 0 || ruleIndex >= list.size()) ? Integer.toString(ruleIndex) : list.get(ruleIndex));
            }
            RuleContext ruleContext2 = this.parent;
            if (ruleContext2 != null && (list != null || !ruleContext2.isEmpty())) {
                sb.append(StringUtils.SPACE);
            }
            this = this.parent;
        }
        sb.append("]");
        return sb.toString();
    }
}
