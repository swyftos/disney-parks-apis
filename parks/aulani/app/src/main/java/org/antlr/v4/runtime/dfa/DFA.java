package org.antlr.v4.runtime.dfa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.antlr.v4.runtime.atn.ATNConfigSet;
import org.antlr.v4.runtime.atn.DecisionState;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class DFA {
    public final DecisionState atnStartState;
    public final int decision;
    private volatile boolean precedenceDfa;
    public volatile DFAState s0;
    public final Map<DFAState, DFAState> states;

    public DFA(DecisionState decisionState) {
        this(decisionState, 0);
    }

    public DFA(DecisionState decisionState, int i) {
        this.states = new HashMap();
        this.atnStartState = decisionState;
        this.decision = i;
    }

    public final boolean isPrecedenceDfa() {
        return this.precedenceDfa;
    }

    public final DFAState getPrecedenceStartState(int i) {
        if (!isPrecedenceDfa()) {
            throw new IllegalStateException("Only precedence DFAs may contain a precedence start state.");
        }
        if (i < 0 || i >= this.s0.edges.length) {
            return null;
        }
        return this.s0.edges[i];
    }

    public final void setPrecedenceStartState(int i, DFAState dFAState) {
        if (!isPrecedenceDfa()) {
            throw new IllegalStateException("Only precedence DFAs may contain a precedence start state.");
        }
        if (i < 0) {
            return;
        }
        synchronized (this.s0) {
            if (i >= this.s0.edges.length) {
                this.s0.edges = (DFAState[]) Arrays.copyOf(this.s0.edges, i + 1);
            }
            this.s0.edges[i] = dFAState;
        }
    }

    public final synchronized void setPrecedenceDfa(boolean z) {
        if (this.precedenceDfa != z) {
            this.states.clear();
            if (z) {
                DFAState dFAState = new DFAState(new ATNConfigSet());
                dFAState.edges = new DFAState[0];
                dFAState.isAcceptState = false;
                dFAState.requiresFullContext = false;
                this.s0 = dFAState;
            } else {
                this.s0 = null;
            }
            this.precedenceDfa = z;
        }
    }

    public List<DFAState> getStates() {
        ArrayList arrayList = new ArrayList(this.states.keySet());
        Collections.sort(arrayList, new Comparator<DFAState>() { // from class: org.antlr.v4.runtime.dfa.DFA.1
            @Override // java.util.Comparator
            public int compare(DFAState dFAState, DFAState dFAState2) {
                return dFAState.stateNumber - dFAState2.stateNumber;
            }
        });
        return arrayList;
    }

    public String toString() {
        return toString(null);
    }

    public String toString(String[] strArr) {
        return this.s0 == null ? "" : new DFASerializer(this, strArr).toString();
    }

    public String toLexerString() {
        return this.s0 == null ? "" : new LexerDFASerializer(this).toString();
    }
}
