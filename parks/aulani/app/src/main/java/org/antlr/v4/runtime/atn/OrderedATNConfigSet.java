package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.misc.ObjectEqualityComparator;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class OrderedATNConfigSet extends ATNConfigSet {
    public OrderedATNConfigSet() {
        this.configLookup = new LexerConfigHashSet();
    }

    public static class LexerConfigHashSet extends ATNConfigSet.AbstractConfigHashSet {
        public LexerConfigHashSet() {
            super(ObjectEqualityComparator.INSTANCE);
        }
    }
}
