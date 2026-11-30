package org.antlr.v4.runtime;

import java.util.ArrayDeque;
import java.util.BitSet;
import java.util.Collection;
import java.util.Deque;
import okhttp3.internal.http2.Settings;
import org.antlr.v4.runtime.atn.ATN;
import org.antlr.v4.runtime.atn.ATNState;
import org.antlr.v4.runtime.atn.ActionTransition;
import org.antlr.v4.runtime.atn.AtomTransition;
import org.antlr.v4.runtime.atn.DecisionState;
import org.antlr.v4.runtime.atn.LoopEndState;
import org.antlr.v4.runtime.atn.ParserATNSimulator;
import org.antlr.v4.runtime.atn.PrecedencePredicateTransition;
import org.antlr.v4.runtime.atn.PredicateTransition;
import org.antlr.v4.runtime.atn.PredictionContextCache;
import org.antlr.v4.runtime.atn.RuleStartState;
import org.antlr.v4.runtime.atn.RuleTransition;
import org.antlr.v4.runtime.atn.StarLoopEntryState;
import org.antlr.v4.runtime.atn.Transition;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.Pair;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class ParserInterpreter extends Parser {
    protected final Deque<Pair<ParserRuleContext, Integer>> _parentContextStack;
    protected final ATN atn;
    protected final DFA[] decisionToDFA;
    protected final String grammarFileName;
    protected final BitSet pushRecursionContextStates;
    protected final String[] ruleNames;
    protected final PredictionContextCache sharedContextCache;
    protected final String[] tokenNames;

    public ParserInterpreter(String str, Collection<String> collection, Collection<String> collection2, ATN atn, TokenStream tokenStream) {
        super(tokenStream);
        this.sharedContextCache = new PredictionContextCache();
        this._parentContextStack = new ArrayDeque();
        this.grammarFileName = str;
        this.atn = atn;
        this.tokenNames = (String[]) collection.toArray(new String[collection.size()]);
        this.ruleNames = (String[]) collection2.toArray(new String[collection2.size()]);
        this.decisionToDFA = new DFA[atn.getNumberOfDecisions()];
        int i = 0;
        while (true) {
            DFA[] dfaArr = this.decisionToDFA;
            if (i >= dfaArr.length) {
                break;
            }
            dfaArr[i] = new DFA(atn.getDecisionState(i), i);
            i++;
        }
        this.pushRecursionContextStates = new BitSet(atn.states.size());
        for (ATNState aTNState : atn.states) {
            if ((aTNState instanceof StarLoopEntryState) && ((StarLoopEntryState) aTNState).precedenceRuleDecision) {
                this.pushRecursionContextStates.set(aTNState.stateNumber);
            }
        }
        setInterpreter(new ParserATNSimulator(this, atn, this.decisionToDFA, this.sharedContextCache));
    }

    @Override // org.antlr.v4.runtime.Recognizer
    public ATN getATN() {
        return this.atn;
    }

    @Override // org.antlr.v4.runtime.Recognizer
    public String[] getTokenNames() {
        return this.tokenNames;
    }

    @Override // org.antlr.v4.runtime.Recognizer
    public String[] getRuleNames() {
        return this.ruleNames;
    }

    @Override // org.antlr.v4.runtime.Recognizer
    public String getGrammarFileName() {
        return this.grammarFileName;
    }

    public ParserRuleContext parse(int i) {
        RuleStartState ruleStartState = this.atn.ruleToStartState[i];
        InterpreterRuleContext interpreterRuleContext = new InterpreterRuleContext(null, -1, i);
        if (ruleStartState.isPrecedenceRule) {
            enterRecursionRule(interpreterRuleContext, ruleStartState.stateNumber, i, 0);
        } else {
            enterRule(interpreterRuleContext, ruleStartState.stateNumber, i);
        }
        while (true) {
            ATNState aTNState = getATNState();
            if (aTNState.getStateType() == 7) {
                if (this._ctx.isEmpty()) {
                    break;
                }
                visitRuleStopState(aTNState);
            } else {
                try {
                    visitState(aTNState);
                } catch (RecognitionException e) {
                    setState(this.atn.ruleToStopState[aTNState.ruleIndex].stateNumber);
                    getContext().exception = e;
                    getErrorHandler().reportError(this, e);
                    getErrorHandler().recover(this, e);
                }
            }
        }
        if (ruleStartState.isPrecedenceRule) {
            ParserRuleContext parserRuleContext = this._ctx;
            unrollRecursionContexts(this._parentContextStack.pop().a);
            return parserRuleContext;
        }
        exitRule();
        return interpreterRuleContext;
    }

    @Override // org.antlr.v4.runtime.Parser
    public void enterRecursionRule(ParserRuleContext parserRuleContext, int i, int i2, int i3) {
        this._parentContextStack.push(new Pair<>(this._ctx, Integer.valueOf(parserRuleContext.invokingState)));
        super.enterRecursionRule(parserRuleContext, i, i2, i3);
    }

    protected ATNState getATNState() {
        return this.atn.states.get(getState());
    }

    protected void visitState(ATNState aTNState) throws Throwable {
        int iAdaptivePredict;
        if (aTNState.getNumberOfTransitions() > 1) {
            getErrorHandler().sync(this);
            iAdaptivePredict = getInterpreter().adaptivePredict(this._input, ((DecisionState) aTNState).decision, this._ctx);
        } else {
            iAdaptivePredict = 1;
        }
        Transition transition = aTNState.transition(iAdaptivePredict - 1);
        switch (transition.getSerializationType()) {
            case 1:
                if (this.pushRecursionContextStates.get(aTNState.stateNumber) && !(transition.target instanceof LoopEndState)) {
                    pushNewRecursionContext(new InterpreterRuleContext(this._parentContextStack.peek().a, this._parentContextStack.peek().b.intValue(), this._ctx.getRuleIndex()), this.atn.ruleToStartState[aTNState.ruleIndex].stateNumber, this._ctx.getRuleIndex());
                }
                break;
            case 2:
            case 7:
            case 8:
                if (!transition.matches(this._input.LA(1), 1, Settings.DEFAULT_INITIAL_WINDOW_SIZE)) {
                    this._errHandler.recoverInline(this);
                }
                matchWildcard();
                break;
            case 3:
                RuleStartState ruleStartState = (RuleStartState) transition.target;
                int i = ruleStartState.ruleIndex;
                InterpreterRuleContext interpreterRuleContext = new InterpreterRuleContext(this._ctx, aTNState.stateNumber, i);
                if (ruleStartState.isPrecedenceRule) {
                    enterRecursionRule(interpreterRuleContext, ruleStartState.stateNumber, i, ((RuleTransition) transition).precedence);
                } else {
                    enterRule(interpreterRuleContext, transition.target.stateNumber, i);
                }
                break;
            case 4:
                PredicateTransition predicateTransition = (PredicateTransition) transition;
                if (!sempred(this._ctx, predicateTransition.ruleIndex, predicateTransition.predIndex)) {
                    throw new FailedPredicateException(this);
                }
                break;
            case 5:
                match(((AtomTransition) transition).label);
                break;
            case 6:
                ActionTransition actionTransition = (ActionTransition) transition;
                action(this._ctx, actionTransition.ruleIndex, actionTransition.actionIndex);
                break;
            case 9:
                matchWildcard();
                break;
            case 10:
                PrecedencePredicateTransition precedencePredicateTransition = (PrecedencePredicateTransition) transition;
                if (!precpred(this._ctx, precedencePredicateTransition.precedence)) {
                    throw new FailedPredicateException(this, String.format("precpred(_ctx, %d)", Integer.valueOf(precedencePredicateTransition.precedence)));
                }
                break;
            default:
                throw new UnsupportedOperationException("Unrecognized ATN transition type.");
        }
        setState(transition.target.stateNumber);
    }

    protected void visitRuleStopState(ATNState aTNState) {
        if (this.atn.ruleToStartState[aTNState.ruleIndex].isPrecedenceRule) {
            Pair<ParserRuleContext, Integer> pairPop = this._parentContextStack.pop();
            unrollRecursionContexts(pairPop.a);
            setState(pairPop.b.intValue());
        } else {
            exitRule();
        }
        setState(((RuleTransition) this.atn.states.get(getState()).transition(0)).followState.stateNumber);
    }
}
