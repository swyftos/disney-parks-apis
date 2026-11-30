package androidx.compose.animation.core;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.ui.MotionDurationScale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: SuspendAnimation.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u001ap\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u000726\u0010\b\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00010\tH\u0086@¢\u0006\u0002\u0010\u000e\u001a^\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u001026\u0010\b\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00010\tH\u0086@¢\u0006\u0002\u0010\u0011\u001a\u0096\u0001\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0013*\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u00162\u0006\u0010\u0002\u001a\u0002H\u00122\u0006\u0010\u0004\u001a\u0002H\u00122\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u0001H\u00122\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00120\u000726\u0010\b\u001a2\u0012\u0013\u0012\u0011H\u0012¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u0011H\u0012¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00010\tH\u0086@¢\u0006\u0002\u0010\u0017\u001aw\u0010\u0018\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0013*\u00020\u0014*\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u00192\u0006\u0010\u0004\u001a\u0002H\u00122\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00120\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u001b2%\b\u0002\u0010\b\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u001d\u0012\u0004\u0012\u00020\u00010\u001c¢\u0006\u0002\b\u001eH\u0086@¢\u0006\u0002\u0010\u001f\u001am\u0010\u000f\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0013*\u00020\u0014*\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u00192\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00120 2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2%\b\u0002\u0010\b\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u001d\u0012\u0004\u0012\u00020\u00010\u001c¢\u0006\u0002\b\u001eH\u0086@¢\u0006\u0002\u0010!\u001as\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0013*\u00020\u0014*\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u00192\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130#2\b\b\u0002\u0010$\u001a\u00020%2%\b\u0002\u0010\b\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u001d\u0012\u0004\u0012\u00020\u00010\u001c¢\u0006\u0002\b\u001eH\u0080@¢\u0006\u0002\u0010&\u001aW\u0010'\u001a\u0002H(\"\u0004\b\u0000\u0010(\"\u0004\b\u0001\u0010\u0012\"\b\b\u0002\u0010\u0013*\u00020\u0014*\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130#2!\u0010)\u001a\u001d\u0012\u0013\u0012\u00110%¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(*\u0012\u0004\u0012\u0002H(0\u001cH\u0082@¢\u0006\u0002\u0010+\u001a<\u00100\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0013*\u00020\u0014*\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u001d2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u0019H\u0000\u001a\u0085\u0001\u00102\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0013*\u00020\u0014*\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u001d2\u0006\u0010*\u001a\u00020%2\u0006\u0010,\u001a\u00020\u00032\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130#2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u00192#\u0010\b\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u001d\u0012\u0004\u0012\u00020\u00010\u001c¢\u0006\u0002\b\u001eH\u0002\u001a\u0085\u0001\u00104\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0012\"\b\b\u0001\u0010\u0013*\u00020\u0014*\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u001d2\u0006\u0010*\u001a\u00020%2\u0006\u00105\u001a\u00020%2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130#2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u00192#\u0010\b\u001a\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u001d\u0012\u0004\u0012\u00020\u00010\u001c¢\u0006\u0002\b\u001eH\u0002\"\u0018\u0010,\u001a\u00020\u0003*\u00020-8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00066"}, d2 = {"animate", "", "initialValue", "", "targetValue", "initialVelocity", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "block", "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "value", "velocity", "(FFFLandroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateDecay", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "(FFLandroidx/compose/animation/core/FloatDecayAnimationSpec;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "(Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateTo", "Landroidx/compose/animation/core/AnimationState;", "sequentialAnimation", "", "Lkotlin/Function1;", "Landroidx/compose/animation/core/AnimationScope;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/animation/core/AnimationState;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/DecayAnimationSpec;", "(Landroidx/compose/animation/core/AnimationState;Landroidx/compose/animation/core/DecayAnimationSpec;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animation", "Landroidx/compose/animation/core/Animation;", "startTimeNanos", "", "(Landroidx/compose/animation/core/AnimationState;Landroidx/compose/animation/core/Animation;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callWithFrameNanos", "R", "onFrame", "frameTimeNanos", "(Landroidx/compose/animation/core/Animation;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "durationScale", "Lkotlin/coroutines/CoroutineContext;", "getDurationScale", "(Lkotlin/coroutines/CoroutineContext;)F", "updateState", "state", "doAnimationFrameWithScale", "anim", "doAnimationFrame", "playTimeNanos", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SuspendAnimationKt {

    /* JADX INFO: renamed from: androidx.compose.animation.core.SuspendAnimationKt$animate$4, reason: invalid class name */
    /* JADX INFO: compiled from: SuspendAnimation.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SuspendAnimationKt", f = "SuspendAnimation.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {231, 280}, m = "animate", n = {"$this$animate", "animation", "block", "lateInitScope", "$this$animate", "animation", "block", "lateInitScope"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass4<T, V extends AnimationVector> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass4(Continuation<? super AnonymousClass4> r1) {
            super(r1);
        }

        public final Object invokeSuspend(Object r7) {
            this.result = r7;
            this.label |= Integer.MIN_VALUE;
            return SuspendAnimationKt.animate(null, null, 0, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$05n_U-0rLEOowuf9exZ00DtH8xs, reason: not valid java name */
    public static /* synthetic */ Unit m293$r8$lambda$05n_U0rLEOowuf9exZ00DtH8xs(Ref.ObjectRef r0, Object r1, Animation r2, AnimationVector r3, AnimationState r4, float r5, Function1 r6, long r7) {
        return animate$lambda$8(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ Unit $r8$lambda$KzKAYA5HV8T0EZPqf9NtEeBoZNI(Ref.ObjectRef r0, float r1, Animation r2, AnimationState r3, Function1 r4, long r5) {
        return animate$lambda$11(r0, r1, r2, r3, r4, r5);
    }

    /* JADX INFO: renamed from: $r8$lambda$LIIsr-63w4MtC3_ez7yrtOsoHI4, reason: not valid java name */
    public static /* synthetic */ Unit m294$r8$lambda$LIIsr63w4MtC3_ez7yrtOsoHI4(AnimationScope r0) {
        return animate$lambda$5(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$MfWCTUwFvJwCPNUE1YBZ0xghxEo(AnimationState r0) {
        return animate$lambda$9(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$blurzqULhjTMPCmsKGE8MjvP9Lw(AnimationScope r0) {
        return animateTo$lambda$3(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$c1pGuCGQktHkCguSLrqBIuwjzEM(Function2 r0, TwoWayConverter r1, AnimationScope r2) {
        return animate$lambda$2(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$hcXy8XoV-9Kym-p_abhi0mg2cdM, reason: not valid java name */
    public static /* synthetic */ Object m295$r8$lambda$hcXy8XoV9Kymp_abhi0mg2cdM(Function1 r0, long r1) {
        return callWithFrameNanos$lambda$12(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$tiLP9z6A7DDBAjB0_RfB1ici0Qk(AnimationScope r0) {
        return animateDecay$lambda$4(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$vS_X6EF2Qmh-MgikrQjQWIXw2s0, reason: not valid java name */
    public static /* synthetic */ Unit m296$r8$lambda$vS_X6EF2QmhMgikrQjQWIXw2s0(AnimationState r0) {
        return animate$lambda$8$lambda$6(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$vW9qjD4HDmAz9SXxl4WDgS4fXpE(Function2 r0, AnimationScope r1) {
        return animateDecay$lambda$0(r0, r1);
    }

    public static final /* synthetic */ Object access$callWithFrameNanos(Animation r0, Function1 r1, Continuation r2) {
        return callWithFrameNanos(r0, r1, r2);
    }

    public static /* synthetic */ Object animate$default(float r1, float r2, float r3, SpringSpec r4, Function2 r5, Continuation r6, int r7, Object r8) {
        if ((r7 & 4) == 0) goto L6;
        r3 = 0.0f;
    L6:
        if ((r7 & 8) == 0) goto L9;
        r4 = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
    L9:
        return animate(r1, r2, r3, r4, r5, r6);
    }

    public static final Object animate(float r8, float r9, float r10, AnimationSpec<Float> r11, Function2<? super Float, ? super Float, Unit> r12, Continuation<? super Unit> r13) {
        Object r14 = animate(VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE), Boxing.boxFloat(r8), Boxing.boxFloat(r9), Boxing.boxFloat(r10), r11, r12, r13);
        if (r14 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r14;
    L6:
        return Unit.INSTANCE;
    }

    public static final Object animateDecay(float r18, float r19, FloatDecayAnimationSpec r20, final Function2<? super Float, ? super Float, Unit> r21, Continuation<? super Unit> r22) {
        DecayAnimation<Float, AnimationVector1D> r9 = AnimationKt.DecayAnimation(r20, r18, r19);
        Object r0 = animate$default(AnimationStateKt.AnimationState$default(r18, r19, 0, 0, false, 28, null), r9, 0, new SuspendAnimationKt$$ExternalSyntheticLambda5(r21), r22, 2, null);
        if (r0 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r0;
    L6:
        return Unit.INSTANCE;
    }

    private static final Unit animateDecay$lambda$0(Function2 r1, AnimationScope r2) {
        r1.invoke(r2.getValue(), Float.valueOf(((AnimationVector1D) r2.getVelocityVector()).getValue()));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object animate$default(TwoWayConverter r1, Object r2, Object r3, Object r4, SpringSpec r5, Function2 r6, Continuation r7, int r8, Object r9) {
        if ((r8 & 8) == 0) goto L6;
        r4 = null;
    L6:
        if ((r8 & 16) == 0) goto L9;
        r5 = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
    L9:
        return animate(r1, r2, r3, r4, r5, r6, r7);
    }

    public static final <T, V extends AnimationVector> Object animate(final TwoWayConverter<T, V> r13, T r14, T r15, T r16, AnimationSpec<T> r17, final Function2<? super T, ? super T, Unit> r18, Continuation<? super Unit> r19) {
        if (r16 == null) goto L6;
        AnimationVector r0 = (AnimationVector) r13.getConvertToVector().invoke(r16);
        if (r0 == null) goto L6;
    L7:
        AnimationVector r4 = r0;
        TargetBasedAnimation r1 = new TargetBasedAnimation(r17, r13, r14, r15, r4);
        Object r110 = animate$default(new AnimationState(r13, r14, r4, 0, 0, false, 56, null), r1, 0, new SuspendAnimationKt$$ExternalSyntheticLambda4(r18, r13), r19, 2, null);
        if (r110 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L11;
        return r110;
    L11:
        return Unit.INSTANCE;
    L6:
        r0 = AnimationVectorsKt.newInstance((AnimationVector) r13.getConvertToVector().invoke(r14));
        goto L7
    }

    private static final Unit animate$lambda$2(Function2 r1, TwoWayConverter r2, AnimationScope r3) {
        r1.invoke(r3.getValue(), r2.getConvertFromVector().invoke(r3.getVelocityVector()));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object animateTo$default(AnimationState r6, Object r7, SpringSpec r8, boolean r9, Function1 r10, Continuation r11, int r12, Object r13) {
        if ((r12 & 2) == 0) goto L5;
        r8 = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
    L5:
        AnimationSpec r2 = r8;
        if ((r12 & 4) == 0) goto L8;
        r9 = false;
    L8:
        boolean r3 = r9;
        if ((r12 & 8) == 0) goto L12;
        r10 = new SuspendAnimationKt$$ExternalSyntheticLambda9();
    L12:
        return animateTo(r6, r7, r2, r3, r10, r11);
    }

    private static final Unit animateTo$lambda$3(AnimationScope r0) {
        return Unit.INSTANCE;
    }

    public static final <T, V extends AnimationVector> Object animateTo(AnimationState<T, V> r6, T r7, AnimationSpec<T> r8, boolean r9, Function1<? super AnimationScope<T, V>, Unit> r10, Continuation<? super Unit> r11) {
        T r3 = r6.getValue();
        TargetBasedAnimation r12 = new TargetBasedAnimation(r8, r6.getTypeConverter(), r3, r7, r6.getVelocityVector());
        if (r9 == false) goto L5;
        long r13 = r6.getLastFrameTimeNanos();
    L6:
        Object r14 = animate(r6, r12, r13, r10, r11);
        if (r14 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L10;
        return r14;
    L10:
        return Unit.INSTANCE;
    L5:
        r13 = Long.MIN_VALUE;
        goto L6
    }

    public static /* synthetic */ Object animateDecay$default(AnimationState r0, DecayAnimationSpec r1, boolean r2, Function1 r3, Continuation r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = false;
    L6:
        if ((r5 & 4) == 0) goto L9;
        r3 = new SuspendAnimationKt$$ExternalSyntheticLambda3();
    L9:
        return animateDecay(r0, r1, r2, r3, r4);
    }

    private static final Unit animateDecay$lambda$4(AnimationScope r0) {
        return Unit.INSTANCE;
    }

    public static final <T, V extends AnimationVector> Object animateDecay(AnimationState<T, V> r10, DecayAnimationSpec<T> r11, boolean r12, Function1<? super AnimationScope<T, V>, Unit> r13, Continuation<? super Unit> r14) {
        T r0 = r10.getValue();
        AnimationVector r1 = r10.getVelocityVector();
        DecayAnimation r5 = new DecayAnimation(r11, r10.getTypeConverter(), r0, r1);
        if (r12 == false) goto L5;
        long r15 = r10.getLastFrameTimeNanos();
    L6:
        Object r16 = animate(r10, r5, r15, r13, r14);
        if (r16 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L10;
        return r16;
    L10:
        return Unit.INSTANCE;
    L5:
        r15 = Long.MIN_VALUE;
        goto L6
    }

    public static final <T, V extends AnimationVector> Object animate(final AnimationState<T, V> r23, Animation<T, V> r24, long r25, final Function1<? super AnimationScope<T, V>, Unit> r27, Continuation<? super Unit> r28) {
        final Animation<T, V> r3 = r24;
        if ((r28 instanceof AnonymousClass4) == false) goto L7;
        AnonymousClass4 r1 = (AnonymousClass4) r28;
        if ((r1.label & Integer.MIN_VALUE) == 0) goto L7;
        r1.label -= Integer.MIN_VALUE;
    L8:
        AnonymousClass4 r8 = r1;
        Object r0 = r8.result;
        Object r9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r8.label;
        if (r2 == 0) goto L20;
        if (r2 == 1) goto L15;
        if (r2 == 2) goto L15;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        final Ref.ObjectRef r4 = (Ref.ObjectRef) r8.L$3;
        Function1<? super AnimationScope<T, V>, Unit> r5 = (Function1) r8.L$2;
        r3 = (Animation) r8.L$1;
        AnimationState<T, V> r6 = (AnimationState) r8.L$0;
        ResultKt.throwOnFailure(r0);     // Catch: CancellationException -> L18
    L41:
        Object r7 = r4.element;     // Catch: CancellationException -> L18
        Intrinsics.checkNotNull(r7);     // Catch: CancellationException -> L18
        if (((AnimationScope) r7).isRunning() == false) goto L53;
        final float r10 = getDurationScale(r8.getContext());     // Catch: CancellationException -> L18
        final Ref.ObjectRef r26 = r4;
        final Function1<? super AnimationScope<T, V>, Unit> r29 = r5;
        final Animation<T, V> r210 = r3;
        final AnimationState<T, V> r211 = r6;
        Function1 r11 = new SuspendAnimationKt$$ExternalSyntheticLambda2(r26, r10, r210, r211, r29);     // Catch: CancellationException -> L50
        r4 = r26;
        r3 = r210;
        r6 = r211;
        r5 = r29;
        r8.L$0 = r6;     // Catch: CancellationException -> L18
        r8.L$1 = r3;     // Catch: CancellationException -> L18
        r8.L$2 = r5;     // Catch: CancellationException -> L18
        r8.L$3 = r4;     // Catch: CancellationException -> L18
        r8.label = 2;     // Catch: CancellationException -> L18
        if (callWithFrameNanos(r3, r11, r8) != r9) goto L41;
    L49:
        return r9;
    L50:
        e = e;
        r4 = r26;
        r6 = r211;
    L57:
        AnimationScope r12 = (AnimationScope) r4.element;
        if (r12 == null) goto L60;
        r12.setRunning$animation_core(false);
    L60:
        AnimationScope r13 = (AnimationScope) r4.element;
        if (r13 != null) goto L63;
    L65:
        throw e;
    L63:
        if (r13.getLastFrameTimeNanos() != r6.getLastFrameTimeNanos()) goto L65;
        r6.setRunning$animation_core(false);
        goto L65
    L53:
        return Unit.INSTANCE;
    L18:
        e = e;
        goto L57
    L20:
        ResultKt.throwOnFailure(r0);
        final T r14 = r3.getValueFromNanos(0);
        final AnimationVector r15 = r3.getVelocityVectorFromNanos(0);
        r4 = new Ref.ObjectRef();
        if (r25 == Long.MIN_VALUE) goto L70;
        Ref.ObjectRef r16 = r4;
        AnimationScope r17 = new AnimationScope(r14, r3.getTypeConverter(), r15, r25, r3.getTargetValue(), r25, true, new SuspendAnimationKt$$ExternalSyntheticLambda1(r23));     // Catch: CancellationException -> L54
        doAnimationFrameWithScale(r17, r25, getDurationScale(r8.getContext()), r3, r23, r27);     // Catch: CancellationException -> L54
        r16.element = r17;     // Catch: CancellationException -> L54
        r6 = r23;
        r3 = r24;
        r5 = r27;
    L40:
        r4 = r16;
    L54:
        e = e;
        r6 = r23;
    L56:
        r4 = r16;
        goto L57
    L70:
        final float r18 = getDurationScale(r8.getContext());     // Catch: CancellationException -> L34
        final AnimationState<T, V> r19 = r23;
        Function1 r20 = new SuspendAnimationKt$$ExternalSyntheticLambda0(r4, r14, r3, r15, r19, r18, r27);     // Catch: CancellationException -> L32
        r16 = r4;
        r8.L$0 = r19;     // Catch: CancellationException -> L30
        r8.L$1 = r3;     // Catch: CancellationException -> L30
        r8.L$2 = r27;     // Catch: CancellationException -> L30
        r8.L$3 = r16;     // Catch: CancellationException -> L30
        r8.label = 1;     // Catch: CancellationException -> L30
        if (callWithFrameNanos(r3, r20, r8) == r9) goto L49;
        r6 = r19;
        r5 = r27;
    L30:
        e = e;
        r6 = r19;
    L32:
        e = e;
    L36:
        r6 = r19;
    L34:
        e = e;
        r19 = r23;
    L7:
        r1 = new AnonymousClass4(r28);
        goto L8
    }

    public static /* synthetic */ Object animate$default(AnimationState r6, Animation r7, long r8, Function1 r10, Continuation r11, int r12, Object r13) {
        if ((r12 & 2) == 0) goto L5;
        r8 = Long.MIN_VALUE;
    L5:
        long r2 = r8;
        if ((r12 & 4) == 0) goto L9;
        r10 = new SuspendAnimationKt$$ExternalSyntheticLambda8();
    L9:
        return animate(r6, r7, r2, r10, r11);
    }

    private static final Unit animate$lambda$5(AnimationScope r0) {
        return Unit.INSTANCE;
    }

    private static final Unit animate$lambda$8(Ref.ObjectRef r12, Object r13, Animation r14, AnimationVector r15, final AnimationState r16, float r17, Function1 r18, long r19) {
        AnimationScope r0 = new AnimationScope(r13, r14.getTypeConverter(), r15, r19, r14.getTargetValue(), r19, true, new SuspendAnimationKt$$ExternalSyntheticLambda7(r16));
        doAnimationFrameWithScale(r0, r19, r17, r14, r16, r18);
        r12.element = r0;
        return Unit.INSTANCE;
    }

    private static final Unit animate$lambda$8$lambda$6(AnimationState r1) {
        r1.setRunning$animation_core(false);
        return Unit.INSTANCE;
    }

    private static final Unit animate$lambda$9(AnimationState r1) {
        r1.setRunning$animation_core(false);
        return Unit.INSTANCE;
    }

    private static final Unit animate$lambda$11(Ref.ObjectRef r7, float r8, Animation r9, AnimationState r10, Function1 r11, long r12) {
        Object r13 = r7.element;
        Intrinsics.checkNotNull(r13);
        doAnimationFrameWithScale((AnimationScope) r13, r12, r8, r9, r10, r11);
        return Unit.INSTANCE;
    }

    private static final <R, T, V extends AnimationVector> Object callWithFrameNanos(Animation<T, V> r0, final Function1<? super Long, ? extends R> r1, Continuation<? super R> r2) {
        if (r0.isInfinite() == false) goto L7;
        return InfiniteAnimationPolicyKt.withInfiniteAnimationFrameNanos(r1, r2);
    L7:
        return MonotonicFrameClockKt.withFrameNanos(new SuspendAnimationKt$$ExternalSyntheticLambda6(r1), r2);
    }

    private static final Object callWithFrameNanos$lambda$12(Function1 r0, long r1) {
        return r0.invoke(Long.valueOf(r1));
    }

    public static final float getDurationScale(CoroutineContext r1) {
        MotionDurationScale r2 = r1.get(MotionDurationScale.Key);
        if (r2 == null) goto L5;
        float r3 = r2.getScaleFactor();
    L7:
        if (r3 < 0.0f) goto L9;
        boolean r0 = true;
    L10:
        if (r0 == true) goto L12;
        PreconditionsKt.throwIllegalStateException("negative scale factor");
    L12:
        return r3;
    L9:
        r0 = false;
        goto L10
    L5:
        r3 = 1.0f;
        goto L7
    }

    public static final <T, V extends AnimationVector> void updateState(AnimationScope<T, V> r2, AnimationState<T, V> r3) {
        r3.setValue$animation_core(r2.getValue());
        AnimationVectorsKt.copyFrom(r3.getVelocityVector(), r2.getVelocityVector());
        r3.setFinishedTimeNanos$animation_core(r2.getFinishedTimeNanos());
        r3.setLastFrameTimeNanos$animation_core(r2.getLastFrameTimeNanos());
        r3.setRunning$animation_core(r2.isRunning());
    }

    private static final <T, V extends AnimationVector> void doAnimationFrameWithScale(AnimationScope<T, V> r10, long r11, float r13, Animation<T, V> r14, AnimationState<T, V> r15, Function1<? super AnimationScope<T, V>, Unit> r16) {
        if (r13 != 0.0f) goto L5;
        long r0 = r14.getDurationNanos();
    L6:
        doAnimationFrame(r10, r11, r0, r14, r15, r16);
        return;
    L5:
        r0 = (long) ((r11 - r10.getStartTimeNanos()) / r13);
        goto L6
    }

    private static final <T, V extends AnimationVector> void doAnimationFrame(AnimationScope<T, V> r0, long r1, long r3, Animation<T, V> r5, AnimationState<T, V> r6, Function1<? super AnimationScope<T, V>, Unit> r7) {
        r0.setLastFrameTimeNanos$animation_core(r1);
        r0.setValue$animation_core(r5.getValueFromNanos(r3));
        r0.setVelocityVector$animation_core(r5.getVelocityVectorFromNanos(r3));
        if (r5.isFinishedFromNanos(r3) == false) goto L5;
        r0.setFinishedTimeNanos$animation_core(r0.getLastFrameTimeNanos());
        r0.setRunning$animation_core(false);
    L5:
        updateState(r0, r6);
        r7.invoke(r0);
    }
}
