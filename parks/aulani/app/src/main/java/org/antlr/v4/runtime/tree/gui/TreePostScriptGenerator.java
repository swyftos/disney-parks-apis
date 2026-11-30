package org.antlr.v4.runtime.tree.gui;

import java.awt.Dimension;
import java.awt.geom.Rectangle2D;
import java.util.Iterator;
import java.util.List;
import org.abego.treelayout.Configuration;
import org.abego.treelayout.NodeExtentProvider;
import org.abego.treelayout.TreeForTreeLayout;
import org.abego.treelayout.TreeLayout;
import org.abego.treelayout.util.DefaultConfiguration;
import org.antlr.v4.runtime.misc.Utils;
import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.Tree;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class TreePostScriptGenerator {
    protected PostScriptDocument doc;
    protected double gapBetweenLevels;
    protected double gapBetweenNodes;
    protected int nodeHeightPaddingAbove;
    protected int nodeHeightPaddingBelow;
    protected int nodeWidthPadding;
    protected Tree root;
    protected TreeLayout<Tree> treeLayout;
    protected TreeTextProvider treeTextProvider;

    public class VariableExtentProvide implements NodeExtentProvider<Tree> {
        public VariableExtentProvide() {
        }

        public double getWidth(Tree tree) {
            return TreePostScriptGenerator.this.doc.getWidth(TreePostScriptGenerator.this.getText(tree)) + ((double) (TreePostScriptGenerator.this.nodeWidthPadding * 2));
        }

        public double getHeight(Tree tree) {
            return (TreePostScriptGenerator.this.doc.getLineHeight() + ((double) TreePostScriptGenerator.this.nodeHeightPaddingAbove) + ((double) TreePostScriptGenerator.this.nodeHeightPaddingBelow)) * ((double) TreePostScriptGenerator.this.getText(tree).split("\n").length);
        }
    }

    public TreePostScriptGenerator(List<String> list, Tree tree) {
        this(list, tree, PostScriptDocument.DEFAULT_FONT, 11);
    }

    public TreePostScriptGenerator(List<String> list, Tree tree, String str, int i) {
        this.gapBetweenLevels = 17.0d;
        this.gapBetweenNodes = 7.0d;
        this.nodeWidthPadding = 1;
        this.nodeHeightPaddingAbove = 0;
        this.nodeHeightPaddingBelow = 5;
        this.root = tree;
        setTreeTextProvider(new TreeViewer.DefaultTreeTextProvider(list));
        this.doc = new PostScriptDocument(str, i);
        this.treeLayout = new TreeLayout<>(new TreeLayoutAdaptor(tree), new VariableExtentProvide(), new DefaultConfiguration(this.gapBetweenLevels, this.gapBetweenNodes, Configuration.Location.Bottom), true);
    }

    public String getPS() {
        generateEdges((Tree) getTree().getRoot());
        Iterator it = this.treeLayout.getNodeBounds().keySet().iterator();
        while (it.hasNext()) {
            generateNode((Tree) it.next());
        }
        Dimension size = this.treeLayout.getBounds().getBounds().getSize();
        this.doc.boundingBox(size.width, size.height);
        this.doc.close();
        return this.doc.getPS();
    }

    protected void generateEdges(Tree tree) {
        if (getTree().isLeaf(tree)) {
            return;
        }
        Rectangle2D.Double boundsOfNode = getBoundsOfNode(tree);
        double centerX = boundsOfNode.getCenterX();
        double d = boundsOfNode.y;
        for (Tree tree2 : getChildren(tree)) {
            Rectangle2D.Double boundsOfNode2 = getBoundsOfNode(tree2);
            this.doc.line(centerX, d, boundsOfNode2.getCenterX(), boundsOfNode2.getMaxY());
            generateEdges(tree2);
        }
    }

    protected void generateNode(Tree tree) {
        String[] strArrSplit = getText(tree).split("\n");
        Rectangle2D.Double boundsOfNode = getBoundsOfNode(tree);
        if (tree instanceof ErrorNode) {
            this.doc.highlight(boundsOfNode.x, boundsOfNode.y, boundsOfNode.width, boundsOfNode.height);
        }
        double d = boundsOfNode.x + ((double) this.nodeWidthPadding);
        double lineHeight = boundsOfNode.y + ((double) this.nodeHeightPaddingBelow);
        for (String str : strArrSplit) {
            this.doc.text(str, d, lineHeight);
            lineHeight += this.doc.getLineHeight();
        }
    }

    protected TreeForTreeLayout<Tree> getTree() {
        return this.treeLayout.getTree();
    }

    protected Iterable<Tree> getChildren(Tree tree) {
        return getTree().getChildren(tree);
    }

    protected Rectangle2D.Double getBoundsOfNode(Tree tree) {
        return (Rectangle2D.Double) this.treeLayout.getNodeBounds().get(tree);
    }

    protected String getText(Tree tree) {
        return Utils.escapeWhitespace(this.treeTextProvider.getText(tree), false);
    }

    public TreeTextProvider getTreeTextProvider() {
        return this.treeTextProvider;
    }

    public void setTreeTextProvider(TreeTextProvider treeTextProvider) {
        this.treeTextProvider = treeTextProvider;
    }
}
