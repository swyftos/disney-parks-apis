package org.antlr.v4.runtime.dfa;

import java.util.Arrays;
import org.apache.tika.metadata.TikaCoreProperties;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class DFASerializer {
    final DFA dfa;
    final String[] tokenNames;

    public DFASerializer(DFA dfa, String[] strArr) {
        this.dfa = dfa;
        this.tokenNames = strArr;
    }

    public String toString() {
        if (this.dfa.s0 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (DFAState dFAState : this.dfa.getStates()) {
            int length = dFAState.edges != null ? dFAState.edges.length : 0;
            for (int i = 0; i < length; i++) {
                DFAState dFAState2 = dFAState.edges[i];
                if (dFAState2 != null && dFAState2.stateNumber != Integer.MAX_VALUE) {
                    sb.append(getStateString(dFAState));
                    sb.append("-").append(getEdgeLabel(i)).append("->").append(getStateString(dFAState2)).append('\n');
                }
            }
        }
        String string = sb.toString();
        if (string.length() == 0) {
            return null;
        }
        return string;
    }

    protected String getEdgeLabel(int i) {
        if (i == 0) {
            return "EOF";
        }
        String[] strArr = this.tokenNames;
        return strArr != null ? strArr[i - 1] : String.valueOf(i - 1);
    }

    protected String getStateString(DFAState dFAState) {
        String str = (dFAState.isAcceptState ? TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER : "") + "s" + dFAState.stateNumber + (dFAState.requiresFullContext ? "^" : "");
        if (!dFAState.isAcceptState) {
            return str;
        }
        if (dFAState.predicates != null) {
            return str + "=>" + Arrays.toString(dFAState.predicates);
        }
        return str + "=>" + dFAState.prediction;
    }
}
