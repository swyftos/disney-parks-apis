package org.antlr.v4.runtime.tree.gui;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.abego.treelayout.TreeForTreeLayout;
import org.antlr.v4.runtime.tree.Tree;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class TreeLayoutAdaptor implements TreeForTreeLayout<Tree> {
    private Tree root;

    private static class AntlrTreeChildrenIterable implements Iterable<Tree> {
        private final Tree tree;

        public AntlrTreeChildrenIterable(Tree tree) {
            this.tree = tree;
        }

        @Override // java.lang.Iterable
        public Iterator<Tree> iterator() {
            return new Iterator<Tree>() { // from class: org.antlr.v4.runtime.tree.gui.TreeLayoutAdaptor.AntlrTreeChildrenIterable.1
                private int i = 0;

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return AntlrTreeChildrenIterable.this.tree.getChildCount() > this.i;
                }

                @Override // java.util.Iterator
                public Tree next() {
                    if (hasNext()) {
                        Tree tree = AntlrTreeChildrenIterable.this.tree;
                        int i = this.i;
                        this.i = i + 1;
                        return tree.getChild(i);
                    }
                    throw new NoSuchElementException();
                }

                @Override // java.util.Iterator
                public void remove() {
                    throw new UnsupportedOperationException();
                }
            };
        }
    }

    private static class AntlrTreeChildrenReverseIterable implements Iterable<Tree> {
        private final Tree tree;

        public AntlrTreeChildrenReverseIterable(Tree tree) {
            this.tree = tree;
        }

        @Override // java.lang.Iterable
        public Iterator<Tree> iterator() {
            return new Iterator<Tree>() { // from class: org.antlr.v4.runtime.tree.gui.TreeLayoutAdaptor.AntlrTreeChildrenReverseIterable.1
                private int i;

                {
                    this.i = AntlrTreeChildrenReverseIterable.this.tree.getChildCount();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.i > 0;
                }

                @Override // java.util.Iterator
                public Tree next() {
                    if (hasNext()) {
                        Tree tree = AntlrTreeChildrenReverseIterable.this.tree;
                        int i = this.i - 1;
                        this.i = i;
                        return tree.getChild(i);
                    }
                    throw new NoSuchElementException();
                }

                @Override // java.util.Iterator
                public void remove() {
                    throw new UnsupportedOperationException();
                }
            };
        }
    }

    public TreeLayoutAdaptor(Tree tree) {
        this.root = tree;
    }

    public boolean isLeaf(Tree tree) {
        return tree.getChildCount() == 0;
    }

    public boolean isChildOfParent(Tree tree, Tree tree2) {
        return tree.getParent() == tree2;
    }

    public Tree getRoot() {
        return this.root;
    }

    public Tree getLastChild(Tree tree) {
        return tree.getChild(tree.getChildCount() - 1);
    }

    public Tree getFirstChild(Tree tree) {
        return tree.getChild(0);
    }

    public Iterable<Tree> getChildrenReverse(Tree tree) {
        return new AntlrTreeChildrenReverseIterable(tree);
    }

    public Iterable<Tree> getChildren(Tree tree) {
        return new AntlrTreeChildrenIterable(tree);
    }
}
