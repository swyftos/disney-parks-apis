package org.antlr.v4.runtime.atn;

import java.io.InvalidClassException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.antlr.v4.runtime.misc.IntervalSet;
import org.antlr.v4.runtime.misc.Pair;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class ATNDeserializer {
    private static final UUID ADDED_LEXER_ACTIONS;
    private static final UUID ADDED_PRECEDENCE_TRANSITIONS;
    private static final UUID BASE_SERIALIZED_UUID;
    public static final UUID SERIALIZED_UUID;
    public static final int SERIALIZED_VERSION = 3;
    private static final List<UUID> SUPPORTED_UUIDS;
    private final ATNDeserializationOptions deserializationOptions;

    protected static int toInt(char c) {
        return c;
    }

    static {
        UUID uuidFromString = UUID.fromString("33761B2D-78BB-4A43-8B0B-4F5BEE8AACF3");
        BASE_SERIALIZED_UUID = uuidFromString;
        UUID uuidFromString2 = UUID.fromString("1DA0C57D-6C06-438A-9B27-10BCB3CE0F61");
        ADDED_PRECEDENCE_TRANSITIONS = uuidFromString2;
        UUID uuidFromString3 = UUID.fromString("AADB8D7E-AEEF-4415-AD2B-8204D6CF042E");
        ADDED_LEXER_ACTIONS = uuidFromString3;
        ArrayList arrayList = new ArrayList();
        SUPPORTED_UUIDS = arrayList;
        arrayList.add(uuidFromString);
        arrayList.add(uuidFromString2);
        arrayList.add(uuidFromString3);
        SERIALIZED_UUID = uuidFromString3;
    }

    public ATNDeserializer() {
        this(ATNDeserializationOptions.getDefaultOptions());
    }

    public ATNDeserializer(ATNDeserializationOptions aTNDeserializationOptions) {
        this.deserializationOptions = aTNDeserializationOptions == null ? ATNDeserializationOptions.getDefaultOptions() : aTNDeserializationOptions;
    }

    protected boolean isFeatureSupported(UUID uuid, UUID uuid2) {
        List<UUID> list = SUPPORTED_UUIDS;
        int iIndexOf = list.indexOf(uuid);
        return iIndexOf >= 0 && list.indexOf(uuid2) >= iIndexOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ATN deserialize(char[] cArr) {
        ATNState next;
        Transition transition;
        int i;
        char[] cArr2 = (char[]) cArr.clone();
        for (int i2 = 1; i2 < cArr2.length; i2++) {
            cArr2[i2] = (char) (cArr2[i2] - 2);
        }
        int i3 = toInt(cArr2[0]);
        int i4 = SERIALIZED_VERSION;
        if (i3 != i4) {
            throw new UnsupportedOperationException(new InvalidClassException(ATN.class.getName(), String.format(Locale.getDefault(), "Could not deserialize ATN with version %d (expected %d).", Integer.valueOf(i3), Integer.valueOf(i4))));
        }
        UUID uuid = toUUID(cArr2, 1);
        if (!SUPPORTED_UUIDS.contains(uuid)) {
            throw new UnsupportedOperationException(new InvalidClassException(ATN.class.getName(), String.format(Locale.getDefault(), "Could not deserialize ATN with UUID %s (expected %s or a legacy UUID).", uuid, SERIALIZED_UUID)));
        }
        boolean zIsFeatureSupported = isFeatureSupported(ADDED_PRECEDENCE_TRANSITIONS, uuid);
        boolean zIsFeatureSupported2 = isFeatureSupported(ADDED_LEXER_ACTIONS, uuid);
        ATN atn = new ATN(ATNType.values()[toInt(cArr2[9])], toInt(cArr2[10]));
        ArrayList<Pair> arrayList = new ArrayList();
        ArrayList<Pair> arrayList2 = new ArrayList();
        int i5 = toInt(cArr2[11]);
        int i6 = 12;
        for (int i7 = 0; i7 < i5; i7++) {
            int i8 = i6 + 1;
            int i9 = toInt(cArr2[i6]);
            if (i9 == 0) {
                atn.addState(null);
                i6 = i8;
            } else {
                int i10 = i6 + 2;
                int i11 = toInt(cArr2[i8]);
                if (i11 == 65535) {
                    i11 = -1;
                }
                ATNState aTNStateStateFactory = stateFactory(i9, i11);
                if (i9 == 12) {
                    i = i6 + 3;
                    arrayList.add(new Pair((LoopEndState) aTNStateStateFactory, Integer.valueOf(toInt(cArr2[i10]))));
                } else {
                    if (aTNStateStateFactory instanceof BlockStartState) {
                        i = i6 + 3;
                        arrayList2.add(new Pair((BlockStartState) aTNStateStateFactory, Integer.valueOf(toInt(cArr2[i10]))));
                    }
                    atn.addState(aTNStateStateFactory);
                    i6 = i10;
                }
                i10 = i;
                atn.addState(aTNStateStateFactory);
                i6 = i10;
            }
        }
        for (Pair pair : arrayList) {
            ((LoopEndState) pair.a).loopBackState = atn.states.get(((Integer) pair.b).intValue());
        }
        for (Pair pair2 : arrayList2) {
            ((BlockStartState) pair2.a).endState = (BlockEndState) atn.states.get(((Integer) pair2.b).intValue());
        }
        int i12 = toInt(cArr2[i6]);
        int i13 = i6 + 1;
        int i14 = 0;
        while (i14 < i12) {
            ((DecisionState) atn.states.get(toInt(cArr2[i13]))).nonGreedy = true;
            i14++;
            i13++;
        }
        if (zIsFeatureSupported) {
            int i15 = toInt(cArr2[i13]);
            i13++;
            int i16 = 0;
            while (i16 < i15) {
                ((RuleStartState) atn.states.get(toInt(cArr2[i13]))).isPrecedenceRule = true;
                i16++;
                i13++;
            }
        }
        int i17 = i13 + 1;
        int i18 = toInt(cArr2[i13]);
        if (atn.grammarType == ATNType.LEXER) {
            atn.ruleToTokenType = new int[i18];
        }
        atn.ruleToStartState = new RuleStartState[i18];
        int i19 = i17;
        for (int i20 = 0; i20 < i18; i20++) {
            int i21 = i19 + 1;
            atn.ruleToStartState[i20] = (RuleStartState) atn.states.get(toInt(cArr2[i19]));
            if (atn.grammarType == ATNType.LEXER) {
                int i22 = i19 + 2;
                int i23 = toInt(cArr2[i21]);
                if (i23 == 65535) {
                    i23 = -1;
                }
                atn.ruleToTokenType[i20] = i23;
                if (isFeatureSupported(ADDED_LEXER_ACTIONS, uuid)) {
                    i19 = i22;
                } else {
                    i19 += 3;
                    toInt(cArr2[i22]);
                }
            } else {
                i19 = i21;
            }
        }
        atn.ruleToStopState = new RuleStopState[i18];
        for (ATNState aTNState : atn.states) {
            if (aTNState instanceof RuleStopState) {
                RuleStopState ruleStopState = (RuleStopState) aTNState;
                atn.ruleToStopState[aTNState.ruleIndex] = ruleStopState;
                atn.ruleToStartState[aTNState.ruleIndex].stopState = ruleStopState;
            }
        }
        int i24 = toInt(cArr2[i19]);
        int i25 = i19 + 1;
        int i26 = 0;
        while (i26 < i24) {
            atn.modeToStartState.add((TokensStartState) atn.states.get(toInt(cArr2[i25])));
            i26++;
            i25++;
        }
        List<IntervalSet> arrayList3 = new ArrayList<>();
        int i27 = toInt(cArr2[i25]);
        int i28 = i25 + 1;
        int i29 = 0;
        while (i29 < i27) {
            int i30 = toInt(cArr2[i28]);
            int i31 = i28 + 1;
            IntervalSet intervalSet = new IntervalSet(new int[0]);
            arrayList3.add(intervalSet);
            int i32 = i28 + 2;
            if (toInt(cArr2[i31]) != 0) {
                intervalSet.add(-1);
            }
            int i33 = i32;
            for (int i34 = 0; i34 < i30; i34++) {
                intervalSet.add(toInt(cArr2[i33]), toInt(cArr2[i33 + 1]));
                i33 += 2;
            }
            i29++;
            i28 = i33;
        }
        int i35 = toInt(cArr2[i28]);
        int i36 = i28 + 1;
        int i37 = 0;
        while (i37 < i35) {
            int i38 = toInt(cArr2[i36]);
            ATN atn2 = atn;
            atn2.states.get(i38).addTransition(edgeFactory(atn2, toInt(cArr2[i36 + 2]), i38, toInt(cArr2[i36 + 1]), toInt(cArr2[i36 + 3]), toInt(cArr2[i36 + 4]), toInt(cArr2[i36 + 5]), arrayList3));
            i36 += 6;
            i37++;
            atn = atn2;
        }
        ATN atn3 = atn;
        for (ATNState aTNState2 : atn3.states) {
            for (int i39 = 0; i39 < aTNState2.getNumberOfTransitions(); i39++) {
                Transition transition2 = aTNState2.transition(i39);
                if (transition2 instanceof RuleTransition) {
                    RuleTransition ruleTransition = (RuleTransition) transition2;
                    atn3.ruleToStopState[ruleTransition.target.ruleIndex].addTransition(new EpsilonTransition(ruleTransition.followState));
                }
            }
        }
        for (ATNState aTNState3 : atn3.states) {
            if (aTNState3 instanceof BlockStartState) {
                BlockStartState blockStartState = (BlockStartState) aTNState3;
                if (blockStartState.endState == null) {
                    throw new IllegalStateException();
                }
                if (blockStartState.endState.startState != null) {
                    throw new IllegalStateException();
                }
                blockStartState.endState.startState = blockStartState;
            }
            if (aTNState3 instanceof PlusLoopbackState) {
                PlusLoopbackState plusLoopbackState = (PlusLoopbackState) aTNState3;
                for (int i40 = 0; i40 < plusLoopbackState.getNumberOfTransitions(); i40++) {
                    ATNState aTNState4 = plusLoopbackState.transition(i40).target;
                    if (aTNState4 instanceof PlusBlockStartState) {
                        ((PlusBlockStartState) aTNState4).loopBackState = plusLoopbackState;
                    }
                }
            } else if (aTNState3 instanceof StarLoopbackState) {
                StarLoopbackState starLoopbackState = (StarLoopbackState) aTNState3;
                for (int i41 = 0; i41 < starLoopbackState.getNumberOfTransitions(); i41++) {
                    ATNState aTNState5 = starLoopbackState.transition(i41).target;
                    if (aTNState5 instanceof StarLoopEntryState) {
                        ((StarLoopEntryState) aTNState5).loopBackState = starLoopbackState;
                    }
                }
            }
        }
        int i42 = i36 + 1;
        int i43 = toInt(cArr2[i36]);
        int i44 = 1;
        while (i44 <= i43) {
            int i45 = i42 + 1;
            DecisionState decisionState = (DecisionState) atn3.states.get(toInt(cArr2[i42]));
            atn3.decisionToState.add(decisionState);
            decisionState.decision = i44 - 1;
            i44++;
            i42 = i45;
        }
        if (atn3.grammarType == ATNType.LEXER) {
            if (zIsFeatureSupported2) {
                int i46 = i42 + 1;
                atn3.lexerActions = new LexerAction[toInt(cArr2[i42])];
                for (int i47 = 0; i47 < atn3.lexerActions.length; i47++) {
                    LexerActionType lexerActionType = LexerActionType.values()[toInt(cArr2[i46])];
                    int i48 = i46 + 2;
                    int i49 = toInt(cArr2[i46 + 1]);
                    if (i49 == 65535) {
                        i49 = -1;
                    }
                    i46 += 3;
                    int i50 = toInt(cArr2[i48]);
                    if (i50 == 65535) {
                        i50 = -1;
                    }
                    atn3.lexerActions[i47] = lexerActionFactory(lexerActionType, i49, i50);
                }
            } else {
                ArrayList arrayList4 = new ArrayList();
                for (ATNState aTNState6 : atn3.states) {
                    for (int i51 = 0; i51 < aTNState6.getNumberOfTransitions(); i51++) {
                        Transition transition3 = aTNState6.transition(i51);
                        if (transition3 instanceof ActionTransition) {
                            ActionTransition actionTransition = (ActionTransition) transition3;
                            int i52 = actionTransition.ruleIndex;
                            LexerCustomAction lexerCustomAction = new LexerCustomAction(i52, actionTransition.actionIndex);
                            aTNState6.setTransition(i51, new ActionTransition(transition3.target, i52, arrayList4.size(), false));
                            arrayList4.add(lexerCustomAction);
                        }
                    }
                }
                atn3.lexerActions = (LexerAction[]) arrayList4.toArray(new LexerAction[arrayList4.size()]);
            }
        }
        markPrecedenceDecisions(atn3);
        if (this.deserializationOptions.isVerifyATN()) {
            verifyATN(atn3);
        }
        if (this.deserializationOptions.isGenerateRuleBypassTransitions() && atn3.grammarType == ATNType.PARSER) {
            atn3.ruleToTokenType = new int[atn3.ruleToStartState.length];
            for (int i53 = 0; i53 < atn3.ruleToStartState.length; i53++) {
                atn3.ruleToTokenType[i53] = atn3.maxTokenType + i53 + 1;
            }
            for (int i54 = 0; i54 < atn3.ruleToStartState.length; i54++) {
                BasicBlockStartState basicBlockStartState = new BasicBlockStartState();
                basicBlockStartState.ruleIndex = i54;
                atn3.addState(basicBlockStartState);
                BlockEndState blockEndState = new BlockEndState();
                blockEndState.ruleIndex = i54;
                atn3.addState(blockEndState);
                basicBlockStartState.endState = blockEndState;
                atn3.defineDecisionState(basicBlockStartState);
                blockEndState.startState = basicBlockStartState;
                if (atn3.ruleToStartState[i54].isPrecedenceRule) {
                    Iterator<ATNState> it = atn3.states.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (next.ruleIndex == i54 && (next instanceof StarLoopEntryState)) {
                            ATNState aTNState7 = next.transition(next.getNumberOfTransitions() - 1).target;
                            if ((aTNState7 instanceof LoopEndState) && aTNState7.epsilonOnlyTransitions && (aTNState7.transition(0).target instanceof RuleStopState)) {
                                break;
                            }
                        }
                    }
                    if (next == null) {
                        throw new UnsupportedOperationException("Couldn't identify final state of the precedence rule prefix section.");
                    }
                    transition = ((StarLoopEntryState) next).loopBackState.transition(0);
                } else {
                    next = atn3.ruleToStopState[i54];
                    transition = null;
                }
                Iterator<ATNState> it2 = atn3.states.iterator();
                while (it2.hasNext()) {
                    for (Transition transition4 : it2.next().transitions) {
                        if (transition4 != transition && transition4.target == next) {
                            transition4.target = blockEndState;
                        }
                    }
                }
                while (atn3.ruleToStartState[i54].getNumberOfTransitions() > 0) {
                    basicBlockStartState.addTransition(atn3.ruleToStartState[i54].removeTransition(atn3.ruleToStartState[i54].getNumberOfTransitions() - 1));
                }
                atn3.ruleToStartState[i54].addTransition(new EpsilonTransition(basicBlockStartState));
                blockEndState.addTransition(new EpsilonTransition(next));
                ATNState basicState = new BasicState();
                atn3.addState(basicState);
                basicState.addTransition(new AtomTransition(blockEndState, atn3.ruleToTokenType[i54]));
                basicBlockStartState.addTransition(new EpsilonTransition(basicState));
            }
            if (this.deserializationOptions.isVerifyATN()) {
                verifyATN(atn3);
            }
        }
        return atn3;
    }

    protected void markPrecedenceDecisions(ATN atn) {
        for (ATNState aTNState : atn.states) {
            if ((aTNState instanceof StarLoopEntryState) && atn.ruleToStartState[aTNState.ruleIndex].isPrecedenceRule) {
                ATNState aTNState2 = aTNState.transition(aTNState.getNumberOfTransitions() - 1).target;
                if ((aTNState2 instanceof LoopEndState) && aTNState2.epsilonOnlyTransitions && (aTNState2.transition(0).target instanceof RuleStopState)) {
                    ((StarLoopEntryState) aTNState).precedenceRuleDecision = true;
                }
            }
        }
    }

    protected void verifyATN(ATN atn) {
        for (ATNState aTNState : atn.states) {
            if (aTNState != null) {
                checkCondition(aTNState.onlyHasEpsilonTransitions() || aTNState.getNumberOfTransitions() <= 1);
                if (aTNState instanceof PlusBlockStartState) {
                    checkCondition(((PlusBlockStartState) aTNState).loopBackState != null);
                }
                if (aTNState instanceof StarLoopEntryState) {
                    StarLoopEntryState starLoopEntryState = (StarLoopEntryState) aTNState;
                    checkCondition(starLoopEntryState.loopBackState != null);
                    checkCondition(starLoopEntryState.getNumberOfTransitions() == 2);
                    if (starLoopEntryState.transition(0).target instanceof StarBlockStartState) {
                        checkCondition(starLoopEntryState.transition(1).target instanceof LoopEndState);
                        checkCondition(!starLoopEntryState.nonGreedy);
                    } else if (starLoopEntryState.transition(0).target instanceof LoopEndState) {
                        checkCondition(starLoopEntryState.transition(1).target instanceof StarBlockStartState);
                        checkCondition(starLoopEntryState.nonGreedy);
                    } else {
                        throw new IllegalStateException();
                    }
                }
                if (aTNState instanceof StarLoopbackState) {
                    checkCondition(aTNState.getNumberOfTransitions() == 1);
                    checkCondition(aTNState.transition(0).target instanceof StarLoopEntryState);
                }
                if (aTNState instanceof LoopEndState) {
                    checkCondition(((LoopEndState) aTNState).loopBackState != null);
                }
                if (aTNState instanceof RuleStartState) {
                    checkCondition(((RuleStartState) aTNState).stopState != null);
                }
                if (aTNState instanceof BlockStartState) {
                    checkCondition(((BlockStartState) aTNState).endState != null);
                }
                if (aTNState instanceof BlockEndState) {
                    checkCondition(((BlockEndState) aTNState).startState != null);
                }
                if (aTNState instanceof DecisionState) {
                    DecisionState decisionState = (DecisionState) aTNState;
                    checkCondition(decisionState.getNumberOfTransitions() <= 1 || decisionState.decision >= 0);
                } else {
                    checkCondition(aTNState.getNumberOfTransitions() <= 1 || (aTNState instanceof RuleStopState));
                }
            }
        }
    }

    protected void checkCondition(boolean z) {
        checkCondition(z, null);
    }

    protected void checkCondition(boolean z, String str) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    protected static int toInt32(char[] cArr, int i) {
        return (cArr[i + 1] << 16) | cArr[i];
    }

    protected static long toLong(char[] cArr, int i) {
        return (((long) toInt32(cArr, i + 2)) << 32) | (((long) toInt32(cArr, i)) & BodyPartID.bodyIdMax);
    }

    protected static UUID toUUID(char[] cArr, int i) {
        return new UUID(toLong(cArr, i + 4), toLong(cArr, i));
    }

    protected Transition edgeFactory(ATN atn, int i, int i2, int i3, int i4, int i5, int i6, List<IntervalSet> list) {
        ATNState aTNState = atn.states.get(i3);
        switch (i) {
            case 1:
                return new EpsilonTransition(aTNState);
            case 2:
                if (i6 != 0) {
                    return new RangeTransition(aTNState, -1, i5);
                }
                return new RangeTransition(aTNState, i4, i5);
            case 3:
                return new RuleTransition((RuleStartState) atn.states.get(i4), i5, i6, aTNState);
            case 4:
                return new PredicateTransition(aTNState, i4, i5, i6 != 0);
            case 5:
                if (i6 != 0) {
                    return new AtomTransition(aTNState, -1);
                }
                return new AtomTransition(aTNState, i4);
            case 6:
                return new ActionTransition(aTNState, i4, i5, i6 != 0);
            case 7:
                return new SetTransition(aTNState, list.get(i4));
            case 8:
                return new NotSetTransition(aTNState, list.get(i4));
            case 9:
                return new WildcardTransition(aTNState);
            case 10:
                return new PrecedencePredicateTransition(aTNState, i4);
            default:
                throw new IllegalArgumentException("The specified transition type is not valid.");
        }
    }

    protected ATNState stateFactory(int i, int i2) {
        ATNState basicState;
        switch (i) {
            case 0:
                return null;
            case 1:
                basicState = new BasicState();
                break;
            case 2:
                basicState = new RuleStartState();
                break;
            case 3:
                basicState = new BasicBlockStartState();
                break;
            case 4:
                basicState = new PlusBlockStartState();
                break;
            case 5:
                basicState = new StarBlockStartState();
                break;
            case 6:
                basicState = new TokensStartState();
                break;
            case 7:
                basicState = new RuleStopState();
                break;
            case 8:
                basicState = new BlockEndState();
                break;
            case 9:
                basicState = new StarLoopbackState();
                break;
            case 10:
                basicState = new StarLoopEntryState();
                break;
            case 11:
                basicState = new PlusLoopbackState();
                break;
            case 12:
                basicState = new LoopEndState();
                break;
            default:
                throw new IllegalArgumentException(String.format(Locale.getDefault(), "The specified state type %d is not valid.", Integer.valueOf(i)));
        }
        basicState.ruleIndex = i2;
        return basicState;
    }

    /* JADX INFO: renamed from: org.antlr.v4.runtime.atn.ATNDeserializer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType;

        static {
            int[] iArr = new int[LexerActionType.values().length];
            $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType = iArr;
            try {
                iArr[LexerActionType.CHANNEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[LexerActionType.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[LexerActionType.MODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[LexerActionType.MORE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[LexerActionType.POP_MODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[LexerActionType.PUSH_MODE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[LexerActionType.SKIP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[LexerActionType.TYPE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    protected LexerAction lexerActionFactory(LexerActionType lexerActionType, int i, int i2) {
        switch (AnonymousClass1.$SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[lexerActionType.ordinal()]) {
            case 1:
                return new LexerChannelAction(i);
            case 2:
                return new LexerCustomAction(i, i2);
            case 3:
                return new LexerModeAction(i);
            case 4:
                return LexerMoreAction.INSTANCE;
            case 5:
                return LexerPopModeAction.INSTANCE;
            case 6:
                return new LexerPushModeAction(i);
            case 7:
                return LexerSkipAction.INSTANCE;
            case 8:
                return new LexerTypeAction(i);
            default:
                throw new IllegalArgumentException(String.format(Locale.getDefault(), "The specified lexer action type %d is not valid.", lexerActionType));
        }
    }
}
