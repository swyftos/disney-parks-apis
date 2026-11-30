package org.antlr.v4.runtime.atn;

import java.util.Iterator;
import okhttp3.internal.http2.Settings;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.LexerNoViableAltException;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.dfa.DFAState;
import org.antlr.v4.runtime.misc.Interval;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class LexerATNSimulator extends ATNSimulator {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int MAX_DFA_EDGE = 127;
    public static final int MIN_DFA_EDGE = 0;
    public static final boolean debug = false;
    public static final boolean dfa_debug = false;
    public static int match_calls;
    protected int charPositionInLine;
    public final DFA[] decisionToDFA;
    protected int line;
    protected int mode;
    protected final SimState prevAccept;
    protected final Lexer recog;
    protected int startIndex;

    protected static class SimState {
        protected DFAState dfaState;
        protected int index = -1;
        protected int line = 0;
        protected int charPos = -1;

        protected SimState() {
        }

        protected void reset() {
            this.index = -1;
            this.line = 0;
            this.charPos = -1;
            this.dfaState = null;
        }
    }

    public LexerATNSimulator(ATN atn, DFA[] dfaArr, PredictionContextCache predictionContextCache) {
        this(null, atn, dfaArr, predictionContextCache);
    }

    public LexerATNSimulator(Lexer lexer, ATN atn, DFA[] dfaArr, PredictionContextCache predictionContextCache) {
        super(atn, predictionContextCache);
        this.startIndex = -1;
        this.line = 1;
        this.charPositionInLine = 0;
        this.mode = 0;
        this.prevAccept = new SimState();
        this.decisionToDFA = dfaArr;
        this.recog = lexer;
    }

    public void copyState(LexerATNSimulator lexerATNSimulator) {
        this.charPositionInLine = lexerATNSimulator.charPositionInLine;
        this.line = lexerATNSimulator.line;
        this.mode = lexerATNSimulator.mode;
        this.startIndex = lexerATNSimulator.startIndex;
    }

    public int match(CharStream charStream, int i) {
        match_calls++;
        this.mode = i;
        int iMark = charStream.mark();
        try {
            this.startIndex = charStream.index();
            this.prevAccept.reset();
            DFA dfa = this.decisionToDFA[i];
            if (dfa.s0 == null) {
                return matchATN(charStream);
            }
            return execATN(charStream, dfa.s0);
        } finally {
            charStream.release(iMark);
        }
    }

    @Override // org.antlr.v4.runtime.atn.ATNSimulator
    public void reset() {
        this.prevAccept.reset();
        this.startIndex = -1;
        this.line = 1;
        this.charPositionInLine = 0;
        this.mode = 0;
    }

    protected int matchATN(CharStream charStream) {
        ATNConfigSet aTNConfigSetComputeStartState = computeStartState(charStream, this.atn.modeToStartState.get(this.mode));
        boolean z = aTNConfigSetComputeStartState.hasSemanticContext;
        aTNConfigSetComputeStartState.hasSemanticContext = false;
        DFAState dFAStateAddDFAState = addDFAState(aTNConfigSetComputeStartState);
        if (!z) {
            this.decisionToDFA[this.mode].s0 = dFAStateAddDFAState;
        }
        return execATN(charStream, dFAStateAddDFAState);
    }

    protected int execATN(CharStream charStream, DFAState dFAState) {
        int iLA = charStream.LA(1);
        while (true) {
            DFAState existingTargetState = getExistingTargetState(dFAState, iLA);
            if (existingTargetState == null) {
                existingTargetState = computeTargetState(charStream, dFAState, iLA);
            }
            if (existingTargetState == ERROR) {
                break;
            }
            if (existingTargetState.isAcceptState) {
                captureSimState(this.prevAccept, charStream, existingTargetState);
                if (iLA == -1) {
                    break;
                }
            }
            if (iLA != -1) {
                consume(charStream);
                iLA = charStream.LA(1);
            }
            dFAState = existingTargetState;
        }
        return failOrAccept(this.prevAccept, charStream, dFAState.configs, iLA);
    }

    protected DFAState getExistingTargetState(DFAState dFAState, int i) {
        if (dFAState.edges == null || i < 0 || i > 127) {
            return null;
        }
        return dFAState.edges[i];
    }

    protected DFAState computeTargetState(CharStream charStream, DFAState dFAState, int i) {
        OrderedATNConfigSet orderedATNConfigSet = new OrderedATNConfigSet();
        getReachableConfigSet(charStream, dFAState.configs, orderedATNConfigSet, i);
        if (orderedATNConfigSet.isEmpty()) {
            if (!orderedATNConfigSet.hasSemanticContext) {
                addDFAEdge(dFAState, i, ERROR);
            }
            return ERROR;
        }
        return addDFAEdge(dFAState, i, orderedATNConfigSet);
    }

    protected int failOrAccept(SimState simState, CharStream charStream, ATNConfigSet aTNConfigSet, int i) {
        if (simState.dfaState != null) {
            accept(charStream, simState.dfaState.lexerActionExecutor, this.startIndex, simState.index, simState.line, simState.charPos);
            return simState.dfaState.prediction;
        }
        if (i == -1 && charStream.index() == this.startIndex) {
            return -1;
        }
        throw new LexerNoViableAltException(this.recog, charStream, this.startIndex, aTNConfigSet);
    }

    protected void getReachableConfigSet(CharStream charStream, ATNConfigSet aTNConfigSet, ATNConfigSet aTNConfigSet2, int i) {
        int i2 = 0;
        for (ATNConfig aTNConfig : aTNConfigSet) {
            boolean z = aTNConfig.alt == i2;
            if (!z || !((LexerATNConfig) aTNConfig).hasPassedThroughNonGreedyDecision()) {
                int numberOfTransitions = aTNConfig.state.getNumberOfTransitions();
                for (int i3 = 0; i3 < numberOfTransitions; i3++) {
                    ATNState reachableTarget = getReachableTarget(aTNConfig.state.transition(i3), i);
                    if (reachableTarget != null) {
                        LexerATNConfig lexerATNConfig = (LexerATNConfig) aTNConfig;
                        LexerActionExecutor lexerActionExecutor = lexerATNConfig.getLexerActionExecutor();
                        if (lexerActionExecutor != null) {
                            lexerActionExecutor = lexerActionExecutor.fixOffsetBeforeMatch(charStream.index() - this.startIndex);
                        }
                        if (closure(charStream, new LexerATNConfig(lexerATNConfig, reachableTarget, lexerActionExecutor), aTNConfigSet2, z, true, i == -1)) {
                            i2 = aTNConfig.alt;
                            break;
                        }
                    }
                }
            }
        }
    }

    protected void accept(CharStream charStream, LexerActionExecutor lexerActionExecutor, int i, int i2, int i3, int i4) {
        Lexer lexer;
        charStream.seek(i2);
        this.line = i3;
        this.charPositionInLine = i4;
        if (charStream.LA(1) != -1) {
            consume(charStream);
        }
        if (lexerActionExecutor == null || (lexer = this.recog) == null) {
            return;
        }
        lexerActionExecutor.execute(lexer, charStream, i);
    }

    protected ATNState getReachableTarget(Transition transition, int i) {
        if (transition.matches(i, 0, Settings.DEFAULT_INITIAL_WINDOW_SIZE)) {
            return transition.target;
        }
        return null;
    }

    protected ATNConfigSet computeStartState(CharStream charStream, ATNState aTNState) {
        EmptyPredictionContext emptyPredictionContext = PredictionContext.EMPTY;
        OrderedATNConfigSet orderedATNConfigSet = new OrderedATNConfigSet();
        int i = 0;
        while (i < aTNState.getNumberOfTransitions()) {
            int i2 = i + 1;
            closure(charStream, new LexerATNConfig(aTNState.transition(i).target, i2, emptyPredictionContext), orderedATNConfigSet, false, false, false);
            i = i2;
        }
        return orderedATNConfigSet;
    }

    protected boolean closure(CharStream charStream, LexerATNConfig lexerATNConfig, ATNConfigSet aTNConfigSet, boolean z, boolean z2, boolean z3) {
        LexerATNSimulator lexerATNSimulator;
        CharStream charStream2;
        ATNConfigSet aTNConfigSet2;
        boolean z4;
        boolean z5;
        int i = 0;
        if (lexerATNConfig.state instanceof RuleStopState) {
            if (lexerATNConfig.context == null || lexerATNConfig.context.hasEmptyPath()) {
                if (lexerATNConfig.context == null || lexerATNConfig.context.isEmpty()) {
                    aTNConfigSet.add((ATNConfig) lexerATNConfig);
                    return true;
                }
                aTNConfigSet.add((ATNConfig) new LexerATNConfig(lexerATNConfig, lexerATNConfig.state, PredictionContext.EMPTY));
                z = true;
            }
            if (lexerATNConfig.context == null || lexerATNConfig.context.isEmpty()) {
                return z;
            }
            boolean zClosure = z;
            while (i < lexerATNConfig.context.size()) {
                if (lexerATNConfig.context.getReturnState(i) != Integer.MAX_VALUE) {
                    lexerATNSimulator = this;
                    charStream2 = charStream;
                    aTNConfigSet2 = aTNConfigSet;
                    z4 = z2;
                    z5 = z3;
                    zClosure = lexerATNSimulator.closure(charStream2, new LexerATNConfig(lexerATNConfig, this.atn.states.get(lexerATNConfig.context.getReturnState(i)), lexerATNConfig.context.getParent(i)), aTNConfigSet2, zClosure, z4, z5);
                } else {
                    lexerATNSimulator = this;
                    charStream2 = charStream;
                    aTNConfigSet2 = aTNConfigSet;
                    z4 = z2;
                    z5 = z3;
                }
                i++;
                this = lexerATNSimulator;
                charStream = charStream2;
                aTNConfigSet = aTNConfigSet2;
                z2 = z4;
                z3 = z5;
            }
            return zClosure;
        }
        ATNConfigSet aTNConfigSet3 = aTNConfigSet;
        if (!lexerATNConfig.state.onlyHasEpsilonTransitions() && (!z || !lexerATNConfig.hasPassedThroughNonGreedyDecision())) {
            aTNConfigSet3.add((ATNConfig) lexerATNConfig);
        }
        ATNState aTNState = lexerATNConfig.state;
        while (i < aTNState.getNumberOfTransitions()) {
            ATNConfigSet aTNConfigSet4 = aTNConfigSet3;
            LexerATNConfig epsilonTarget = getEpsilonTarget(charStream, lexerATNConfig, aTNState.transition(i), aTNConfigSet4, z2, z3);
            aTNConfigSet3 = aTNConfigSet4;
            if (epsilonTarget != null) {
                z = closure(charStream, epsilonTarget, aTNConfigSet3, z, z2, z3);
            }
            i++;
        }
        return z;
    }

    protected LexerATNConfig getEpsilonTarget(CharStream charStream, LexerATNConfig lexerATNConfig, Transition transition, ATNConfigSet aTNConfigSet, boolean z, boolean z2) {
        int serializationType = transition.getSerializationType();
        if (serializationType == 10) {
            throw new UnsupportedOperationException("Precedence predicates are not supported in lexers.");
        }
        switch (serializationType) {
            case 1:
                return new LexerATNConfig(lexerATNConfig, transition.target);
            case 2:
            case 5:
            case 7:
                if (z2 && transition.matches(-1, 0, Settings.DEFAULT_INITIAL_WINDOW_SIZE)) {
                    return new LexerATNConfig(lexerATNConfig, transition.target);
                }
                return null;
            case 3:
                return new LexerATNConfig(lexerATNConfig, transition.target, SingletonPredictionContext.create(lexerATNConfig.context, ((RuleTransition) transition).followState.stateNumber));
            case 4:
                PredicateTransition predicateTransition = (PredicateTransition) transition;
                aTNConfigSet.hasSemanticContext = true;
                if (evaluatePredicate(charStream, predicateTransition.ruleIndex, predicateTransition.predIndex, z)) {
                    return new LexerATNConfig(lexerATNConfig, transition.target);
                }
                return null;
            case 6:
                if (lexerATNConfig.context == null || lexerATNConfig.context.hasEmptyPath()) {
                    return new LexerATNConfig(lexerATNConfig, transition.target, LexerActionExecutor.append(lexerATNConfig.getLexerActionExecutor(), this.atn.lexerActions[((ActionTransition) transition).actionIndex]));
                }
                return new LexerATNConfig(lexerATNConfig, transition.target);
            default:
                return null;
        }
    }

    protected boolean evaluatePredicate(CharStream charStream, int i, int i2, boolean z) {
        Lexer lexer = this.recog;
        if (lexer == null) {
            return true;
        }
        if (!z) {
            return lexer.sempred(null, i, i2);
        }
        int i3 = this.charPositionInLine;
        int i4 = this.line;
        int iIndex = charStream.index();
        int iMark = charStream.mark();
        try {
            consume(charStream);
            return this.recog.sempred(null, i, i2);
        } finally {
            this.charPositionInLine = i3;
            this.line = i4;
            charStream.seek(iIndex);
            charStream.release(iMark);
        }
    }

    protected void captureSimState(SimState simState, CharStream charStream, DFAState dFAState) {
        simState.index = charStream.index();
        simState.line = this.line;
        simState.charPos = this.charPositionInLine;
        simState.dfaState = dFAState;
    }

    protected DFAState addDFAEdge(DFAState dFAState, int i, ATNConfigSet aTNConfigSet) {
        boolean z = aTNConfigSet.hasSemanticContext;
        aTNConfigSet.hasSemanticContext = false;
        DFAState dFAStateAddDFAState = addDFAState(aTNConfigSet);
        if (z) {
            return dFAStateAddDFAState;
        }
        addDFAEdge(dFAState, i, dFAStateAddDFAState);
        return dFAStateAddDFAState;
    }

    protected void addDFAEdge(DFAState dFAState, int i, DFAState dFAState2) {
        if (i < 0 || i > 127) {
            return;
        }
        synchronized (dFAState) {
            if (dFAState.edges == null) {
                dFAState.edges = new DFAState[128];
            }
            dFAState.edges[i] = dFAState2;
        }
    }

    protected DFAState addDFAState(ATNConfigSet aTNConfigSet) {
        ATNConfig next;
        DFAState dFAState = new DFAState(aTNConfigSet);
        Iterator<ATNConfig> it = aTNConfigSet.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next.state instanceof RuleStopState));
        if (next != null) {
            dFAState.isAcceptState = true;
            dFAState.lexerActionExecutor = ((LexerATNConfig) next).getLexerActionExecutor();
            dFAState.prediction = this.atn.ruleToTokenType[next.state.ruleIndex];
        }
        DFA dfa = this.decisionToDFA[this.mode];
        synchronized (dfa.states) {
            DFAState dFAState2 = dfa.states.get(dFAState);
            if (dFAState2 != null) {
                return dFAState2;
            }
            dFAState.stateNumber = dfa.states.size();
            aTNConfigSet.setReadonly(true);
            dFAState.configs = aTNConfigSet;
            dfa.states.put(dFAState, dFAState);
            return dFAState;
        }
    }

    public final DFA getDFA(int i) {
        return this.decisionToDFA[i];
    }

    public String getText(CharStream charStream) {
        return charStream.getText(Interval.of(this.startIndex, charStream.index() - 1));
    }

    public int getLine() {
        return this.line;
    }

    public void setLine(int i) {
        this.line = i;
    }

    public int getCharPositionInLine() {
        return this.charPositionInLine;
    }

    public void setCharPositionInLine(int i) {
        this.charPositionInLine = i;
    }

    public void consume(CharStream charStream) {
        if (charStream.LA(1) == 10) {
            this.line++;
            this.charPositionInLine = 0;
        } else {
            this.charPositionInLine++;
        }
        charStream.consume();
    }

    public String getTokenName(int i) {
        if (i == -1) {
            return "EOF";
        }
        return "'" + ((char) i) + "'";
    }
}
