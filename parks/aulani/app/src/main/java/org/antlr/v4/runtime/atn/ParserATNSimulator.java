package org.antlr.v4.runtime.atn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.NoViableAltException;
import org.antlr.v4.runtime.Parser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.RuleContext;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.dfa.DFAState;
import org.antlr.v4.runtime.misc.DoubleKeyMap;
import org.antlr.v4.runtime.misc.IntervalSet;
import org.antlr.v4.runtime.misc.Pair;
import org.apache.tika.metadata.TikaCoreProperties;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class ParserATNSimulator extends ATNSimulator {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final boolean debug = false;
    public static final boolean debug_list_atn_decisions = false;
    public static final boolean dfa_debug = false;
    public static final boolean retry_debug = false;
    protected TokenStream _input;
    protected ParserRuleContext _outerContext;
    protected int _startIndex;
    public final DFA[] decisionToDFA;
    protected DoubleKeyMap<PredictionContext, PredictionContext, PredictionContext> mergeCache;
    private PredictionMode mode;
    protected final Parser parser;

    @Override // org.antlr.v4.runtime.atn.ATNSimulator
    public void reset() {
    }

    public ParserATNSimulator(ATN atn, DFA[] dfaArr, PredictionContextCache predictionContextCache) {
        this(null, atn, dfaArr, predictionContextCache);
    }

    public ParserATNSimulator(Parser parser, ATN atn, DFA[] dfaArr, PredictionContextCache predictionContextCache) {
        super(atn, predictionContextCache);
        this.mode = PredictionMode.LL;
        this.parser = parser;
        this.decisionToDFA = dfaArr;
    }

    public int adaptivePredict(TokenStream tokenStream, int i, ParserRuleContext parserRuleContext) throws Throwable {
        ParserATNSimulator parserATNSimulator;
        TokenStream tokenStream2;
        Throwable th;
        DFAState precedenceStartState;
        this._input = tokenStream;
        this._startIndex = tokenStream.index();
        this._outerContext = parserRuleContext;
        DFA dfa = this.decisionToDFA[i];
        int iMark = tokenStream.mark();
        int iIndex = tokenStream.index();
        try {
            if (dfa.isPrecedenceDfa()) {
                try {
                    precedenceStartState = dfa.getPrecedenceStartState(this.parser.getPrecedence());
                } catch (Throwable th2) {
                    th = th2;
                    parserATNSimulator = this;
                    tokenStream2 = tokenStream;
                    parserATNSimulator.mergeCache = null;
                    tokenStream2.seek(iIndex);
                    tokenStream2.release(iMark);
                    throw th;
                }
            } else {
                precedenceStartState = dfa.s0;
            }
            if (precedenceStartState == null) {
                if (parserRuleContext == null) {
                    parserRuleContext = ParserRuleContext.EMPTY;
                }
                if (!dfa.isPrecedenceDfa() && (dfa.atnStartState instanceof StarLoopEntryState) && ((StarLoopEntryState) dfa.atnStartState).precedenceRuleDecision) {
                    dfa.setPrecedenceDfa(true);
                }
                ATNConfigSet aTNConfigSetComputeStartState = computeStartState(dfa.atnStartState, ParserRuleContext.EMPTY, false);
                if (dfa.isPrecedenceDfa()) {
                    precedenceStartState = addDFAState(dfa, new DFAState(applyPrecedenceFilter(aTNConfigSetComputeStartState)));
                    dfa.setPrecedenceStartState(this.parser.getPrecedence(), precedenceStartState);
                } else {
                    precedenceStartState = addDFAState(dfa, new DFAState(aTNConfigSetComputeStartState));
                    dfa.s0 = precedenceStartState;
                }
            }
            parserATNSimulator = this;
            tokenStream2 = tokenStream;
            try {
                int iExecATN = parserATNSimulator.execATN(dfa, precedenceStartState, tokenStream2, iIndex, parserRuleContext);
                parserATNSimulator.mergeCache = null;
                tokenStream2.seek(iIndex);
                tokenStream2.release(iMark);
                return iExecATN;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                parserATNSimulator.mergeCache = null;
                tokenStream2.seek(iIndex);
                tokenStream2.release(iMark);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            parserATNSimulator = this;
            tokenStream2 = tokenStream;
        }
    }

    protected int execATN(DFA dfa, DFAState dFAState, TokenStream tokenStream, int i, ParserRuleContext parserRuleContext) {
        BitSet bitSetEvalSemanticContext;
        ParserRuleContext parserRuleContext2 = parserRuleContext;
        int iLA = tokenStream.LA(1);
        DFAState dFAState2 = dFAState;
        while (true) {
            DFAState existingTargetState = getExistingTargetState(dFAState2, iLA);
            if (existingTargetState == null) {
                existingTargetState = computeTargetState(dfa, dFAState2, iLA);
            }
            if (existingTargetState == ERROR) {
                NoViableAltException noViableAltExceptionNoViableAlt = noViableAlt(tokenStream, parserRuleContext2, dFAState2.configs, i);
                tokenStream.seek(i);
                int synValidOrSemInvalidAltThatFinishedDecisionEntryRule = getSynValidOrSemInvalidAltThatFinishedDecisionEntryRule(dFAState2.configs, parserRuleContext2);
                if (synValidOrSemInvalidAltThatFinishedDecisionEntryRule != 0) {
                    return synValidOrSemInvalidAltThatFinishedDecisionEntryRule;
                }
                throw noViableAltExceptionNoViableAlt;
            }
            if (existingTargetState.requiresFullContext && this.mode != PredictionMode.SLL) {
                if (existingTargetState.predicates != null) {
                    int iIndex = tokenStream.index();
                    if (iIndex != i) {
                        tokenStream.seek(i);
                    }
                    bitSetEvalSemanticContext = evalSemanticContext(existingTargetState.predicates, parserRuleContext2, true);
                    if (bitSetEvalSemanticContext.cardinality() == 1) {
                        return bitSetEvalSemanticContext.nextSetBit(0);
                    }
                    if (iIndex != i) {
                        tokenStream.seek(iIndex);
                    }
                } else {
                    bitSetEvalSemanticContext = null;
                }
                ATNConfigSet aTNConfigSetComputeStartState = computeStartState(dfa.atnStartState, parserRuleContext2, true);
                reportAttemptingFullContext(dfa, bitSetEvalSemanticContext, existingTargetState.configs, i, tokenStream.index());
                return execATNWithFullContext(dfa, existingTargetState, aTNConfigSetComputeStartState, tokenStream, i, parserRuleContext2);
            }
            ParserRuleContext parserRuleContext3 = parserRuleContext2;
            if (existingTargetState.isAcceptState) {
                if (existingTargetState.predicates == null) {
                    return existingTargetState.prediction;
                }
                int iIndex2 = tokenStream.index();
                tokenStream.seek(i);
                BitSet bitSetEvalSemanticContext2 = evalSemanticContext(existingTargetState.predicates, parserRuleContext3, true);
                int iCardinality = bitSetEvalSemanticContext2.cardinality();
                if (iCardinality == 0) {
                    throw noViableAlt(tokenStream, parserRuleContext3, existingTargetState.configs, i);
                }
                if (iCardinality == 1) {
                    return bitSetEvalSemanticContext2.nextSetBit(0);
                }
                reportAmbiguity(dfa, existingTargetState, i, iIndex2, false, bitSetEvalSemanticContext2, existingTargetState.configs);
                return bitSetEvalSemanticContext2.nextSetBit(0);
            }
            if (iLA != -1) {
                tokenStream.consume();
                iLA = tokenStream.LA(1);
            }
            parserRuleContext2 = parserRuleContext3;
            dFAState2 = existingTargetState;
        }
    }

    protected DFAState getExistingTargetState(DFAState dFAState, int i) {
        int i2;
        DFAState[] dFAStateArr = dFAState.edges;
        if (dFAStateArr == null || (i2 = i + 1) < 0 || i2 >= dFAStateArr.length) {
            return null;
        }
        return dFAStateArr[i2];
    }

    protected DFAState computeTargetState(DFA dfa, DFAState dFAState, int i) {
        ATNConfigSet aTNConfigSetComputeReachSet = computeReachSet(dFAState.configs, i, false);
        if (aTNConfigSetComputeReachSet == null) {
            addDFAEdge(dfa, dFAState, i, ERROR);
            return ERROR;
        }
        DFAState dFAState2 = new DFAState(aTNConfigSetComputeReachSet);
        int uniqueAlt = getUniqueAlt(aTNConfigSetComputeReachSet);
        if (uniqueAlt != 0) {
            dFAState2.isAcceptState = true;
            dFAState2.configs.uniqueAlt = uniqueAlt;
            dFAState2.prediction = uniqueAlt;
        } else if (PredictionMode.hasSLLConflictTerminatingPrediction(this.mode, aTNConfigSetComputeReachSet)) {
            dFAState2.configs.conflictingAlts = getConflictingAlts(aTNConfigSetComputeReachSet);
            dFAState2.requiresFullContext = true;
            dFAState2.isAcceptState = true;
            dFAState2.prediction = dFAState2.configs.conflictingAlts.nextSetBit(0);
        }
        if (dFAState2.isAcceptState && dFAState2.configs.hasSemanticContext) {
            predicateDFAState(dFAState2, this.atn.getDecisionState(dfa.decision));
            if (dFAState2.predicates != null) {
                dFAState2.prediction = 0;
            }
        }
        return addDFAEdge(dfa, dFAState, i, dFAState2);
    }

    protected void predicateDFAState(DFAState dFAState, DecisionState decisionState) {
        int numberOfTransitions = decisionState.getNumberOfTransitions();
        BitSet conflictingAltsOrUniqueAlt = getConflictingAltsOrUniqueAlt(dFAState.configs);
        SemanticContext[] predsForAmbigAlts = getPredsForAmbigAlts(conflictingAltsOrUniqueAlt, dFAState.configs, numberOfTransitions);
        if (predsForAmbigAlts != null) {
            dFAState.predicates = getPredicatePredictions(conflictingAltsOrUniqueAlt, predsForAmbigAlts);
            dFAState.prediction = 0;
        } else {
            dFAState.prediction = conflictingAltsOrUniqueAlt.nextSetBit(0);
        }
    }

    protected int execATNWithFullContext(DFA dfa, DFAState dFAState, ATNConfigSet aTNConfigSet, TokenStream tokenStream, int i, ParserRuleContext parserRuleContext) {
        ATNConfigSet aTNConfigSetComputeReachSet;
        int iResolvesToJustOneViableAlt;
        boolean z;
        int singleViableAlt;
        tokenStream.seek(i);
        int iLA = tokenStream.LA(1);
        while (true) {
            aTNConfigSetComputeReachSet = computeReachSet(aTNConfigSet, iLA, true);
            if (aTNConfigSetComputeReachSet == null) {
                NoViableAltException noViableAltExceptionNoViableAlt = noViableAlt(tokenStream, parserRuleContext, aTNConfigSet, i);
                tokenStream.seek(i);
                int synValidOrSemInvalidAltThatFinishedDecisionEntryRule = getSynValidOrSemInvalidAltThatFinishedDecisionEntryRule(aTNConfigSet, parserRuleContext);
                if (synValidOrSemInvalidAltThatFinishedDecisionEntryRule != 0) {
                    return synValidOrSemInvalidAltThatFinishedDecisionEntryRule;
                }
                throw noViableAltExceptionNoViableAlt;
            }
            Collection<BitSet> conflictingAltSubsets = PredictionMode.getConflictingAltSubsets(aTNConfigSetComputeReachSet);
            aTNConfigSetComputeReachSet.uniqueAlt = getUniqueAlt(aTNConfigSetComputeReachSet);
            if (aTNConfigSetComputeReachSet.uniqueAlt != 0) {
                iResolvesToJustOneViableAlt = aTNConfigSetComputeReachSet.uniqueAlt;
            } else {
                if (this.mode != PredictionMode.LL_EXACT_AMBIG_DETECTION) {
                    iResolvesToJustOneViableAlt = PredictionMode.resolvesToJustOneViableAlt(conflictingAltSubsets);
                    if (iResolvesToJustOneViableAlt != 0) {
                    }
                } else if (PredictionMode.allSubsetsConflict(conflictingAltSubsets) && PredictionMode.allSubsetsEqual(conflictingAltSubsets)) {
                    singleViableAlt = PredictionMode.getSingleViableAlt(conflictingAltSubsets);
                    z = true;
                    break;
                }
                if (iLA != -1) {
                    tokenStream.consume();
                    iLA = tokenStream.LA(1);
                }
                aTNConfigSet = aTNConfigSetComputeReachSet;
            }
            singleViableAlt = iResolvesToJustOneViableAlt;
            z = false;
            break;
        }
        if (aTNConfigSetComputeReachSet.uniqueAlt != 0) {
            reportContextSensitivity(dfa, singleViableAlt, aTNConfigSetComputeReachSet, i, tokenStream.index());
            return singleViableAlt;
        }
        int i2 = singleViableAlt;
        reportAmbiguity(dfa, dFAState, i, tokenStream.index(), z, null, aTNConfigSetComputeReachSet);
        return i2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    protected ATNConfigSet computeReachSet(ATNConfigSet aTNConfigSet, int i, boolean z) {
        boolean z2 = z;
        if (this.mergeCache == null) {
            this.mergeCache = new DoubleKeyMap<>();
        }
        ATNConfigSet aTNConfigSet2 = new ATNConfigSet(z2);
        Iterator<ATNConfig> it = aTNConfigSet.iterator();
        ArrayList arrayList = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ATNConfig next = it.next();
            if (!(next.state instanceof RuleStopState)) {
                int numberOfTransitions = next.state.getNumberOfTransitions();
                for (int i2 = 0; i2 < numberOfTransitions; i2++) {
                    ATNState reachableTarget = getReachableTarget(next.state.transition(i2), i);
                    if (reachableTarget != null) {
                        aTNConfigSet2.add(new ATNConfig(next, reachableTarget), this.mergeCache);
                    }
                }
            } else if (z2 || i == -1) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(next);
            }
        }
        ATNConfigSet aTNConfigSetRemoveAllConfigsNotInRuleStopState = (arrayList != null || i == -1 || (aTNConfigSet2.size() != 1 && getUniqueAlt(aTNConfigSet2) == 0)) ? null : aTNConfigSet2;
        if (aTNConfigSetRemoveAllConfigsNotInRuleStopState == null) {
            ATNConfigSet aTNConfigSet3 = new ATNConfigSet(z2);
            HashSet hashSet = new HashSet();
            boolean z3 = i == -1;
            Iterator<ATNConfig> it2 = aTNConfigSet2.iterator();
            while (it2.hasNext()) {
                closure(it2.next(), aTNConfigSet3, hashSet, false, z2, z3);
                z2 = z;
            }
            aTNConfigSetRemoveAllConfigsNotInRuleStopState = aTNConfigSet3;
        }
        if (i == -1) {
            aTNConfigSetRemoveAllConfigsNotInRuleStopState = removeAllConfigsNotInRuleStopState(aTNConfigSetRemoveAllConfigsNotInRuleStopState, aTNConfigSetRemoveAllConfigsNotInRuleStopState == aTNConfigSet2);
        }
        if (arrayList != null && (!z || !PredictionMode.hasConfigInRuleStopState(aTNConfigSetRemoveAllConfigsNotInRuleStopState))) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                aTNConfigSetRemoveAllConfigsNotInRuleStopState.add((ATNConfig) it3.next(), this.mergeCache);
            }
        }
        if (aTNConfigSetRemoveAllConfigsNotInRuleStopState.isEmpty()) {
            return null;
        }
        return aTNConfigSetRemoveAllConfigsNotInRuleStopState;
    }

    protected ATNConfigSet removeAllConfigsNotInRuleStopState(ATNConfigSet aTNConfigSet, boolean z) {
        if (PredictionMode.allConfigsInRuleStopStates(aTNConfigSet)) {
            return aTNConfigSet;
        }
        ATNConfigSet aTNConfigSet2 = new ATNConfigSet(aTNConfigSet.fullCtx);
        for (ATNConfig aTNConfig : aTNConfigSet) {
            if (aTNConfig.state instanceof RuleStopState) {
                aTNConfigSet2.add(aTNConfig, this.mergeCache);
            } else if (z && aTNConfig.state.onlyHasEpsilonTransitions() && this.atn.nextTokens(aTNConfig.state).contains(-2)) {
                aTNConfigSet2.add(new ATNConfig(aTNConfig, this.atn.ruleToStopState[aTNConfig.state.ruleIndex]), this.mergeCache);
            }
        }
        return aTNConfigSet2;
    }

    protected ATNConfigSet computeStartState(ATNState aTNState, RuleContext ruleContext, boolean z) {
        PredictionContext predictionContextFromRuleContext = PredictionContext.fromRuleContext(this.atn, ruleContext);
        ATNConfigSet aTNConfigSet = new ATNConfigSet(z);
        int i = 0;
        while (i < aTNState.getNumberOfTransitions()) {
            int i2 = i + 1;
            closure(new ATNConfig(aTNState.transition(i).target, i2, predictionContextFromRuleContext), aTNConfigSet, new HashSet(), true, z, false);
            i = i2;
        }
        return aTNConfigSet;
    }

    protected ATNConfigSet applyPrecedenceFilter(ATNConfigSet aTNConfigSet) {
        PredictionContext predictionContext;
        SemanticContext semanticContextEvalPrecedence;
        HashMap map = new HashMap();
        ATNConfigSet aTNConfigSet2 = new ATNConfigSet(aTNConfigSet.fullCtx);
        for (ATNConfig aTNConfig : aTNConfigSet) {
            if (aTNConfig.alt == 1 && (semanticContextEvalPrecedence = aTNConfig.semanticContext.evalPrecedence(this.parser, this._outerContext)) != null) {
                map.put(Integer.valueOf(aTNConfig.state.stateNumber), aTNConfig.context);
                if (semanticContextEvalPrecedence != aTNConfig.semanticContext) {
                    aTNConfigSet2.add(new ATNConfig(aTNConfig, semanticContextEvalPrecedence), this.mergeCache);
                } else {
                    aTNConfigSet2.add(aTNConfig, this.mergeCache);
                }
            }
        }
        for (ATNConfig aTNConfig2 : aTNConfigSet) {
            if (aTNConfig2.alt != 1 && ((predictionContext = (PredictionContext) map.get(Integer.valueOf(aTNConfig2.state.stateNumber))) == null || !predictionContext.equals(aTNConfig2.context))) {
                aTNConfigSet2.add(aTNConfig2, this.mergeCache);
            }
        }
        return aTNConfigSet2;
    }

    protected ATNState getReachableTarget(Transition transition, int i) {
        if (transition.matches(i, 0, this.atn.maxTokenType)) {
            return transition.target;
        }
        return null;
    }

    protected SemanticContext[] getPredsForAmbigAlts(BitSet bitSet, ATNConfigSet aTNConfigSet, int i) {
        SemanticContext[] semanticContextArr = new SemanticContext[i + 1];
        for (ATNConfig aTNConfig : aTNConfigSet) {
            if (bitSet.get(aTNConfig.alt)) {
                semanticContextArr[aTNConfig.alt] = SemanticContext.or(semanticContextArr[aTNConfig.alt], aTNConfig.semanticContext);
            }
        }
        int i2 = 0;
        for (int i3 = 1; i3 <= i; i3++) {
            SemanticContext semanticContext = semanticContextArr[i3];
            if (semanticContext == null) {
                semanticContextArr[i3] = SemanticContext.NONE;
            } else if (semanticContext != SemanticContext.NONE) {
                i2++;
            }
        }
        if (i2 == 0) {
            return null;
        }
        return semanticContextArr;
    }

    protected DFAState.PredPrediction[] getPredicatePredictions(BitSet bitSet, SemanticContext[] semanticContextArr) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (int i = 1; i < semanticContextArr.length; i++) {
            SemanticContext semanticContext = semanticContextArr[i];
            if (bitSet != null && bitSet.get(i)) {
                arrayList.add(new DFAState.PredPrediction(semanticContext, i));
            }
            if (semanticContext != SemanticContext.NONE) {
                z = true;
            }
        }
        if (z) {
            return (DFAState.PredPrediction[]) arrayList.toArray(new DFAState.PredPrediction[arrayList.size()]);
        }
        return null;
    }

    protected int getSynValidOrSemInvalidAltThatFinishedDecisionEntryRule(ATNConfigSet aTNConfigSet, ParserRuleContext parserRuleContext) {
        int altThatFinishedDecisionEntryRule;
        Pair<ATNConfigSet, ATNConfigSet> pairSplitAccordingToSemanticValidity = splitAccordingToSemanticValidity(aTNConfigSet, parserRuleContext);
        ATNConfigSet aTNConfigSet2 = pairSplitAccordingToSemanticValidity.a;
        ATNConfigSet aTNConfigSet3 = pairSplitAccordingToSemanticValidity.b;
        int altThatFinishedDecisionEntryRule2 = getAltThatFinishedDecisionEntryRule(aTNConfigSet2);
        if (altThatFinishedDecisionEntryRule2 != 0) {
            return altThatFinishedDecisionEntryRule2;
        }
        if (aTNConfigSet3.size() <= 0 || (altThatFinishedDecisionEntryRule = getAltThatFinishedDecisionEntryRule(aTNConfigSet3)) == 0) {
            return 0;
        }
        return altThatFinishedDecisionEntryRule;
    }

    protected int getAltThatFinishedDecisionEntryRule(ATNConfigSet aTNConfigSet) {
        IntervalSet intervalSet = new IntervalSet(new int[0]);
        for (ATNConfig aTNConfig : aTNConfigSet) {
            if (aTNConfig.reachesIntoOuterContext > 0 || ((aTNConfig.state instanceof RuleStopState) && aTNConfig.context.hasEmptyPath())) {
                intervalSet.add(aTNConfig.alt);
            }
        }
        if (intervalSet.size() == 0) {
            return 0;
        }
        return intervalSet.getMinElement();
    }

    protected Pair<ATNConfigSet, ATNConfigSet> splitAccordingToSemanticValidity(ATNConfigSet aTNConfigSet, ParserRuleContext parserRuleContext) {
        ATNConfigSet aTNConfigSet2 = new ATNConfigSet(aTNConfigSet.fullCtx);
        ATNConfigSet aTNConfigSet3 = new ATNConfigSet(aTNConfigSet.fullCtx);
        for (ATNConfig aTNConfig : aTNConfigSet) {
            if (aTNConfig.semanticContext != SemanticContext.NONE) {
                if (aTNConfig.semanticContext.eval(this.parser, parserRuleContext)) {
                    aTNConfigSet2.add(aTNConfig);
                } else {
                    aTNConfigSet3.add(aTNConfig);
                }
            } else {
                aTNConfigSet2.add(aTNConfig);
            }
        }
        return new Pair<>(aTNConfigSet2, aTNConfigSet3);
    }

    protected BitSet evalSemanticContext(DFAState.PredPrediction[] predPredictionArr, ParserRuleContext parserRuleContext, boolean z) {
        BitSet bitSet = new BitSet();
        for (DFAState.PredPrediction predPrediction : predPredictionArr) {
            if (predPrediction.pred == SemanticContext.NONE) {
                bitSet.set(predPrediction.alt);
                if (!z) {
                    break;
                }
            } else {
                if (predPrediction.pred.eval(this.parser, parserRuleContext)) {
                    bitSet.set(predPrediction.alt);
                    if (!z) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        return bitSet;
    }

    protected void closure(ATNConfig aTNConfig, ATNConfigSet aTNConfigSet, Set<ATNConfig> set, boolean z, boolean z2, boolean z3) {
        closureCheckingStopState(aTNConfig, aTNConfigSet, set, z, z2, 0, z3);
    }

    protected void closureCheckingStopState(ATNConfig aTNConfig, ATNConfigSet aTNConfigSet, Set<ATNConfig> set, boolean z, boolean z2, int i, boolean z3) {
        ATNConfig aTNConfig2;
        int i2;
        if (aTNConfig.state instanceof RuleStopState) {
            if (!aTNConfig.context.isEmpty()) {
                int i3 = 0;
                while (i3 < aTNConfig.context.size()) {
                    if (aTNConfig.context.getReturnState(i3) == Integer.MAX_VALUE) {
                        if (z2) {
                            aTNConfigSet.add(new ATNConfig(aTNConfig, aTNConfig.state, PredictionContext.EMPTY), this.mergeCache);
                        } else {
                            closure_(aTNConfig, aTNConfigSet, set, z, z2, i, z3);
                        }
                        aTNConfig2 = aTNConfig;
                        i2 = i;
                    } else {
                        aTNConfig2 = aTNConfig;
                        i2 = i;
                        ATNConfig aTNConfig3 = new ATNConfig(this.atn.states.get(aTNConfig2.context.getReturnState(i3)), aTNConfig2.alt, aTNConfig2.context.getParent(i3), aTNConfig2.semanticContext);
                        aTNConfig3.reachesIntoOuterContext = aTNConfig2.reachesIntoOuterContext;
                        closureCheckingStopState(aTNConfig3, aTNConfigSet, set, z, z2, i2 - 1, z3);
                    }
                    i3++;
                    aTNConfig = aTNConfig2;
                    i = i2;
                }
                return;
            }
            if (z2) {
                aTNConfigSet.add(aTNConfig, this.mergeCache);
                return;
            } else {
                aTNConfig = aTNConfig;
                i = i;
            }
        }
        closure_(aTNConfig, aTNConfigSet, set, z, z2, i, z3);
    }

    protected void closure_(ATNConfig aTNConfig, ATNConfigSet aTNConfigSet, Set<ATNConfig> set, boolean z, boolean z2, int i, boolean z3) {
        int i2;
        int i3;
        ATNState aTNState = aTNConfig.state;
        if (!aTNState.onlyHasEpsilonTransitions()) {
            aTNConfigSet.add(aTNConfig, this.mergeCache);
        }
        for (int i4 = 0; i4 < aTNState.getNumberOfTransitions(); i4++) {
            Transition transition = aTNState.transition(i4);
            boolean z4 = !(transition instanceof ActionTransition) && z;
            ATNConfig epsilonTarget = getEpsilonTarget(aTNConfig, transition, z4, i == 0, z2, z3);
            if (epsilonTarget != null && (transition.isEpsilon() || set.add(epsilonTarget))) {
                if (aTNConfig.state instanceof RuleStopState) {
                    if (set.add(epsilonTarget)) {
                        epsilonTarget.reachesIntoOuterContext++;
                        aTNConfigSet.dipsIntoOuterContext = true;
                        i3 = i - 1;
                    }
                } else {
                    if (!(transition instanceof RuleTransition) || i < 0) {
                        i2 = i;
                    } else {
                        i3 = i + 1;
                    }
                    closureCheckingStopState(epsilonTarget, aTNConfigSet, set, z4, z2, i2, z3);
                }
                i2 = i3;
                closureCheckingStopState(epsilonTarget, aTNConfigSet, set, z4, z2, i2, z3);
            }
        }
    }

    public String getRuleName(int i) {
        Parser parser = this.parser;
        return (parser == null || i < 0) ? "<rule " + i + ">" : parser.getRuleNames()[i];
    }

    protected ATNConfig getEpsilonTarget(ATNConfig aTNConfig, Transition transition, boolean z, boolean z2, boolean z3, boolean z4) {
        int serializationType = transition.getSerializationType();
        if (serializationType == 10) {
            return precedenceTransition(aTNConfig, (PrecedencePredicateTransition) transition, z, z2, z3);
        }
        switch (serializationType) {
            case 1:
                return new ATNConfig(aTNConfig, transition.target);
            case 2:
            case 5:
            case 7:
                if (z4 && transition.matches(-1, 0, 1)) {
                    return new ATNConfig(aTNConfig, transition.target);
                }
                return null;
            case 3:
                return ruleTransition(aTNConfig, (RuleTransition) transition);
            case 4:
                return predTransition(aTNConfig, (PredicateTransition) transition, z, z2, z3);
            case 6:
                return actionTransition(aTNConfig, (ActionTransition) transition);
            default:
                return null;
        }
    }

    protected ATNConfig actionTransition(ATNConfig aTNConfig, ActionTransition actionTransition) {
        return new ATNConfig(aTNConfig, actionTransition.target);
    }

    public ATNConfig precedenceTransition(ATNConfig aTNConfig, PrecedencePredicateTransition precedencePredicateTransition, boolean z, boolean z2, boolean z3) {
        if (!z || !z2) {
            return new ATNConfig(aTNConfig, precedencePredicateTransition.target);
        }
        if (z3) {
            int iIndex = this._input.index();
            this._input.seek(this._startIndex);
            boolean zEval = precedencePredicateTransition.getPredicate().eval(this.parser, this._outerContext);
            this._input.seek(iIndex);
            if (zEval) {
                return new ATNConfig(aTNConfig, precedencePredicateTransition.target);
            }
            return null;
        }
        return new ATNConfig(aTNConfig, precedencePredicateTransition.target, SemanticContext.and(aTNConfig.semanticContext, precedencePredicateTransition.getPredicate()));
    }

    protected ATNConfig predTransition(ATNConfig aTNConfig, PredicateTransition predicateTransition, boolean z, boolean z2, boolean z3) {
        if (!z || (predicateTransition.isCtxDependent && !(predicateTransition.isCtxDependent && z2))) {
            return new ATNConfig(aTNConfig, predicateTransition.target);
        }
        if (z3) {
            int iIndex = this._input.index();
            this._input.seek(this._startIndex);
            boolean zEval = predicateTransition.getPredicate().eval(this.parser, this._outerContext);
            this._input.seek(iIndex);
            if (zEval) {
                return new ATNConfig(aTNConfig, predicateTransition.target);
            }
            return null;
        }
        return new ATNConfig(aTNConfig, predicateTransition.target, SemanticContext.and(aTNConfig.semanticContext, predicateTransition.getPredicate()));
    }

    protected ATNConfig ruleTransition(ATNConfig aTNConfig, RuleTransition ruleTransition) {
        return new ATNConfig(aTNConfig, ruleTransition.target, SingletonPredictionContext.create(aTNConfig.context, ruleTransition.followState.stateNumber));
    }

    protected BitSet getConflictingAlts(ATNConfigSet aTNConfigSet) {
        return PredictionMode.getAlts(PredictionMode.getConflictingAltSubsets(aTNConfigSet));
    }

    protected BitSet getConflictingAltsOrUniqueAlt(ATNConfigSet aTNConfigSet) {
        if (aTNConfigSet.uniqueAlt != 0) {
            BitSet bitSet = new BitSet();
            bitSet.set(aTNConfigSet.uniqueAlt);
            return bitSet;
        }
        return aTNConfigSet.conflictingAlts;
    }

    public String getTokenName(int i) {
        if (i == -1) {
            return "EOF";
        }
        Parser parser = this.parser;
        if (parser != null && parser.getTokenNames() != null) {
            String[] tokenNames = this.parser.getTokenNames();
            if (i >= tokenNames.length) {
                System.err.println(i + " ttype out of range: " + Arrays.toString(tokenNames));
                System.err.println(((CommonTokenStream) this.parser.getInputStream()).getTokens());
            } else {
                return tokenNames[i] + "<" + i + ">";
            }
        }
        return String.valueOf(i);
    }

    public String getLookaheadName(TokenStream tokenStream) {
        return getTokenName(tokenStream.LA(1));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    public void dumpDeadEndConfigs(NoViableAltException noViableAltException) {
        String str;
        System.err.println("dead end configs: ");
        for (ATNConfig aTNConfig : noViableAltException.getDeadEndConfigs()) {
            if (aTNConfig.state.getNumberOfTransitions() > 0) {
                Transition transition = aTNConfig.state.transition(0);
                if (transition instanceof AtomTransition) {
                    str = "Atom " + getTokenName(((AtomTransition) transition).label);
                } else if (transition instanceof SetTransition) {
                    SetTransition setTransition = (SetTransition) transition;
                    str = (setTransition instanceof NotSetTransition ? "~" : "") + "Set " + setTransition.set.toString();
                } else {
                    str = "no edges";
                }
            } else {
                str = "no edges";
            }
            System.err.println(aTNConfig.toString(this.parser, true) + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + str);
        }
    }

    protected NoViableAltException noViableAlt(TokenStream tokenStream, ParserRuleContext parserRuleContext, ATNConfigSet aTNConfigSet, int i) {
        return new NoViableAltException(this.parser, tokenStream, tokenStream.get(i), tokenStream.LT(1), aTNConfigSet, parserRuleContext);
    }

    protected static int getUniqueAlt(ATNConfigSet aTNConfigSet) {
        int i = 0;
        for (ATNConfig aTNConfig : aTNConfigSet) {
            if (i == 0) {
                i = aTNConfig.alt;
            } else if (aTNConfig.alt != i) {
                return 0;
            }
        }
        return i;
    }

    protected DFAState addDFAEdge(DFA dfa, DFAState dFAState, int i, DFAState dFAState2) {
        if (dFAState2 == null) {
            return null;
        }
        DFAState dFAStateAddDFAState = addDFAState(dfa, dFAState2);
        if (dFAState == null || i < -1 || i > this.atn.maxTokenType) {
            return dFAStateAddDFAState;
        }
        synchronized (dFAState) {
            if (dFAState.edges == null) {
                dFAState.edges = new DFAState[this.atn.maxTokenType + 2];
            }
            dFAState.edges[i + 1] = dFAStateAddDFAState;
        }
        return dFAStateAddDFAState;
    }

    protected DFAState addDFAState(DFA dfa, DFAState dFAState) {
        if (dFAState == ERROR) {
            return dFAState;
        }
        synchronized (dfa.states) {
            DFAState dFAState2 = dfa.states.get(dFAState);
            if (dFAState2 != null) {
                return dFAState2;
            }
            dFAState.stateNumber = dfa.states.size();
            if (!dFAState.configs.isReadonly()) {
                dFAState.configs.optimizeConfigs(this);
                dFAState.configs.setReadonly(true);
            }
            dfa.states.put(dFAState, dFAState);
            return dFAState;
        }
    }

    protected void reportAttemptingFullContext(DFA dfa, BitSet bitSet, ATNConfigSet aTNConfigSet, int i, int i2) {
        Parser parser = this.parser;
        if (parser != null) {
            parser.getErrorListenerDispatch().reportAttemptingFullContext(this.parser, dfa, i, i2, bitSet, aTNConfigSet);
        }
    }

    protected void reportContextSensitivity(DFA dfa, int i, ATNConfigSet aTNConfigSet, int i2, int i3) {
        Parser parser = this.parser;
        if (parser != null) {
            parser.getErrorListenerDispatch().reportContextSensitivity(this.parser, dfa, i2, i3, i, aTNConfigSet);
        }
    }

    protected void reportAmbiguity(DFA dfa, DFAState dFAState, int i, int i2, boolean z, BitSet bitSet, ATNConfigSet aTNConfigSet) {
        Parser parser = this.parser;
        if (parser != null) {
            parser.getErrorListenerDispatch().reportAmbiguity(this.parser, dfa, i, i2, z, bitSet, aTNConfigSet);
        }
    }

    public final void setPredictionMode(PredictionMode predictionMode) {
        this.mode = predictionMode;
    }

    public final PredictionMode getPredictionMode() {
        return this.mode;
    }
}
