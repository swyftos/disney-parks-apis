package org.antlr.v4.runtime.tree;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.antlr.v4.runtime.Parser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.misc.Utils;
import org.antlr.v4.runtime.tree.gui.TreePostScriptGenerator;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class Trees {
    public static String getPS(Tree tree, List<String> list, String str, int i) {
        return new TreePostScriptGenerator(list, tree, str, i).getPS();
    }

    public static String getPS(Tree tree, List<String> list) {
        return getPS(tree, list, "Helvetica", 11);
    }

    public static void writePS(Tree tree, List<String> list, String str, String str2, int i) throws IOException {
        String ps = getPS(tree, list, str2, i);
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(str));
        try {
            bufferedWriter.write(ps);
        } finally {
            bufferedWriter.close();
        }
    }

    public static void writePS(Tree tree, List<String> list, String str) throws IOException {
        writePS(tree, list, str, "Helvetica", 11);
    }

    public static String toStringTree(Tree tree) {
        return toStringTree(tree, (List<String>) null);
    }

    public static String toStringTree(Tree tree, Parser parser) {
        String[] ruleNames = parser != null ? parser.getRuleNames() : null;
        return toStringTree(tree, (List<String>) (ruleNames != null ? Arrays.asList(ruleNames) : null));
    }

    public static String toStringTree(Tree tree, List<String> list) {
        String strEscapeWhitespace = Utils.escapeWhitespace(getNodeText(tree, list), false);
        if (tree.getChildCount() == 0) {
            return strEscapeWhitespace;
        }
        StringBuilder sb = new StringBuilder("(");
        sb.append(Utils.escapeWhitespace(getNodeText(tree, list), false));
        sb.append(' ');
        for (int i = 0; i < tree.getChildCount(); i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(toStringTree(tree.getChild(i), list));
        }
        sb.append(")");
        return sb.toString();
    }

    public static String getNodeText(Tree tree, Parser parser) {
        String[] ruleNames = parser != null ? parser.getRuleNames() : null;
        return getNodeText(tree, (List<String>) (ruleNames != null ? Arrays.asList(ruleNames) : null));
    }

    public static String getNodeText(Tree tree, List<String> list) {
        Token symbol;
        if (list != null) {
            if (tree instanceof RuleNode) {
                return list.get(((RuleNode) tree).getRuleContext().getRuleIndex());
            }
            if (tree instanceof ErrorNode) {
                return tree.toString();
            }
            if ((tree instanceof TerminalNode) && (symbol = ((TerminalNode) tree).getSymbol()) != null) {
                return symbol.getText();
            }
        }
        Object payload = tree.getPayload();
        if (payload instanceof Token) {
            return ((Token) payload).getText();
        }
        return tree.getPayload().toString();
    }

    public static List<Tree> getChildren(Tree tree) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < tree.getChildCount(); i++) {
            arrayList.add(tree.getChild(i));
        }
        return arrayList;
    }

    public static List<? extends Tree> getAncestors(Tree tree) {
        if (tree.getParent() == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Tree parent = tree.getParent(); parent != null; parent = parent.getParent()) {
            arrayList.add(0, parent);
        }
        return arrayList;
    }

    public static Collection<ParseTree> findAllTokenNodes(ParseTree parseTree, int i) {
        return findAllNodes(parseTree, i, true);
    }

    public static Collection<ParseTree> findAllRuleNodes(ParseTree parseTree, int i) {
        return findAllNodes(parseTree, i, false);
    }

    public static List<ParseTree> findAllNodes(ParseTree parseTree, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        _findAllNodes(parseTree, i, z, arrayList);
        return arrayList;
    }

    public static void _findAllNodes(ParseTree parseTree, int i, boolean z, List<? super ParseTree> list) {
        if (z && (parseTree instanceof TerminalNode)) {
            if (((TerminalNode) parseTree).getSymbol().getType() == i) {
                list.add(parseTree);
            }
        } else if (!z && (parseTree instanceof ParserRuleContext) && ((ParserRuleContext) parseTree).getRuleIndex() == i) {
            list.add(parseTree);
        }
        for (int i2 = 0; i2 < parseTree.getChildCount(); i2++) {
            _findAllNodes(parseTree.getChild(i2), i, z, list);
        }
    }

    public static List<ParseTree> descendants(ParseTree parseTree) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(parseTree);
        int childCount = parseTree.getChildCount();
        for (int i = 0; i < childCount; i++) {
            arrayList.addAll(descendants(parseTree.getChild(i)));
        }
        return arrayList;
    }

    private Trees() {
    }
}
