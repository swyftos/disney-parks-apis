package androidx.compose.material;

import androidx.autofill.HintConstants;
import androidx.compose.animation.ColorVectorConverterKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: compiled from: TextFieldImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\b\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J¯\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\f¢\u0006\u0002\b\r2\u0006\u0010\u000e\u001a\u00020\u000f2e\u0010\u0010\u001aa\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b²\u0006\n\u0010\u0015\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\tX\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\tX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material/TextFieldTransitionScope;", "", "<init>", "()V", "Transition", "", "inputState", "Landroidx/compose/material/InputPhase;", "focusedTextStyleColor", "Landroidx/compose/ui/graphics/Color;", "unfocusedTextStyleColor", "contentColor", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composable;", "showLabel", "", "content", "Lkotlin/Function4;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "labelProgress", "labelTextStyleColor", "labelContentColor", "placeholderOpacity", "Transition-DTcfvLk", "(Landroidx/compose/material/InputPhase;JJLkotlin/jvm/functions/Function3;ZLkotlin/jvm/functions/Function6;Landroidx/compose/runtime/Composer;I)V", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class TextFieldTransitionScope {
    public static final TextFieldTransitionScope INSTANCE = null;

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[InputPhase.values().length];
            r0[InputPhase.Focused.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[InputPhase.UnfocusedEmpty.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[InputPhase.UnfocusedNotEmpty.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            $EnumSwitchMapping$0 = r0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$Lvfj4RbmhOQqXQCfgxTaSYHtJPg(TextFieldTransitionScope r0, InputPhase r1, long r2, long r4, Function3 r6, boolean r7, Function6 r8, int r9, Composer r10, int r11) {
        return Transition_DTcfvLk$lambda$7(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11);
    }

    static {
        INSTANCE = new TextFieldTransitionScope();
    }

    private static final Unit Transition_DTcfvLk$lambda$7(TextFieldTransitionScope r12, InputPhase r13, long r14, long r16, Function3 r18, boolean r19, Function6 r20, int r21, Composer r22, int r23) {
        r12.m2588TransitionDTcfvLk(r13, r14, r16, r18, r19, r20, r22, RecomposeScopeImplKt.updateChangedFlags(r21 | 1));
        return Unit.INSTANCE;
    }

    private TextFieldTransitionScope() {
    }

    /* JADX INFO: renamed from: Transition-DTcfvLk, reason: not valid java name */
    public final void m2588TransitionDTcfvLk(final InputPhase r26, final long r27, final long r29, final Function3<? super InputPhase, ? super Composer, ? super Integer, Color> r31, final boolean r32, final Function6<? super Float, ? super Color, ? super Color, ? super Float, ? super Composer, ? super Integer, Unit> r33, Composer r34, final int r35) {
        Composer r1 = r34.startRestartGroup(509439888);
        ComposerKt.sourceInformation(r1, "C(Transition)N(inputState,focusedTextStyleColor:c#ui.graphics.Color,unfocusedTextStyleColor:c#ui.graphics.Color,contentColor,showLabel,content)287@11617L59,290@11730L362,302@12151L1237,332@13448L332,343@13838L203,349@14051L82:TextFieldImpl.kt#jmzs0o");
        if ((r35 & 6) == 0) goto L5;
        int r3 = r35;
    L11:
        if ((r35 & 48) != 0) goto L19;
        if (r1.changed(r27) == false) goto L15;
        int r9 = 32;
    L16:
        r3 = r3 | r9;
        goto L19
    L15:
        r9 = 16;
    L19:
        if ((r35 & 384) != 0) goto L26;
        if (r1.changed(r29) == false) goto L23;
        int r10 = 256;
    L24:
        r3 = r3 | r10;
        goto L26
    L23:
        r10 = 128;
    L26:
        if ((r35 & 3072) != 0) goto L33;
        if (r1.changedInstance(r31) == false) goto L30;
        int r11 = 2048;
    L31:
        r3 = r3 | r11;
        goto L33
    L30:
        r11 = 1024;
    L33:
        if ((r35 & 24576) != 0) goto L40;
        if (r1.changed(r32) == false) goto L37;
        int r12 = 16384;
    L38:
        r3 = r3 | r12;
        goto L40
    L37:
        r12 = 8192;
    L40:
        if ((196608 & r35) != 0) goto L46;
        Function6<? super Float, ? super Color, ? super Color, ? super Float, ? super Composer, ? super Integer, Unit> r13 = r33;
        if (r1.changedInstance(r13) == false) goto L44;
        int r14 = 131072;
    L45:
        r3 = r3 | r14;
    L48:
        if ((74899 & r3) == 74898) goto L50;
        boolean r15 = true;
    L52:
        if (r1.shouldExecute(r15, r3 & 1) == true) goto L54;
        Composer r17 = r1;
        r17.skipToGroupEnd();
    L170:
        ScopeUpdateScope r16 = r17.endRestartGroup();
        if (r16 == null) goto L174;
        r16.updateScope(new TextFieldTransitionScope$$ExternalSyntheticLambda0(this, r26, r27, r29, r31, r32, r33, r35));
        return;
    L174:
        return;
    L54:
        if (ComposerKt.isTraceInProgress() == false) goto L56;
        ComposerKt.traceEventStart(509439888, r3, -1, "androidx.compose.material.TextFieldTransitionScope.Transition (TextFieldImpl.kt:283)");
    L56:
        Transition r0 = TransitionKt.updateTransition(r26, "TextFieldInputState", r1, (r3 & 14) | 48, 0);
        TextFieldTransitionScope$Transition$labelProgress$2 r18 = TextFieldTransitionScope$Transition$labelProgress$2.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r1, -1338768149, "CC(animateFloat)P(2)1924@81822L78:Transition.kt#pdpnli");
        TwoWayConverter<Float, AnimationVector1D> r19 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
        ComposerKt.sourceInformationMarkerStart(r1, -142660079, "CC(animateValue)P(3,2)1833@77788L32,1834@77843L31,1835@77899L23,1837@77935L89:Transition.kt#pdpnli");
        InputPhase r20 = (InputPhase) r0.getCurrentState();
        r1.startReplaceGroup(389927550);
        ComposerKt.sourceInformation(r1, "CN(it):TextFieldImpl.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L59;
        ComposerKt.traceEventStart(389927550, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:294)");
    L59:
        int r2 = WhenMappings.$EnumSwitchMapping$0[r20.ordinal()];
        float r21 = 1.0f;
        if (r2 != 1) goto L62;
    L68:
        float r4 = 1.0f;
    L70:
        if (ComposerKt.isTraceInProgress() == false) goto L72;
        ComposerKt.traceEventEnd();
    L72:
        r1.endReplaceGroup();
        Float r5 = Float.valueOf(r4);
        InputPhase r6 = (InputPhase) r0.getTargetState();
        r1.startReplaceGroup(389927550);
        ComposerKt.sourceInformation(r1, "CN(it):TextFieldImpl.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L75;
        int r7 = -1;
        ComposerKt.traceEventStart(389927550, 0, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:294)");
    L76:
        int r8 = WhenMappings.$EnumSwitchMapping$0[r6.ordinal()];
        if (r8 != 1) goto L79;
    L86:
        float r22 = 1.0f;
    L88:
        if (ComposerKt.isTraceInProgress() == false) goto L90;
        ComposerKt.traceEventEnd();
    L90:
        r1.endReplaceGroup();
        int r23 = r7;
        State r24 = TransitionKt.createTransitionAnimation(r0, r5, Float.valueOf(r22), (FiniteAnimationSpec) r18.invoke(r0.getSegment(), r1, 0), r19, "LabelProgress", r1, 196608);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        TextFieldTransitionScope$Transition$placeholderOpacity$2 r110 = TextFieldTransitionScope$Transition$placeholderOpacity$2.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r1, -1338768149, "CC(animateFloat)P(2)1924@81822L78:Transition.kt#pdpnli");
        TwoWayConverter<Float, AnimationVector1D> r111 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
        ComposerKt.sourceInformationMarkerStart(r1, -142660079, "CC(animateValue)P(3,2)1833@77788L32,1834@77843L31,1835@77899L23,1837@77935L89:Transition.kt#pdpnli");
        InputPhase r25 = (InputPhase) r0.getCurrentState();
        r1.startReplaceGroup(1246942589);
        ComposerKt.sourceInformation(r1, "CN(it):TextFieldImpl.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L93;
        ComposerKt.traceEventStart(1246942589, 0, r23, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:324)");
    L93:
        int r28 = WhenMappings.$EnumSwitchMapping$0[r25.ordinal()];
        if (r28 != 1) goto L96;
    L104:
        float r30 = 1.0f;
    L106:
        if (ComposerKt.isTraceInProgress() == false) goto L108;
        ComposerKt.traceEventEnd();
    L108:
        r1.endReplaceGroup();
        Float r36 = Float.valueOf(r30);
        InputPhase r112 = (InputPhase) r0.getTargetState();
        r1.startReplaceGroup(1246942589);
        ComposerKt.sourceInformation(r1, "CN(it):TextFieldImpl.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L112;
        ComposerKt.traceEventStart(1246942589, 0, r23, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:324)");
    L112:
        int r37 = WhenMappings.$EnumSwitchMapping$0[r112.ordinal()];
        if (r37 == 1) goto L124;
        if (r37 != 2) goto L117;
        if (r32 == false) goto L124;
    L118:
        r21 = 0.0f;
        goto L124
    L117:
        if (r37 == 3) goto L118;
        throw new NoWhenBranchMatchedException();
    L124:
        if (ComposerKt.isTraceInProgress() == false) goto L126;
        ComposerKt.traceEventEnd();
    L126:
        r1.endReplaceGroup();
        State r38 = TransitionKt.createTransitionAnimation(r0, r36, Float.valueOf(r21), (FiniteAnimationSpec) r110.invoke(r0.getSegment(), r1, 0), r111, "PlaceholderOpacity", r1, 196608);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        TextFieldTransitionScope$Transition$labelTextStyleColor$2 r113 = TextFieldTransitionScope$Transition$labelTextStyleColor$2.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r1, -1939694975, "CC(animateColor)P(2)67@3229L31,68@3296L58,70@3367L70:Transition.kt#xbi5r1");
        InputPhase r114 = (InputPhase) r0.getTargetState();
        r1.startReplaceGroup(-2001931362);
        ComposerKt.sourceInformation(r1, "CN(it):TextFieldImpl.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L130;
        ComposerKt.traceEventStart(-2001931362, 0, r23, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:336)");
    L130:
        if (WhenMappings.$EnumSwitchMapping$0[r114.ordinal()] != 1) goto L132;
        long r115 = r27;
    L134:
        if (ComposerKt.isTraceInProgress() == false) goto L136;
        ComposerKt.traceEventEnd();
    L136:
        r1.endReplaceGroup();
        ColorSpace r116 = Color.getColorSpace-impl(r115);
        ComposerKt.sourceInformationMarkerStart(r1, 1918408359, "CC(remember):Transition.kt#9igjgp");
        boolean r39 = r1.changed(r116);
        Object r117 = r1.rememberedValue();
        if (r39 == false) goto L139;
    L140:
        r117 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.Companion).invoke(r116);
        r1.updateRememberedValue(r117);
    L141:
        TwoWayConverter r118 = (TwoWayConverter) r117;
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerStart(r1, -142660079, "CC(animateValue)P(3,2)1833@77788L32,1834@77843L31,1835@77899L23,1837@77935L89:Transition.kt#pdpnli");
        InputPhase r40 = (InputPhase) r0.getCurrentState();
        r1.startReplaceGroup(-2001931362);
        ComposerKt.sourceInformation(r1, "CN(it):TextFieldImpl.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L145;
        ComposerKt.traceEventStart(-2001931362, 0, r23, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:336)");
    L145:
        if (WhenMappings.$EnumSwitchMapping$0[r40.ordinal()] != 1) goto L147;
        long r119 = r27;
    L149:
        if (ComposerKt.isTraceInProgress() == false) goto L151;
        ComposerKt.traceEventEnd();
    L151:
        r1.endReplaceGroup();
        Color r41 = Color.box-impl(r119);
        InputPhase r120 = (InputPhase) r0.getTargetState();
        r1.startReplaceGroup(-2001931362);
        ComposerKt.sourceInformation(r1, "CN(it):TextFieldImpl.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L155;
        ComposerKt.traceEventStart(-2001931362, 0, r23, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:336)");
    L155:
        if (WhenMappings.$EnumSwitchMapping$0[r120.ordinal()] != 1) goto L157;
        long r121 = r27;
    L159:
        if (ComposerKt.isTraceInProgress() == false) goto L161;
        ComposerKt.traceEventEnd();
    L161:
        r1.endReplaceGroup();
        State r42 = TransitionKt.createTransitionAnimation(r0, r41, Color.box-impl(r121), (FiniteAnimationSpec) r113.invoke(r0.getSegment(), r1, 0), r118, "LabelTextStyleColor", r1, 196608);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        TextFieldTransitionScope$Transition$labelContentColor$2 r43 = TextFieldTransitionScope$Transition$labelContentColor$2.INSTANCE;
        int r44 = (r3 & 7168) | 384;
        ComposerKt.sourceInformationMarkerStart(r1, -1939694975, "CC(animateColor)P(2)67@3229L31,68@3296L58,70@3367L70:Transition.kt#xbi5r1");
        ColorSpace r45 = Color.getColorSpace-impl(((Color) r31.invoke(r0.getTargetState(), r1, Integer.valueOf((r44 >> 6) & 112))).unbox-impl());
        ComposerKt.sourceInformationMarkerStart(r1, 1918408359, "CC(remember):Transition.kt#9igjgp");
        boolean r122 = r1.changed(r45);
        Object r123 = r1.rememberedValue();
        if (r122 == false) goto L164;
    L165:
        r123 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.Companion).invoke(r45);
        r1.updateRememberedValue(r123);
    L166:
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerStart(r1, -142660079, "CC(animateValue)P(3,2)1833@77788L32,1834@77843L31,1835@77899L23,1837@77935L89:Transition.kt#pdpnli");
        int r46 = ((((r44 << 3) & 57344) | 3072) >> 9) & 112;
        State r47 = TransitionKt.createTransitionAnimation(r0, r31.invoke(r0.getCurrentState(), r1, Integer.valueOf(r46)), r31.invoke(r0.getTargetState(), r1, Integer.valueOf(r46)), (FiniteAnimationSpec) r43.invoke(r0.getSegment(), r1, 0), (TwoWayConverter) r123, "LabelContentColor", r1, 196608);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        r13.invoke(Float.valueOf(Transition_DTcfvLk$lambda$1(r24)), Color.box-impl(Transition_DTcfvLk$lambda$5(r42)), Color.box-impl(Transition_DTcfvLk$lambda$6(r47)), Float.valueOf(Transition_DTcfvLk$lambda$3(r38)), r1, Integer.valueOf(57344 & (r3 >> 3)));
        r17 = r1;
        if (ComposerKt.isTraceInProgress() == false) goto L170;
        ComposerKt.traceEventEnd();
        goto L170
    L164:
        if (r123 != Composer.Companion.getEmpty()) goto L166;
    L157:
        r121 = r29;
        goto L159
    L147:
        r119 = r29;
        goto L149
    L139:
        if (r117 != Composer.Companion.getEmpty()) goto L141;
    L132:
        r115 = r29;
        goto L134
    L96:
        if (r28 != 2) goto L98;
        if (r32 == false) goto L104;
    L99:
        r30 = 0.0f;
        goto L106
    L98:
        if (r28 == 3) goto L99;
        throw new NoWhenBranchMatchedException();
    L79:
        if (r8 != 2) goto L81;
        r22 = 0.0f;
        goto L88
    L81:
        if (r8 == 3) goto L86;
        throw new NoWhenBranchMatchedException();
    L75:
        r7 = -1;
        goto L76
    L62:
        if (r2 == 2) goto L67;
        if (r2 == 3) goto L68;
        throw new NoWhenBranchMatchedException();
    L67:
        r4 = 0.0f;
        goto L70
    L50:
        r15 = false;
        goto L52
    L44:
        r14 = 65536;
        goto L45
    L46:
        r13 = r33;
        goto L48
    L5:
        if (r1.changed(r26.ordinal()) == false) goto L7;
        int r48 = 4;
    L8:
        r3 = r48 | r35;
        goto L11
    L7:
        r48 = 2;
        goto L8
    }

    private static final float Transition_DTcfvLk$lambda$1(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }

    private static final float Transition_DTcfvLk$lambda$3(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }

    private static final long Transition_DTcfvLk$lambda$5(State<Color> r2) {
        return ((Color) r2.getValue()).unbox-impl();
    }

    private static final long Transition_DTcfvLk$lambda$6(State<Color> r2) {
        return ((Color) r2.getValue()).unbox-impl();
    }
}
