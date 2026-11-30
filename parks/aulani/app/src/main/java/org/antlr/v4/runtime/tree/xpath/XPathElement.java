package org.antlr.v4.runtime.tree.xpath;

import java.util.Collection;
import org.antlr.v4.runtime.tree.ParseTree;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public abstract class XPathElement {
    protected boolean invert;
    protected String nodeName;

    public abstract Collection<ParseTree> evaluate(ParseTree parseTree);

    public XPathElement(String str) {
        this.nodeName = str;
    }

    public String toString() {
        return getClass().getSimpleName() + "[" + (this.invert ? XPath.NOT : "") + this.nodeName + "]";
    }
}
