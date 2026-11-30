package androidx.compose.foundation.gestures.snapping;

import androidx.autofill.HintConstants;
import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt;
import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SnapFlingBehavior.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u001a\u0015\u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\n\u001ae\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\f*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\u00122!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00180\u0014H\u0082@¢\u0006\u0002\u0010\u0019\u001a(\u0010\u001a\u001a\u0002H\u001b\"\u000e\b\u0000\u0010\u001b*\b\u0012\u0004\u0012\u0002H\u001b0\u001c*\b\u0012\u0004\u0012\u0002H\u001b0\u001dH\u0082\u0002¢\u0006\u0002\u0010\u001e\u001a(\u0010\u001f\u001a\u0002H\u001b\"\u000e\b\u0000\u0010\u001b*\b\u0012\u0004\u0012\u0002H\u001b0\u001c*\b\u0012\u0004\u0012\u0002H\u001b0\u001dH\u0082\u0002¢\u0006\u0002\u0010\u001e\u001ak\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\f*\u00020\u000e2\u0006\u0010!\u001a\u00020\u00062\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0#2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00180\u0014H\u0082@¢\u0006\u0002\u0010$\u001as\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\f*\u00020\u000e2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0#2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\b2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00180\u0014H\u0082@¢\u0006\u0002\u0010(\u001a\u0014\u0010)\u001a\u00020\u0006*\u00020\u00062\u0006\u0010*\u001a\u00020\u0006H\u0002\u001a'\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u0006H\u0000¢\u0006\u0004\b7\u00108\u001a\u0017\u0010;\u001a\u00020\u00182\f\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=H\u0082\b\"\u0016\u0010+\u001a\u00020,X\u0080\u0004¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.\"\u000e\u00100\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u00101\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u00109\u001a\u00020:X\u0082T¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"snapFlingBehavior", "Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "snapLayoutInfoProvider", "Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;", "decayAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "", "snapAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "rememberSnapFlingBehavior", "(Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "approach", "Landroidx/compose/foundation/gestures/snapping/AnimationResult;", "Landroidx/compose/animation/core/AnimationVector1D;", "Landroidx/compose/foundation/gestures/ScrollScope;", "initialTargetOffset", "initialVelocity", "animation", "Landroidx/compose/foundation/gestures/snapping/ApproachAnimation;", "onAnimationStep", "Lkotlin/Function1;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "delta", "", "(Landroidx/compose/foundation/gestures/ScrollScope;FFLandroidx/compose/foundation/gestures/snapping/ApproachAnimation;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "component1", "T", "", "Lkotlin/ranges/ClosedFloatingPointRange;", "(Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;", "component2", "animateDecay", "targetOffset", "animationState", "Landroidx/compose/animation/core/AnimationState;", "(Landroidx/compose/foundation/gestures/ScrollScope;FLandroidx/compose/animation/core/AnimationState;Landroidx/compose/animation/core/DecayAnimationSpec;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateWithTarget", "cancelOffset", "animationSpec", "(Landroidx/compose/foundation/gestures/ScrollScope;FFLandroidx/compose/animation/core/AnimationState;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coerceToTarget", "target", "MinFlingVelocityDp", "Landroidx/compose/ui/unit/Dp;", "getMinFlingVelocityDp", "()F", "F", "NoDistance", "NoVelocity", "calculateFinalOffset", "snappingOffset", "Landroidx/compose/foundation/gestures/snapping/FinalSnappingItem;", "lowerBound", "upperBound", "calculateFinalOffset-Fhqu1e0", "(IFF)F", "DEBUG", "", "debugLog", "generateMsg", "Lkotlin/Function0;", "", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SnapFlingBehaviorKt {
    private static final boolean DEBUG = false;
    private static final float MinFlingVelocityDp = 0.0f;
    public static final float NoDistance = 0.0f;
    public static final float NoVelocity = 0.0f;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateDecay$1, reason: invalid class name */
    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", f = "SnapFlingBehavior.kt", i = {0, 0, 0}, l = {308}, m = "animateDecay", n = {"animationState", "previousValue", "targetOffset"}, s = {"L$0", "L$1", "F$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> r1) {
            super(r1);
        }

        public final Object invokeSuspend(Object r7) {
            this.result = r7;
            this.label |= Integer.MIN_VALUE;
            return SnapFlingBehaviorKt.access$animateDecay(null, 0.0f, null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateWithTarget$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", f = "SnapFlingBehavior.kt", i = {0, 0, 0, 0}, l = {349}, m = "animateWithTarget", n = {"animationState", "consumedUpToNow", "targetOffset", "initialVelocity"}, s = {"L$0", "L$1", "F$0", "F$1"})
    static final class C01461 extends ContinuationImpl {
        float F$0;
        float F$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01461(Continuation<? super C01461> r1) {
            super(r1);
        }

        public final Object invokeSuspend(Object r8) {
            this.result = r8;
            this.label |= Integer.MIN_VALUE;
            return SnapFlingBehaviorKt.access$animateWithTarget(null, 0.0f, 0.0f, null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$r9d6AlMqUfsUzRCGO1wL-APWisY, reason: not valid java name */
    public static /* synthetic */ Unit m783$r8$lambda$r9d6AlMqUfsUzRCGO1wLAPWisY(float r0, Ref.FloatRef r1, ScrollScope r2, Function1 r3, AnimationScope r4) {
        return animateDecay$lambda$1(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit $r8$lambda$rlEq6tEQJmbSBtMQ3rLa_jNOYLY(float r0, Ref.FloatRef r1, ScrollScope r2, Function1 r3, AnimationScope r4) {
        return animateWithTarget$lambda$3(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ Object access$animateDecay(ScrollScope r0, float r1, AnimationState r2, DecayAnimationSpec r3, Function1 r4, Continuation r5) {
        return animateDecay(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ Object access$animateWithTarget(ScrollScope r0, float r1, float r2, AnimationState r3, AnimationSpec r4, Function1 r5, Continuation r6) {
        return animateWithTarget(r0, r1, r2, r3, r4, r5, r6);
    }

    public static final /* synthetic */ Object access$approach(ScrollScope r0, float r1, float r2, ApproachAnimation r3, Function1 r4, Continuation r5) {
        return approach(r0, r1, r2, r3, r4, r5);
    }

    private static final boolean calculateFinalOffset_Fhqu1e0$isValidDistance(float r1) {
        if (r1 != Float.POSITIVE_INFINITY) goto L6;
        return false;
    L6:
        if (r1 != Float.NEGATIVE_INFINITY) goto L9;
        return false;
    L9:
        return true;
    }

    private static final void debugLog(Function0<String> r0) {
    }

    public static final TargetedFlingBehavior snapFlingBehavior(SnapLayoutInfoProvider r1, DecayAnimationSpec<Float> r2, AnimationSpec<Float> r3) {
        return new SnapFlingBehavior(r1, r2, r3);
    }

    public static final TargetedFlingBehavior rememberSnapFlingBehavior(SnapLayoutInfoProvider r5, Composer r6, int r7) {
        ComposerKt.sourceInformationMarkerStart(r6, -1921733134, "C(rememberSnapFlingBehavior)N(snapLayoutInfoProvider)231@10249L7,232@10319L26,233@10357L311:SnapFlingBehavior.kt#ppz6w6");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1921733134, r7, -1, "androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior (SnapFlingBehavior.kt:230)");
    L5:
        CompositionLocal r0 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r6, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r1 = r6.consume(r0);
        ComposerKt.sourceInformationMarkerEnd(r6);
        Density r2 = (Density) r1;
        boolean r3 = false;
        DecayAnimationSpec r4 = SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(r6, 0);
        ComposerKt.sourceInformationMarkerStart(r6, 50404137, "CC(remember):SnapFlingBehavior.kt#9igjgp");
        if (((r7 & 14) ^ 6) <= 4) goto L10;
        if (r6.changed(r5) == false) goto L10;
    L11:
        r3 = true;
    L12:
        boolean r8 = (r6.changed(r4) | r3) | r6.changed(r2);
        Object r9 = r6.rememberedValue();
        if (r8 == false) goto L15;
    L16:
        r9 = snapFlingBehavior(r5, r4, AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5, null));
        r6.updateRememberedValue(r9);
    L17:
        TargetedFlingBehavior r10 = (TargetedFlingBehavior) r9;
        ComposerKt.sourceInformationMarkerEnd(r6);
        if (ComposerKt.isTraceInProgress() == false) goto L20;
        ComposerKt.traceEventEnd();
    L20:
        ComposerKt.sourceInformationMarkerEnd(r6);
        return r10;
    L15:
        if (r9 != Composer.Companion.getEmpty()) goto L17;
    L10:
        if ((r7 & 6) != 4) goto L12;
        goto L11
    }

    private static final Object approach(ScrollScope r1, float r2, float r3, ApproachAnimation<Float, AnimationVector1D> r4, Function1<? super Float, Unit> r5, Continuation<? super AnimationResult<Float, AnimationVector1D>> r6) {
        return r4.approachAnimation(r1, Boxing.boxFloat(r2), Boxing.boxFloat(r3), r5, r6);
    }

    private static final <T extends Comparable<? super T>> T component1(ClosedFloatingPointRange<T> r0) {
        return (T) r0.getStart();
    }

    private static final <T extends Comparable<? super T>> T component2(ClosedFloatingPointRange<T> r0) {
        return (T) r0.getEndInclusive();
    }

    private static final Object animateDecay(final ScrollScope r5, final float r6, AnimationState<Float, AnimationVector1D> r7, DecayAnimationSpec<Float> r8, final Function1<? super Float, Unit> r9, Continuation<? super AnimationResult<Float, AnimationVector1D>> r10) {
        if ((r10 instanceof AnonymousClass1) == false) goto L7;
        AnonymousClass1 r0 = (AnonymousClass1) r10;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r11 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L14;
        if (r2 != 1) goto L13;
        r6 = r0.F$0;
        Ref.FloatRef r12 = (Ref.FloatRef) r0.L$1;
        r7 = (AnimationState) r0.L$0;
        ResultKt.throwOnFailure(r11);
    L23:
        return new AnimationResult(Boxing.boxFloat(r6 - r12.element), r7);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r11);
        final Ref.FloatRef r13 = new Ref.FloatRef();
        if (r7.getVelocity().floatValue() != 0.0f) goto L17;
        boolean r3 = true;
    L18:
        Function1 r4 = new SnapFlingBehaviorKt$$ExternalSyntheticLambda0(r6, r13, r5, r9);
        r0.L$0 = r7;
        r0.L$1 = r13;
        r0.F$0 = r6;
        r0.label = 1;
        if (SuspendAnimationKt.animateDecay(r7, r8, !r3, r4, r0) != r1) goto L21;
        return r1;
    L21:
        r12 = r13;
        goto L23
    L17:
        r3 = false;
    L7:
        r0 = new AnonymousClass1(r10);
        goto L8
    }

    private static final void animateDecay$consumeDelta(AnimationScope<Float, AnimationVector1D> r1, ScrollScope r2, Function1<? super Float, Unit> r3, float r4) {
        float r5 = r2.scrollBy(r4);     // Catch: CancellationException -> L4
    L5:
        r3.invoke(Float.valueOf(r5));
        if (Math.abs(r4 - r5) <= 0.5f) goto L11;
        r1.cancelAnimation();
        return;
    L11:
        return;
    L4:
        r1.cancelAnimation();
        r5 = 0.0f;
        goto L5
    }

    private static final Unit animateDecay$lambda$1(float r2, Ref.FloatRef r3, ScrollScope r4, Function1 r5, AnimationScope r6) {
        if (Math.abs(((Number) r6.getValue()).floatValue()) < Math.abs(r2)) goto L5;
        float r7 = coerceToTarget(((Number) r6.getValue()).floatValue(), r2);
        animateDecay$consumeDelta(r6, r4, r5, r7 - r3.element);
        r6.cancelAnimation();
        r3.element = r7;
    L7:
        return Unit.INSTANCE;
    L5:
        animateDecay$consumeDelta(r6, r4, r5, ((Number) r6.getValue()).floatValue() - r3.element);
        r3.element = ((Number) r6.getValue()).floatValue();
        goto L7
    }

    private static final Object animateWithTarget(final ScrollScope r20, float r21, final float r22, AnimationState<Float, AnimationVector1D> r23, AnimationSpec<Float> r24, final Function1<? super Float, Unit> r25, Continuation<? super AnimationResult<Float, AnimationVector1D>> r26) {
        if ((r26 instanceof C01461) == false) goto L7;
        C01461 r1 = (C01461) r26;
        if ((r1.label & Integer.MIN_VALUE) == 0) goto L7;
        r1.label -= Integer.MIN_VALUE;
    L8:
        C01461 r7 = r1;
        Object r0 = r7.result;
        Object r2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r3 = r7.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        float r4 = r7.F$1;
        float r5 = r7.F$0;
        Ref.FloatRef r6 = (Ref.FloatRef) r7.L$1;
        AnimationState<Float, AnimationVector1D> r8 = (AnimationState) r7.L$0;
        ResultKt.throwOnFailure(r0);
        float r9 = r5;
        AnimationState<Float, AnimationVector1D> r10 = r8;
    L23:
        return new AnimationResult(Boxing.boxFloat(r9 - r6.element), AnimationStateKt.copy$default(r10, 0.0f, coerceToTarget(r10.getVelocity().floatValue(), r4), 0, 0, false, 29, null));
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r0);
        final Ref.FloatRef r11 = new Ref.FloatRef();
        float r12 = r23.getVelocity().floatValue();
        Float r13 = Boxing.boxFloat(r21);
        if (r23.getVelocity().floatValue() != 0.0f) goto L17;
        boolean r14 = true;
    L18:
        Function1 r15 = new SnapFlingBehaviorKt$$ExternalSyntheticLambda1(r22, r11, r20, r25);
        r7.L$0 = r23;
        r7.L$1 = r11;
        r9 = r21;
        r7.F$0 = r9;
        r7.F$1 = r12;
        r7.label = 1;
        if (SuspendAnimationKt.animateTo(r23, r13, r24, !r14, r15, r7) != r2) goto L21;
        return r2;
    L21:
        r10 = r23;
        r6 = r11;
        r4 = r12;
        goto L23
    L17:
        r14 = false;
    L7:
        r1 = new C01461(r26);
        goto L8
    }

    private static final Unit animateWithTarget$lambda$3(float r2, Ref.FloatRef r3, ScrollScope r4, Function1 r5, AnimationScope r6) {
        float r7 = coerceToTarget(((Number) r6.getValue()).floatValue(), r2);
        float r0 = r7 - r3.element;
        float r8 = r4.scrollBy(r0);     // Catch: CancellationException -> L5
    L6:
        r5.invoke(Float.valueOf(r8));
        if (Math.abs(r0 - r8) <= 0.5f) goto L9;
    L11:
        r6.cancelAnimation();
    L12:
        r3.element += r8;
        return Unit.INSTANCE;
    L9:
        if (r7 != ((Number) r6.getValue()).floatValue()) goto L11;
    L5:
        r6.cancelAnimation();
        r8 = 0.0f;
        goto L6
    }

    private static final float coerceToTarget(float r2, float r3) {
        if (r3 != 0.0f) goto L6;
        return 0.0f;
    L6:
        if (r3 <= 0.0f) goto L10;
        return RangesKt.coerceAtMost(r2, r3);
    L10:
        return RangesKt.coerceAtLeast(r2, r3);
    }

    public static final float getMinFlingVelocityDp() {
        return MinFlingVelocityDp;
    }

    /* JADX INFO: renamed from: calculateFinalOffset-Fhqu1e0, reason: not valid java name */
    public static final float m784calculateFinalOffsetFhqu1e0(int r2, float r3, float r4) {
        if (FinalSnappingItem.m775equalsimpl0(r2, FinalSnappingItem.Companion.m779getClosestItembbeMdSM()) == false) goto L8;
        if (Math.abs(r4) > Math.abs(r3)) goto L15;
    L9:
        r3 = r4;
    L15:
        if (calculateFinalOffset_Fhqu1e0$isValidDistance(r3) == false) goto L17;
        return r3;
    L17:
        return 0.0f;
    L8:
        if (FinalSnappingItem.m775equalsimpl0(r2, FinalSnappingItem.Companion.m780getNextItembbeMdSM()) == true) goto L9;
        if (FinalSnappingItem.m775equalsimpl0(r2, FinalSnappingItem.Companion.m781getPreviousItembbeMdSM()) == true) goto L15;
        r3 = 0.0f;
        goto L15
    }

    static {
        MinFlingVelocityDp = Dp.constructor-impl(400);
    }
}
