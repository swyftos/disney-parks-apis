package org.antlr.v4.runtime.dfa;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class LexerDFASerializer extends DFASerializer {
    public LexerDFASerializer(DFA dfa) {
        super(dfa, null);
    }

    @Override // org.antlr.v4.runtime.dfa.DFASerializer
    protected String getEdgeLabel(int i) {
        return "'" + ((char) i) + "'";
    }
}
