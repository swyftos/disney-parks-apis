package androidx.compose.foundation.gestures;

import androidx.autofill.HintConstants;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VectorizedAnimationSpec;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.ui.MotionDurationScale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: UpdatableAnimationState.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006JJ\u0010\u0014\u001a\u00020\u00152!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00150\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u001cH\u0086@\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u0010\u001dR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/gestures/UpdatableAnimationState;", "", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "<init>", "(Landroidx/compose/animation/core/AnimationSpec;)V", "vectorizedSpec", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "Landroidx/compose/animation/core/AnimationVector1D;", "lastFrameTime", "", "lastVelocity", "isRunning", "", "value", "getValue", "()F", "setValue", "(F)V", "animateToZero", "", "beforeFrame", "Lkotlin/Function1;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "valueDelta", "afterFrame", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UpdatableAnimationState {
    public static final int $stable = 0;
    private static final Companion Companion = null;

    @Deprecated
    public static final float VisibilityThreshold = 0.01f;
    private static final AnimationVector1D ZeroVector = null;
    private boolean isRunning;
    private long lastFrameTime;
    private AnimationVector1D lastVelocity;
    private float value;
    private final VectorizedAnimationSpec<AnimationVector1D> vectorizedSpec;

    /* JADX INFO: compiled from: UpdatableAnimationState.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\n\u001a\u00020\u000b*\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/gestures/UpdatableAnimationState$Companion;", "", "<init>", "()V", "VisibilityThreshold", "", "ZeroVector", "Landroidx/compose/animation/core/AnimationVector1D;", "getZeroVector", "()Landroidx/compose/animation/core/AnimationVector1D;", "isZeroish", "", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        private Companion() {
        }

        public final AnimationVector1D getZeroVector() {
            return UpdatableAnimationState.access$getZeroVector$cp();
        }

        public final boolean isZeroish(float r1) {
            if (Math.abs(r1) >= 0.01f) goto L6;
            return true;
        L6:
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1, reason: invalid class name */
    /* JADX INFO: compiled from: UpdatableAnimationState.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.UpdatableAnimationState", f = "UpdatableAnimationState.kt", i = {0, 0, 0, 1}, l = {100, 151}, m = "animateToZero", n = {"beforeFrame", "afterFrame", "durationScale", "afterFrame"}, s = {"L$0", "L$1", "F$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ UpdatableAnimationState this$0;

        AnonymousClass1(UpdatableAnimationState r1, Continuation<? super AnonymousClass1> r2) {
            this.this$0 = r1;
            super(r2);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.animateToZero(null, null, (Continuation) this);
        }
    }

    public static /* synthetic */ Unit $r8$lambda$7XAZ8W03SQ2IXCgUarXCQr7VRvc(UpdatableAnimationState r0, Function1 r1, long r2) {
        return animateToZero$lambda$2(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$cO1NbkcCsp9C28zGpchj2dkQU6c(UpdatableAnimationState r0, float r1, Function1 r2, long r3) {
        return animateToZero$lambda$1(r0, r1, r2, r3);
    }

    public UpdatableAnimationState(AnimationSpec<Float> r3) {
        this.vectorizedSpec = r3.vectorize(VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE));
        this.lastFrameTime = Long.MIN_VALUE;
        this.lastVelocity = ZeroVector;
    }

    public static final /* synthetic */ AnimationVector1D access$getZeroVector$cp() {
        return ZeroVector;
    }

    public final float getValue() {
        return this.value;
    }

    public final void setValue(float r1) {
        this.value = r1;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0097 -> B:35:0x009a). Please report as a decompilation issue!!! */
    public final Object animateToZero(Function1<? super Float, Unit> r12, Function0<Unit> r13, Continuation<? super Unit> r14) {
        if ((r14 instanceof AnonymousClass1) == false) goto L7;
        AnonymousClass1 r0 = (AnonymousClass1) r14;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r15 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L22;
        if (r2 == 1) goto L17;
        if (r2 != 2) goto L16;
        Function0<Unit> r16 = (Function0) r0.L$0;
        ResultKt.throwOnFailure(r15);     // Catch: Throwable -> L20
    L43:
        r16.invoke();     // Catch: Throwable -> L20
    L44:
        this.lastFrameTime = Long.MIN_VALUE;
        this.lastVelocity = ZeroVector;
        this.isRunning = false;
        return Unit.INSTANCE;
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        final float r17 = r0.F$0;
        Function0<Unit> r18 = (Function0) r0.L$1;
        Function1<? super Float, Unit> r3 = (Function1) r0.L$0;
        ResultKt.throwOnFailure(r15);     // Catch: Throwable -> L20
        Function0<Unit> r19 = r18;
        final Function1<? super Float, Unit> r110 = r3;
    L35:
        r19.invoke();     // Catch: Throwable -> L20
        if (r17 != 0.0f) goto L31;
    L37:
        r16 = r19;
        if (Math.abs(this.value) == 0.0f) goto L44;
        Function1 r111 = new UpdatableAnimationState$$ExternalSyntheticLambda1(this, r110);     // Catch: Throwable -> L20
        r0.L$0 = r16;     // Catch: Throwable -> L20
        r0.L$1 = null;     // Catch: Throwable -> L20
        r0.label = 2;     // Catch: Throwable -> L20
        if (MonotonicFrameClockKt.withFrameNanos(r111, r0) != r1) goto L43;
    L42:
        return r1;
    L31:
        if (Companion.isZeroish(this.value) == true) goto L37;
        Function1 r4 = new UpdatableAnimationState$$ExternalSyntheticLambda0(this, r17, r110);     // Catch: Throwable -> L20
        r0.L$0 = r110;     // Catch: Throwable -> L20
        r0.L$1 = r19;     // Catch: Throwable -> L20
        r0.F$0 = r17;     // Catch: Throwable -> L20
        r0.label = 1;     // Catch: Throwable -> L20
        if (MonotonicFrameClockKt.withFrameNanos(r4, r0) != r1) goto L35;
    L22:
        ResultKt.throwOnFailure(r15);
        if (this.isRunning == false) goto L25;
        InlineClassHelperKt.throwIllegalStateException("animateToZero called while previous animation is running");
    L25:
        MotionDurationScale r112 = r0.getContext().get(MotionDurationScale.Key);
        if (r112 == null) goto L28;
        float r113 = r112.getScaleFactor();
    L29:
        this.isRunning = true;
        r110 = r12;
        r17 = r113;
        r19 = r13;
        goto L31
    L28:
        r113 = 1.0f;
    L20:
        th = move-exception;
        this.lastFrameTime = Long.MIN_VALUE;
        this.lastVelocity = ZeroVector;
        this.isRunning = false;
        throw th;
    L7:
        r0 = new AnonymousClass1(this, r14);
        goto L8
    }

    private static final Unit animateToZero$lambda$1(UpdatableAnimationState r9, float r10, Function1 r11, long r12) {
        if (r9.lastFrameTime != Long.MIN_VALUE) goto L5;
        r9.lastFrameTime = r12;
    L5:
        AnimationVector1D r0 = new AnimationVector1D(r9.value);
        if (r10 != 0.0f) goto L8;
        long r1 = r9.vectorizedSpec.getDurationNanos(new AnimationVector1D(r9.value), ZeroVector, r9.lastVelocity);
    L9:
        long r4 = r1;
        VectorizedAnimationSpec<AnimationVector1D> r3 = r9.vectorizedSpec;
        AnimationVector1D r6 = r0;
        AnimationVector1D r13 = ZeroVector;
        float r2 = ((AnimationVector1D) r3.getValueFromNanos(r4, r6, r13, r9.lastVelocity)).getValue();
        r9.lastVelocity = (AnimationVector1D) r9.vectorizedSpec.getVelocityFromNanos(r4, r6, r13, r9.lastVelocity);
        r9.lastFrameTime = r12;
        float r14 = r9.value - r2;
        r9.value = r2;
        r11.invoke(Float.valueOf(r14));
        return Unit.INSTANCE;
    L8:
        r1 = MathKt.roundToLong((r12 - r9.lastFrameTime) / r10);
        goto L9
    }

    private static final Unit animateToZero$lambda$2(UpdatableAnimationState r0, Function1 r1, long r2) {
        float r3 = r0.value;
        r0.value = 0.0f;
        r1.invoke(Float.valueOf(r3));
        return Unit.INSTANCE;
    }

    static {
        Companion = new Companion(null);
        $stable = 8;
        ZeroVector = new AnimationVector1D(0.0f);
    }
}
