package androidx.compose.animation.core;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.State;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InfiniteTransition.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001ac\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u0007\"\b\b\u0001\u0010\b*\u00020\t*\u00020\u00012\u0006\u0010\n\u001a\u0002H\u00072\u0006\u0010\u000b\u001a\u0002H\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00070\u000f2\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0010\u001a?\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0006*\u00020\u00012\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0014\u001aY\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u0007\"\b\b\u0001\u0010\b*\u00020\t*\u00020\u00012\u0006\u0010\n\u001a\u0002H\u00072\u0006\u0010\u000b\u001a\u0002H\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\b0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00070\u000fH\u0007¢\u0006\u0002\u0010\u0015\u001a5\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0006*\u00020\u00012\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fH\u0007¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"rememberInfiniteTransition", "Landroidx/compose/animation/core/InfiniteTransition;", "label", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/InfiniteTransition;", "animateValue", "Landroidx/compose/runtime/State;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "initialValue", "targetValue", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "animationSpec", "Landroidx/compose/animation/core/InfiniteRepeatableSpec;", "(Landroidx/compose/animation/core/InfiniteTransition;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Landroidx/compose/animation/core/InfiniteRepeatableSpec;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateFloat", "", "(Landroidx/compose/animation/core/InfiniteTransition;FFLandroidx/compose/animation/core/InfiniteRepeatableSpec;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/core/InfiniteTransition;", "(Landroidx/compose/animation/core/InfiniteTransition;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Landroidx/compose/animation/core/InfiniteRepeatableSpec;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "(Landroidx/compose/animation/core/InfiniteTransition;FFLandroidx/compose/animation/core/InfiniteRepeatableSpec;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class InfiniteTransitionKt {
    public static /* synthetic */ DisposableEffectResult $r8$lambda$q0lgfV8Jw_2ny272MCU2Nd__KDs(InfiniteTransition r0, InfiniteTransition.TransitionAnimationState r1, DisposableEffectScope r2) {
        return animateValue$lambda$6$lambda$5(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$zxcT7vpQCbbA0D6MefmpUuRmtyc(Object r0, InfiniteTransition.TransitionAnimationState r1, Object r2, InfiniteRepeatableSpec r3) {
        return animateValue$lambda$3$lambda$2(r0, r1, r2, r3);
    }

    public static final InfiniteTransition rememberInfiniteTransition(String r2, Composer r3, int r4, int r5) {
        ComposerKt.sourceInformationMarkerStart(r3, 1013651573, "C(rememberInfiniteTransition)N(label)45@1988L38,46@2050L5:InfiniteTransition.kt#pdpnli");
        if ((r5 & 1) == 0) goto L6;
        r2 = "InfiniteTransition";
    L6:
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventStart(1013651573, r4, -1, "androidx.compose.animation.core.rememberInfiniteTransition (InfiniteTransition.kt:44)");
    L8:
        ComposerKt.sourceInformationMarkerStart(r3, -838410053, "CC(remember):InfiniteTransition.kt#9igjgp");
        Object r6 = r3.rememberedValue();
        if (r6 != Composer.Companion.getEmpty()) goto L11;
        r6 = new InfiniteTransition(r2);
        r3.updateRememberedValue(r6);
    L11:
        InfiniteTransition r7 = (InfiniteTransition) r6;
        ComposerKt.sourceInformationMarkerEnd(r3);
        r7.run$animation_core(r3, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventEnd();
    L14:
        ComposerKt.sourceInformationMarkerEnd(r3);
        return r7;
    }

    public static final <T, V extends AnimationVector> State<T> animateValue(final InfiniteTransition r13, final T r14, final T r15, TwoWayConverter<T, V> r16, final InfiniteRepeatableSpec<T> r17, String r18, Composer r19, int r20, int r21) {
        ComposerKt.sourceInformationMarkerStart(r19, -1062847727, "C(animateValue)N(initialValue,targetValue,typeConverter,animationSpec,label)246@10575L113,250@10705L364,250@10694L375,263@11113L108,263@11075L146:InfiniteTransition.kt#pdpnli");
        if ((r21 & 16) == 0) goto L5;
        String r11 = "ValueAnimation";
    L7:
        if (ComposerKt.isTraceInProgress() == false) goto L9;
        ComposerKt.traceEventStart(-1062847727, r20, -1, "androidx.compose.animation.core.animateValue (InfiniteTransition.kt:245)");
    L9:
        ComposerKt.sourceInformationMarkerStart(r19, 805560258, "CC(remember):InfiniteTransition.kt#9igjgp");
        Object r3 = r19.rememberedValue();
        if (r3 != Composer.Companion.getEmpty()) goto L12;
        InfiniteTransition.TransitionAnimationState r5 = new InfiniteTransition.TransitionAnimationState(r13, r14, r15, r16, r17, r11);
        r19.updateRememberedValue(r5);
        r3 = r5;
    L12:
        final InfiniteTransition.TransitionAnimationState r4 = (InfiniteTransition.TransitionAnimationState) r3;
        ComposerKt.sourceInformationMarkerEnd(r19);
        ComposerKt.sourceInformationMarkerStart(r19, 805564669, "CC(remember):InfiniteTransition.kt#9igjgp");
        boolean r10 = true;
        if (((r20 & 112) ^ 48) <= 32) goto L17;
        if (r19.changedInstance(r14) == false) goto L17;
    L18:
        boolean r6 = true;
    L21:
        if (((r20 & 896) ^ 384) <= 256) goto L25;
        if (r19.changedInstance(r15) == false) goto L25;
    L26:
        boolean r9 = true;
    L28:
        boolean r7 = r6 | r9;
        if (((57344 & r20) ^ 24576) <= 16384) goto L33;
        if (r19.changedInstance(r17) == false) goto L33;
    L36:
        boolean r2 = r7 | r10;
        Object r8 = r19.rememberedValue();
        if (r2 == false) goto L39;
    L40:
        r8 = new InfiniteTransitionKt$$ExternalSyntheticLambda0(r14, r4, r15, r17);
        r19.updateRememberedValue(r8);
    L41:
        ComposerKt.sourceInformationMarkerEnd(r19);
        EffectsKt.SideEffect((Function0) r8, r19, 0);
        ComposerKt.sourceInformationMarkerStart(r19, 805577469, "CC(remember):InfiniteTransition.kt#9igjgp");
        boolean r110 = r19.changedInstance(r13);
        Object r111 = r19.rememberedValue();
        if (r110 == false) goto L44;
    L45:
        r111 = new InfiniteTransitionKt$$ExternalSyntheticLambda1(r13, r4);
        r19.updateRememberedValue(r111);
    L46:
        ComposerKt.sourceInformationMarkerEnd(r19);
        EffectsKt.DisposableEffect(r4, (Function1) r111, r19, 6);
        if (ComposerKt.isTraceInProgress() == false) goto L49;
        ComposerKt.traceEventEnd();
    L49:
        ComposerKt.sourceInformationMarkerEnd(r19);
        return r4;
    L44:
        if (r111 != Composer.Companion.getEmpty()) goto L46;
    L39:
        if (r8 != Composer.Companion.getEmpty()) goto L41;
    L33:
        if ((r20 & 24576) == 16384) goto L36;
        r10 = false;
    L25:
        if ((r20 & 384) == 256) goto L26;
        r9 = false;
    L17:
        if ((r20 & 48) == 32) goto L18;
        r6 = false;
        goto L21
    L5:
        r11 = r18;
        goto L7
    }

    private static final Unit animateValue$lambda$3$lambda$2(Object r1, InfiniteTransition.TransitionAnimationState r2, Object r3, InfiniteRepeatableSpec r4) {
        if (Intrinsics.areEqual(r1, r2.getInitialValue$animation_core()) == true) goto L5;
    L6:
        r2.updateValues$animation_core(r1, r3, r4);
    L8:
        return Unit.INSTANCE;
    L5:
        if (Intrinsics.areEqual(r3, r2.getTargetValue$animation_core()) == true) goto L8;
        goto L6
    }

    private static final DisposableEffectResult animateValue$lambda$6$lambda$5(final InfiniteTransition r0, final InfiniteTransition.TransitionAnimationState r1, DisposableEffectScope r2) {
        r0.addAnimation$animation_core(r1);
        return new InfiniteTransitionKt$animateValue$lambda$6$lambda$5$$inlined$onDispose$1(r0, r1);
    }

    public static final State<Float> animateFloat(InfiniteTransition r12, float r13, float r14, InfiniteRepeatableSpec<Float> r15, String r16, Composer r17, int r18, int r19) {
        ComposerKt.sourceInformationMarkerStart(r17, -644770905, "C(animateFloat)N(initialValue,targetValue,animationSpec,label)296@12385L84:InfiniteTransition.kt#pdpnli");
        if ((r19 & 8) == 0) goto L5;
        String r8 = "FloatAnimation";
    L7:
        if (ComposerKt.isTraceInProgress() == false) goto L9;
        ComposerKt.traceEventStart(-644770905, r18, -1, "androidx.compose.animation.core.animateFloat (InfiniteTransition.kt:296)");
    L9:
        int r110 = r18 << 3;
        State<Float> r111 = animateValue(r12, Float.valueOf(r13), Float.valueOf(r14), VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE), r15, r8, r17, ((r18 & 1022) | (57344 & r110)) | (r110 & 458752), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L12;
        ComposerKt.traceEventEnd();
    L12:
        ComposerKt.sourceInformationMarkerEnd(r17);
        return r111;
    L5:
        r8 = r16;
        goto L7
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "rememberInfiniteTransition APIs now have a new label parameter added.")
    public static final /* synthetic */ InfiniteTransition rememberInfiniteTransition(Composer r3, int r4) {
        ComposerKt.sourceInformationMarkerStart(r3, -840193660, "C(rememberInfiniteTransition)304@12685L48:InfiniteTransition.kt#pdpnli");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-840193660, r4, -1, "androidx.compose.animation.core.rememberInfiniteTransition (InfiniteTransition.kt:303)");
    L5:
        InfiniteTransition r5 = rememberInfiniteTransition("InfiniteTransition", r3, 6, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventEnd();
    L8:
        ComposerKt.sourceInformationMarkerEnd(r3);
        return r5;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animateValue APIs now have a new label parameter added.")
    public static final /* synthetic */ State animateValue(InfiniteTransition r12, Object r13, Object r14, TwoWayConverter r15, InfiniteRepeatableSpec r16, Composer r17, int r18) {
        ComposerKt.sourceInformationMarkerStart(r17, -1695411770, "C(animateValue)N(initialValue,targetValue,typeConverter,animationSpec)318@13087L203:InfiniteTransition.kt#pdpnli");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1695411770, r18, -1, "androidx.compose.animation.core.animateValue (InfiniteTransition.kt:317)");
    L5:
        int r2 = (r18 >> 3) & 8;
        State r19 = animateValue(r12, r13, r14, r15, r16, "ValueAnimation", r17, (((((((r18 & 14) | 196608) | (r2 << 3)) | (r18 & 112)) | (r2 << 6)) | (r18 & 896)) | (r18 & 7168)) | (r18 & 57344), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventEnd();
    L8:
        ComposerKt.sourceInformationMarkerEnd(r17);
        return r19;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animateFloat APIs now have a new label parameter added.")
    public static final /* synthetic */ State animateFloat(InfiniteTransition r9, float r10, float r11, InfiniteRepeatableSpec r12, Composer r13, int r14) {
        ComposerKt.sourceInformationMarkerStart(r13, 469472752, "C(animateFloat)N(initialValue,targetValue,animationSpec)337@13593L164:InfiniteTransition.kt#pdpnli");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(469472752, r14, -1, "androidx.compose.animation.core.animateFloat (InfiniteTransition.kt:336)");
    L5:
        State<Float> r15 = animateFloat(r9, r10, r11, r12, "FloatAnimation", r13, ((((r14 & 14) | 24576) | (r14 & 112)) | (r14 & 896)) | (r14 & 7168), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventEnd();
    L8:
        ComposerKt.sourceInformationMarkerEnd(r13);
        return r15;
    }
}
