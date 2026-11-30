package org.antlr.v4.runtime.atn;

import java.io.InvalidClassException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import okhttp3.internal.http2.Settings;
import org.antlr.v4.runtime.misc.IntegerList;
import org.antlr.v4.runtime.misc.Interval;
import org.antlr.v4.runtime.misc.IntervalSet;
import org.antlr.v4.runtime.misc.Utils;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class ATNSerializer {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public ATN atn;
    private List<String> tokenNames;

    public ATNSerializer(ATN atn) {
        this.atn = atn;
    }

    public ATNSerializer(ATN atn, List<String> list) {
        this.atn = atn;
        this.tokenNames = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [org.antlr.v4.runtime.atn.ATNSerializer] */
    /* JADX WARN: Type inference failed for: r1v0, types: [org.antlr.v4.runtime.misc.IntegerList] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v74 */
    /* JADX WARN: Type inference failed for: r6v75 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14, types: [int] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v6 */
    public IntegerList serialize() {
        int i;
        int i2;
        int i3;
        int iIntValue;
        int i4;
        ?? r9;
        int i5;
        ?? r6;
        int i6;
        ?? integerList = new IntegerList();
        integerList.add(ATNDeserializer.SERIALIZED_VERSION);
        serializeUUID(integerList, ATNDeserializer.SERIALIZED_UUID);
        integerList.add(this.atn.grammarType.ordinal());
        integerList.add(this.atn.maxTokenType);
        HashMap map = new HashMap();
        ArrayList<IntervalSet> arrayList = new ArrayList();
        IntegerList integerList2 = new IntegerList();
        IntegerList integerList3 = new IntegerList();
        integerList.add(this.atn.states.size());
        Iterator<ATNState> it = this.atn.states.iterator();
        int numberOfTransitions = 0;
        while (true) {
            i = 7;
            if (!it.hasNext()) {
                break;
            }
            ATNState next = it.next();
            if (next == null) {
                integerList.add(0);
            } else {
                int stateType = next.getStateType();
                if ((next instanceof DecisionState) && ((DecisionState) next).nonGreedy) {
                    integerList2.add(next.stateNumber);
                }
                if ((next instanceof RuleStartState) && ((RuleStartState) next).isPrecedenceRule) {
                    integerList3.add(next.stateNumber);
                }
                integerList.add(stateType);
                if (next.ruleIndex == -1) {
                    integerList.add(Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                } else {
                    integerList.add(next.ruleIndex);
                }
                if (next.getStateType() == 12) {
                    integerList.add(((LoopEndState) next).loopBackState.stateNumber);
                } else if (next instanceof BlockStartState) {
                    integerList.add(((BlockStartState) next).endState.stateNumber);
                }
                if (next.getStateType() != 7) {
                    numberOfTransitions += next.getNumberOfTransitions();
                }
                for (int i7 = 0; i7 < next.getNumberOfTransitions(); i7++) {
                    Transition transition = next.transition(i7);
                    int iIntValue2 = Transition.serializationTypes.get(transition.getClass()).intValue();
                    if (iIntValue2 == 7 || iIntValue2 == 8) {
                        SetTransition setTransition = (SetTransition) transition;
                        if (!map.containsKey(setTransition.set)) {
                            arrayList.add(setTransition.set);
                            map.put(setTransition.set, Integer.valueOf(arrayList.size() - 1));
                        }
                    }
                }
            }
        }
        integerList.add(integerList2.size());
        for (int i8 = 0; i8 < integerList2.size(); i8++) {
            integerList.add(integerList2.get(i8));
        }
        integerList.add(integerList3.size());
        for (int i9 = 0; i9 < integerList3.size(); i9++) {
            integerList.add(integerList3.get(i9));
        }
        int length = this.atn.ruleToStartState.length;
        integerList.add(length);
        for (int i10 = 0; i10 < length; i10++) {
            integerList.add(this.atn.ruleToStartState[i10].stateNumber);
            if (this.atn.grammarType == ATNType.LEXER) {
                if (this.atn.ruleToTokenType[i10] == -1) {
                    integerList.add(Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                } else {
                    integerList.add(this.atn.ruleToTokenType[i10]);
                }
            }
        }
        int size = this.atn.modeToStartState.size();
        integerList.add(size);
        if (size > 0) {
            Iterator<TokensStartState> it2 = this.atn.modeToStartState.iterator();
            while (it2.hasNext()) {
                integerList.add(it2.next().stateNumber);
            }
        }
        integerList.add(arrayList.size());
        for (IntervalSet intervalSet : arrayList) {
            boolean zContains = intervalSet.contains(-1);
            if (zContains && intervalSet.getIntervals().get(0).b == -1) {
                integerList.add(intervalSet.getIntervals().size() - 1);
            } else {
                integerList.add(intervalSet.getIntervals().size());
            }
            integerList.add(zContains ? 1 : 0);
            for (Interval interval : intervalSet.getIntervals()) {
                if (interval.a == -1) {
                    if (interval.b != -1) {
                        integerList.add(0);
                    }
                } else {
                    integerList.add(interval.a);
                }
                integerList.add(interval.b);
            }
        }
        integerList.add(numberOfTransitions);
        for (ATNState aTNState : this.atn.states) {
            if (aTNState != null && aTNState.getStateType() != i) {
                int i11 = 0;
                while (i11 < aTNState.getNumberOfTransitions()) {
                    Transition transition2 = aTNState.transition(i11);
                    if (this.atn.states.get(transition2.target.stateNumber) == null) {
                        throw new IllegalStateException("Cannot serialize a transition to a removed state.");
                    }
                    int i12 = aTNState.stateNumber;
                    int i13 = transition2.target.stateNumber;
                    int iIntValue3 = Transition.serializationTypes.get(transition2.getClass()).intValue();
                    switch (iIntValue3) {
                        case 2:
                            RangeTransition rangeTransition = (RangeTransition) transition2;
                            int i14 = rangeTransition.from;
                            i3 = rangeTransition.to;
                            if (i14 == -1) {
                                iIntValue = 0;
                                i4 = i13;
                                r9 = 1;
                            } else {
                                iIntValue = i14;
                                i4 = i13;
                                r9 = 0;
                            }
                            break;
                        case 3:
                            RuleTransition ruleTransition = (RuleTransition) transition2;
                            i13 = ruleTransition.followState.stateNumber;
                            i5 = ruleTransition.target.stateNumber;
                            i3 = ruleTransition.ruleIndex;
                            r6 = ruleTransition.precedence;
                            i6 = i13;
                            r9 = r6;
                            iIntValue = i5;
                            i4 = i6;
                            break;
                        case 4:
                            PredicateTransition predicateTransition = (PredicateTransition) transition2;
                            i5 = predicateTransition.ruleIndex;
                            i3 = predicateTransition.predIndex;
                            r6 = predicateTransition.isCtxDependent;
                            i6 = i13;
                            r9 = r6;
                            iIntValue = i5;
                            i4 = i6;
                            break;
                        case 5:
                            iIntValue = ((AtomTransition) transition2).label;
                            if (iIntValue == -1) {
                                iIntValue = 0;
                                i3 = 0;
                                i4 = i13;
                                r9 = 1;
                            }
                            i3 = 0;
                            i4 = i13;
                            r9 = i3;
                            break;
                        case 6:
                            ActionTransition actionTransition = (ActionTransition) transition2;
                            int i15 = actionTransition.ruleIndex;
                            int i16 = actionTransition.actionIndex;
                            if (i16 == -1) {
                                i16 = 65535;
                            }
                            i6 = i13;
                            r9 = actionTransition.isCtxDependent;
                            iIntValue = i15;
                            i3 = i16;
                            i4 = i6;
                            break;
                        case 7:
                            iIntValue = ((Integer) map.get(((SetTransition) transition2).set)).intValue();
                            i3 = 0;
                            i4 = i13;
                            r9 = i3;
                            break;
                        case 8:
                            iIntValue = ((Integer) map.get(((SetTransition) transition2).set)).intValue();
                            i3 = 0;
                            i4 = i13;
                            r9 = i3;
                            break;
                        case 9:
                        default:
                            iIntValue = 0;
                            i3 = 0;
                            i4 = i13;
                            r9 = i3;
                            break;
                        case 10:
                            iIntValue = ((PrecedencePredicateTransition) transition2).precedence;
                            i3 = 0;
                            i4 = i13;
                            r9 = i3;
                            break;
                    }
                    integerList.add(i12);
                    integerList.add(i4);
                    integerList.add(iIntValue3);
                    integerList.add(iIntValue);
                    integerList.add(i3);
                    integerList.add(r9);
                    i11++;
                    i = 7;
                }
            }
        }
        integerList.add(this.atn.decisionToState.size());
        Iterator<DecisionState> it3 = this.atn.decisionToState.iterator();
        while (it3.hasNext()) {
            integerList.add(it3.next().stateNumber);
        }
        if (this.atn.grammarType == ATNType.LEXER) {
            integerList.add(this.atn.lexerActions.length);
            for (LexerAction lexerAction : this.atn.lexerActions) {
                integerList.add(lexerAction.getActionType().ordinal());
                switch (AnonymousClass1.$SwitchMap$org$antlr$v4$runtime$atn$LexerActionType[lexerAction.getActionType().ordinal()]) {
                    case 1:
                        int channel = ((LexerChannelAction) lexerAction).getChannel();
                        if (channel == -1) {
                            channel = 65535;
                        }
                        integerList.add(channel);
                        integerList.add(0);
                        break;
                    case 2:
                        LexerCustomAction lexerCustomAction = (LexerCustomAction) lexerAction;
                        int ruleIndex = lexerCustomAction.getRuleIndex();
                        int actionIndex = lexerCustomAction.getActionIndex();
                        if (ruleIndex == -1) {
                            ruleIndex = 65535;
                        }
                        integerList.add(ruleIndex);
                        if (actionIndex == -1) {
                            actionIndex = 65535;
                        }
                        integerList.add(actionIndex);
                        break;
                    case 3:
                        int mode = ((LexerModeAction) lexerAction).getMode();
                        if (mode == -1) {
                            mode = 65535;
                        }
                        integerList.add(mode);
                        integerList.add(0);
                        break;
                    case 4:
                        integerList.add(0);
                        integerList.add(0);
                        break;
                    case 5:
                        integerList.add(0);
                        integerList.add(0);
                        break;
                    case 6:
                        int mode2 = ((LexerPushModeAction) lexerAction).getMode();
                        if (mode2 == -1) {
                            mode2 = 65535;
                        }
                        integerList.add(mode2);
                        integerList.add(0);
                        break;
                    case 7:
                        integerList.add(0);
                        integerList.add(0);
                        break;
                    case 8:
                        int type = ((LexerTypeAction) lexerAction).getType();
                        if (type == -1) {
                            type = 65535;
                        }
                        integerList.add(type);
                        integerList.add(0);
                        break;
                    default:
                        throw new IllegalArgumentException(String.format(Locale.getDefault(), "The specified lexer action type %s is not valid.", lexerAction.getActionType()));
                }
            }
        }
        for (i2 = 1; i2 < integerList.size(); i2++) {
            if (integerList.get(i2) < 0 || integerList.get(i2) > 65535) {
                throw new UnsupportedOperationException("Serialized ATN data element out of range.");
            }
            integerList.set(i2, (integerList.get(i2) + 2) & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
        }
        return integerList;
    }

    /* JADX INFO: renamed from: org.antlr.v4.runtime.atn.ATNSerializer$1, reason: invalid class name */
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

    public String decode(char[] cArr) {
        char c;
        int i;
        String str;
        char[] cArr2 = (char[]) cArr.clone();
        for (int i2 = 1; i2 < cArr2.length; i2++) {
            cArr2[i2] = (char) (cArr2[i2] - 2);
        }
        StringBuilder sb = new StringBuilder();
        int i3 = ATNDeserializer.toInt(cArr2[0]);
        if (i3 != ATNDeserializer.SERIALIZED_VERSION) {
            throw new UnsupportedOperationException(new InvalidClassException(ATN.class.getName(), String.format("Could not deserialize ATN with version %d (expected %d).", Integer.valueOf(i3), Integer.valueOf(ATNDeserializer.SERIALIZED_VERSION))));
        }
        UUID uuid = ATNDeserializer.toUUID(cArr2, 1);
        if (!uuid.equals(ATNDeserializer.SERIALIZED_UUID)) {
            throw new UnsupportedOperationException(new InvalidClassException(ATN.class.getName(), String.format(Locale.getDefault(), "Could not deserialize ATN with UUID %s (expected %s).", uuid, ATNDeserializer.SERIALIZED_UUID)));
        }
        sb.append("max type ").append(ATNDeserializer.toInt(cArr2[10])).append("\n");
        int i4 = ATNDeserializer.toInt(cArr2[11]);
        int i5 = 0;
        int i6 = 12;
        while (true) {
            c = 3;
            if (i5 >= i4) {
                break;
            }
            int i7 = i6 + 1;
            int i8 = ATNDeserializer.toInt(cArr2[i6]);
            if (i8 == 0) {
                i6 = i7;
            } else {
                int i9 = i6 + 2;
                int i10 = ATNDeserializer.toInt(cArr2[i7]);
                int i11 = i10 != 65535 ? i10 : -1;
                if (i8 != 12) {
                    if (i8 != 4 && i8 != 5 && i8 != 3) {
                        str = "";
                    } else {
                        i = i6 + 3;
                        str = StringUtils.SPACE + ATNDeserializer.toInt(cArr2[i9]);
                    }
                    sb.append(i5).append(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER).append(ATNState.serializationNames.get(i8)).append(StringUtils.SPACE).append(i11).append(str).append("\n");
                    i6 = i9;
                } else {
                    i = i6 + 3;
                    str = StringUtils.SPACE + ATNDeserializer.toInt(cArr2[i9]);
                }
                i9 = i;
                sb.append(i5).append(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER).append(ATNState.serializationNames.get(i8)).append(StringUtils.SPACE).append(i11).append(str).append("\n");
                i6 = i9;
            }
            i5++;
        }
        int i12 = i6 + 1;
        int i13 = ATNDeserializer.toInt(cArr2[i6]);
        int i14 = 0;
        while (i14 < i13) {
            ATNDeserializer.toInt(cArr2[i12]);
            i14++;
            i12++;
        }
        int i15 = i12 + 1;
        int i16 = ATNDeserializer.toInt(cArr2[i12]);
        int i17 = 0;
        while (i17 < i16) {
            ATNDeserializer.toInt(cArr2[i15]);
            i17++;
            i15++;
        }
        int i18 = i15 + 1;
        int i19 = ATNDeserializer.toInt(cArr2[i15]);
        int i20 = 0;
        while (i20 < i19) {
            int i21 = i18 + 1;
            int i22 = ATNDeserializer.toInt(cArr2[i18]);
            char c2 = c;
            if (this.atn.grammarType == ATNType.LEXER) {
                i18 += 2;
                sb.append("rule ").append(i20).append(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER).append(i22).append(StringUtils.SPACE).append(ATNDeserializer.toInt(cArr2[i21])).append('\n');
            } else {
                sb.append("rule ").append(i20).append(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER).append(i22).append('\n');
                i18 = i21;
            }
            i20++;
            c = c2;
        }
        int i23 = i18 + 1;
        int i24 = ATNDeserializer.toInt(cArr2[i18]);
        int i25 = 0;
        while (i25 < i24) {
            sb.append("mode ").append(i25).append(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER).append(ATNDeserializer.toInt(cArr2[i23])).append('\n');
            i25++;
            i23++;
        }
        int i26 = i23 + 1;
        int i27 = ATNDeserializer.toInt(cArr2[i23]);
        for (int i28 = 0; i28 < i27; i28++) {
            int i29 = i26 + 1;
            int i30 = ATNDeserializer.toInt(cArr2[i26]);
            sb.append(i28).append(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
            i26 += 2;
            boolean z = cArr2[i29] != 0;
            if (z) {
                sb.append(getTokenName(-1));
            }
            for (int i31 = 0; i31 < i30; i31++) {
                if (z || i31 > 0) {
                    sb.append(", ");
                }
                sb.append(getTokenName(ATNDeserializer.toInt(cArr2[i26]))).append("..").append(getTokenName(ATNDeserializer.toInt(cArr2[i26 + 1])));
                i26 += 2;
            }
            sb.append("\n");
        }
        int i32 = i26 + 1;
        int i33 = ATNDeserializer.toInt(cArr2[i26]);
        for (int i34 = 0; i34 < i33; i34++) {
            int i35 = ATNDeserializer.toInt(cArr2[i32]);
            sb.append(i35).append("->").append(ATNDeserializer.toInt(cArr2[i32 + 1])).append(StringUtils.SPACE).append(Transition.serializationNames.get(ATNDeserializer.toInt(cArr2[i32 + 2]))).append(StringUtils.SPACE).append(ATNDeserializer.toInt(cArr2[i32 + 3])).append(",").append(ATNDeserializer.toInt(cArr2[i32 + 4])).append(",").append(ATNDeserializer.toInt(cArr2[i32 + 5])).append("\n");
            i32 += 6;
        }
        int i36 = i32 + 1;
        int i37 = ATNDeserializer.toInt(cArr2[i32]);
        int i38 = 0;
        while (i38 < i37) {
            sb.append(i38).append(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER).append(ATNDeserializer.toInt(cArr2[i36])).append("\n");
            i38++;
            i36++;
        }
        if (this.atn.grammarType == ATNType.LEXER) {
            int i39 = i36 + 1;
            int i40 = ATNDeserializer.toInt(cArr2[i36]);
            for (int i41 = 0; i41 < i40; i41++) {
                LexerActionType lexerActionType = LexerActionType.values()[ATNDeserializer.toInt(cArr2[i39])];
                int i42 = i39 + 2;
                ATNDeserializer.toInt(cArr2[i39 + 1]);
                i39 += 3;
                ATNDeserializer.toInt(cArr2[i42]);
            }
        }
        return sb.toString();
    }

    public String getTokenName(int i) {
        if (i == -1) {
            return "EOF";
        }
        if (this.atn.grammarType != ATNType.LEXER || i < 0 || i > 65535) {
            List<String> list = this.tokenNames;
            if (list != null && i >= 0 && i < list.size()) {
                return this.tokenNames.get(i);
            }
            return String.valueOf(i);
        }
        if (i == 12) {
            return "'\\f'";
        }
        if (i == 13) {
            return "'\\r'";
        }
        if (i == 39) {
            return "'\\''";
        }
        if (i != 92) {
            switch (i) {
                case 8:
                    return "'\\b'";
                case 9:
                    return "'\\t'";
                case 10:
                    return "'\\n'";
                default:
                    char c = (char) i;
                    if (Character.UnicodeBlock.of(c) == Character.UnicodeBlock.BASIC_LATIN && !Character.isISOControl(c)) {
                        return "'" + Character.toString(c) + '\'';
                    }
                    return "'\\u" + Integer.toHexString(65536 | i).toUpperCase().substring(1, 5) + "'";
            }
        }
        return "'\\\\'";
    }

    public static String getSerializedAsString(ATN atn) {
        return new String(getSerializedAsChars(atn));
    }

    public static IntegerList getSerialized(ATN atn) {
        return new ATNSerializer(atn).serialize();
    }

    public static char[] getSerializedAsChars(ATN atn) {
        return Utils.toCharArray(getSerialized(atn));
    }

    public static String getDecoded(ATN atn, List<String> list) {
        return new ATNSerializer(atn, list).decode(Utils.toCharArray(getSerialized(atn)));
    }

    private void serializeUUID(IntegerList integerList, UUID uuid) {
        serializeLong(integerList, uuid.getLeastSignificantBits());
        serializeLong(integerList, uuid.getMostSignificantBits());
    }

    private void serializeLong(IntegerList integerList, long j) {
        serializeInt(integerList, (int) j);
        serializeInt(integerList, (int) (j >> 32));
    }

    private void serializeInt(IntegerList integerList, int i) {
        integerList.add((char) i);
        integerList.add((char) (i >> 16));
    }
}
