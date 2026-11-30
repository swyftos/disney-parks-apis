package androidx.compose.animation.core;

import androidx.collection.MutableObjectList;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: Transition.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 Z*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002YZB\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010=\u001a\u00020\u001fH\u0002J\u000e\u0010>\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010?J\u000e\u0010@\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010?J\u000e\u0010A\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010?J\u0018\u0010B\u001a\u00020\u001f2\u0006\u0010C\u001a\u0002072\u0006\u0010D\u001a\u00020\u0018H\u0002J\u0016\u0010E\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00028\u0000H\u0086@¢\u0006\u0002\u0010FJ\"\u0010G\u001a\u00020\u001f2\b\b\u0001\u0010!\u001a\u00020 2\b\b\u0002\u0010\u0007\u001a\u00028\u0000H\u0086@¢\u0006\u0002\u0010HJ\u000e\u0010I\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010?J\u000e\u0010J\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010?J\b\u0010K\u001a\u00020\u001fH\u0002J*\u0010L\u001a\u00020\u001f2\b\b\u0002\u0010\u0007\u001a\u00028\u00002\u0010\b\u0002\u0010M\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010NH\u0086@¢\u0006\u0002\u0010OJ\u001b\u0010P\u001a\u00020\u001f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0010¢\u0006\u0002\bQJ\r\u0010R\u001a\u00020\u001fH\u0010¢\u0006\u0002\bSJ\r\u0010T\u001a\u00020\u001fH\u0000¢\u0006\u0002\bUJ\r\u0010V\u001a\u00020\u001fH\u0000¢\u0006\u0002\bWJ\b\u0010X\u001a\u00020\u001fH\u0002R+\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0005R+\u0010\r\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u0005R\u001c\u0010\u0011\u001a\u00028\u0000X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u0005R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010!\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020 8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010(\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010)X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020/X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020706X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001f0:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001f0:X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Landroidx/compose/animation/core/SeekableTransitionState;", "S", "Landroidx/compose/animation/core/TransitionState;", "initialState", "<init>", "(Ljava/lang/Object;)V", "<set-?>", "targetState", "getTargetState", "()Ljava/lang/Object;", "setTargetState$animation_core", "targetState$delegate", "Landroidx/compose/runtime/MutableState;", "currentState", "getCurrentState", "setCurrentState$animation_core", "currentState$delegate", "composedTargetState", "getComposedTargetState$animation_core", "setComposedTargetState$animation_core", "Ljava/lang/Object;", "transition", "Landroidx/compose/animation/core/Transition;", "totalDurationNanos", "", "getTotalDurationNanos$animation_core", "()J", "setTotalDurationNanos$animation_core", "(J)V", "recalculateTotalDurationNanos", "Lkotlin/Function0;", "", "", "fraction", "getFraction", "()F", "setFraction", "(F)V", "fraction$delegate", "Landroidx/compose/runtime/MutableFloatState;", "compositionContinuation", "Lkotlinx/coroutines/CancellableContinuation;", "getCompositionContinuation$animation_core", "()Lkotlinx/coroutines/CancellableContinuation;", "setCompositionContinuation$animation_core", "(Lkotlinx/coroutines/CancellableContinuation;)V", "compositionContinuationMutex", "Lkotlinx/coroutines/sync/Mutex;", "getCompositionContinuationMutex$animation_core", "()Lkotlinx/coroutines/sync/Mutex;", "mutatorMutex", "Landroidx/compose/animation/core/MutatorMutex;", "lastFrameTimeNanos", "initialValueAnimations", "Landroidx/collection/MutableObjectList;", "Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;", "currentAnimation", "firstFrameLambda", "Lkotlin/Function1;", "durationScale", "animateOneFrameLambda", "endAllAnimations", "runAnimations", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doOneFrame", "animateOneFrame", "recalculateAnimationValue", "animation", "deltaPlayTimeNanos", "snapTo", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "seekTo", "(FLjava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitForCompositionAfterTargetStateChange", "waitForComposition", "moveAnimationToInitialState", "animateTo", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "(Ljava/lang/Object;Landroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transitionConfigured", "transitionConfigured$animation_core", "transitionRemoved", "transitionRemoved$animation_core", "observeTotalDuration", "observeTotalDuration$animation_core", "onTotalDurationChanged", "onTotalDurationChanged$animation_core", "seekToFraction", "SeekingAnimationState", "Companion", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SeekableTransitionState<S> extends TransitionState<S> {
    public static final int $stable = 0;
    private static final Companion Companion = null;
    private static final AnimationVector1D Target1 = null;
    private static final AnimationVector1D ZeroVelocity = null;
    private final Function1<Long, Unit> animateOneFrameLambda;
    private S composedTargetState;
    private CancellableContinuation<? super S> compositionContinuation;
    private final Mutex compositionContinuationMutex;
    private SeekingAnimationState currentAnimation;
    private final MutableState currentState$delegate;
    private float durationScale;
    private final Function1<Long, Unit> firstFrameLambda;
    private final MutableFloatState fraction$delegate;
    private final MutableObjectList<SeekingAnimationState> initialValueAnimations;
    private long lastFrameTimeNanos;
    private final MutatorMutex mutatorMutex;
    private final Function0<Unit> recalculateTotalDurationNanos;
    private final MutableState targetState$delegate;
    private long totalDurationNanos;
    private Transition<S> transition;

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Landroidx/compose/animation/core/SeekableTransitionState$Companion;", "", "<init>", "()V", "ZeroVelocity", "Landroidx/compose/animation/core/AnimationVector1D;", "getZeroVelocity", "()Landroidx/compose/animation/core/AnimationVector1D;", "Target1", "getTarget1", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        private Companion() {
        }

        public final AnimationVector1D getZeroVelocity() {
            return SeekableTransitionState.access$getZeroVelocity$cp();
        }

        public final AnimationVector1D getTarget1() {
            return SeekableTransitionState.access$getTarget1$cp();
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010*\u001a\u00020+H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u001a\u0010$\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0007\"\u0004\b&\u0010\tR\u001a\u0010'\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0007\"\u0004\b)\u0010\t¨\u0006,"}, d2 = {"Landroidx/compose/animation/core/SeekableTransitionState$SeekingAnimationState;", "", "<init>", "()V", "progressNanos", "", "getProgressNanos", "()J", "setProgressNanos", "(J)V", "animationSpec", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "Landroidx/compose/animation/core/AnimationVector1D;", "getAnimationSpec", "()Landroidx/compose/animation/core/VectorizedAnimationSpec;", "setAnimationSpec", "(Landroidx/compose/animation/core/VectorizedAnimationSpec;)V", "isComplete", "", "()Z", "setComplete", "(Z)V", "value", "", "getValue", "()F", "setValue", "(F)V", "start", "getStart", "()Landroidx/compose/animation/core/AnimationVector1D;", "setStart", "(Landroidx/compose/animation/core/AnimationVector1D;)V", "initialVelocity", "getInitialVelocity", "setInitialVelocity", "durationNanos", "getDurationNanos", "setDurationNanos", "animationSpecDuration", "getAnimationSpecDuration", "setAnimationSpecDuration", "toString", "", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SeekingAnimationState {
        public static final int $stable = 8;
        private VectorizedAnimationSpec<AnimationVector1D> animationSpec;
        private long animationSpecDuration;
        private long durationNanos;
        private AnimationVector1D initialVelocity;
        private boolean isComplete;
        private long progressNanos;
        private AnimationVector1D start;
        private float value;

        static {
        }

        public SeekingAnimationState() {
            this.start = new AnimationVector1D(0.0f);
        }

        public final long getProgressNanos() {
            return this.progressNanos;
        }

        public final void setProgressNanos(long r1) {
            this.progressNanos = r1;
        }

        public final VectorizedAnimationSpec<AnimationVector1D> getAnimationSpec() {
            return this.animationSpec;
        }

        public final void setAnimationSpec(VectorizedAnimationSpec<AnimationVector1D> r1) {
            this.animationSpec = r1;
        }

        public final boolean isComplete() {
            return this.isComplete;
        }

        public final void setComplete(boolean r1) {
            this.isComplete = r1;
        }

        public final float getValue() {
            return this.value;
        }

        public final void setValue(float r1) {
            this.value = r1;
        }

        public final AnimationVector1D getStart() {
            return this.start;
        }

        public final void setStart(AnimationVector1D r1) {
            this.start = r1;
        }

        public final AnimationVector1D getInitialVelocity() {
            return this.initialVelocity;
        }

        public final void setInitialVelocity(AnimationVector1D r1) {
            this.initialVelocity = r1;
        }

        public final long getDurationNanos() {
            return this.durationNanos;
        }

        public final void setDurationNanos(long r1) {
            this.durationNanos = r1;
        }

        public final long getAnimationSpecDuration() {
            return this.animationSpecDuration;
        }

        public final void setAnimationSpecDuration(long r1) {
            this.animationSpecDuration = r1;
        }

        public String toString() {
            return "progress nanos: " + this.progressNanos + ", animationSpec: " + this.animationSpec + ", isComplete: " + this.isComplete + ", value: " + this.value + ", start: " + this.start + ", initialVelocity: " + this.initialVelocity + ", durationNanos: " + this.durationNanos + ", animationSpecDuration: " + this.animationSpecDuration;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.SeekableTransitionState$animateTo$2, reason: invalid class name */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2", f = "Transition.kt", i = {}, l = {600}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ FiniteAnimationSpec<Float> $animationSpec;
        final /* synthetic */ S $targetState;
        final /* synthetic */ Transition<S> $transition;
        int label;
        final /* synthetic */ SeekableTransitionState<S> this$0;

        /* JADX INFO: renamed from: androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: Transition.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1", f = "Transition.kt", i = {0}, l = {2173, 613, 615, 669, 671}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ FiniteAnimationSpec<Float> $animationSpec;
            final /* synthetic */ S $targetState;
            final /* synthetic */ Transition<S> $transition;
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ SeekableTransitionState<S> this$0;

            AnonymousClass1(SeekableTransitionState<S> r1, S r2, Transition<S> r3, FiniteAnimationSpec<Float> r4, Continuation<? super AnonymousClass1> r5) {
                this.this$0 = r1;
                this.$targetState = r2;
                this.$transition = r3;
                this.$animationSpec = r4;
                super(2, r5);
            }

            public final Continuation<Unit> create(Object r7, Continuation<?> r8) {
                return new AnonymousClass1(this.this$0, this.$targetState, this.$transition, this.$animationSpec, r8);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                return invoke((CoroutineScope) r1, (Continuation) r2);
            }

            public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
                return create(r1, r2).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object r19) {
                Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int r2 = this.label;
                if (r2 == 0) goto L16;
                if (r2 == 1) goto L15;
                if (r2 == 2) goto L14;
                if (r2 == 3) goto L13;
                if (r2 == 4) goto L12;
                if (r2 != 5) goto L11;
                ResultKt.throwOnFailure(r19);
            L76:
                SeekableTransitionState.access$setFraction(this.this$0, 0.0f);
            L78:
                return Unit.INSTANCE;
            L11:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L12:
                ResultKt.throwOnFailure(r19);
            L73:
                this.this$0.setCurrentState$animation_core(this.$targetState);
                this.label = 5;
                if (SeekableTransitionState.access$waitForComposition(this.this$0, (Continuation) this) != r1) goto L76;
            L75:
                return r1;
            L13:
                ResultKt.throwOnFailure(r19);
            L33:
                if (Intrinsics.areEqual(this.this$0.getCurrentState(), this.$targetState) == true) goto L78;
                if (this.this$0.getFraction() >= 1.0f) goto L70;
                SeekingAnimationState r3 = SeekableTransitionState.access$getCurrentAnimation$p(this.this$0);
                FiniteAnimationSpec<Float> r6 = this.$animationSpec;
                if (r6 == null) goto L39;
                VectorizedAnimationSpec<AnimationVector1D> r7 = r6.vectorize(VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE));
            L40:
                if (r3 != null) goto L42;
            L43:
                if (r3 == null) goto L45;
                VectorizedAnimationSpec<AnimationVector1D> r12 = r3.getAnimationSpec();
            L46:
                if (r12 == null) goto L51;
                long r13 = r3.getProgressNanos();
                AnimationVector1D r15 = r3.getStart();
                AnimationVector1D r16 = SeekableTransitionState.access$getCompanion$p().getTarget1();
                AnimationVector1D r5 = r3.getInitialVelocity();
                if (r5 != null) goto L50;
                r5 = SeekableTransitionState.access$getCompanion$p().getZeroVelocity();
            L50:
                AnimationVector1D r8 = (AnimationVector1D) r12.getVelocityFromNanos(r13, r15, r16, r5);
            L63:
                if (r3 != null) goto L65;
                r3 = new SeekingAnimationState();
            L65:
                r3.setAnimationSpec(r7);
                r3.setComplete(false);
                r3.setValue(this.this$0.getFraction());
                r3.getStart().set$animation_core(0, this.this$0.getFraction());
                r3.setDurationNanos(this.this$0.getTotalDurationNanos$animation_core());
                r3.setProgressNanos(0);
                r3.setInitialVelocity(r8);
                if (r7 == null) goto L68;
                long r9 = r7.getDurationNanos(r3.getStart(), SeekableTransitionState.access$getCompanion$p().getTarget1(), r8);
            L69:
                r3.setAnimationSpecDuration(r9);
                SeekableTransitionState.access$setCurrentAnimation$p(this.this$0, r3);
                goto L70
            L68:
                r9 = MathKt.roundToLong(this.this$0.getTotalDurationNanos$animation_core() * (1.0d - ((double) this.this$0.getFraction())));
                goto L69
            L51:
                if (r3 != null) goto L53;
            L62:
                r8 = SeekableTransitionState.access$getCompanion$p().getZeroVelocity();
                goto L63
            L53:
                if (r3.getProgressNanos() == 0) goto L62;
                long r14 = r3.getDurationNanos();
                if (r14 != Long.MIN_VALUE) goto L58;
                r14 = this.this$0.getTotalDurationNanos$animation_core();
            L58:
                float r10 = r14 / 1.0E9f;
                if (r10 > 0.0f) goto L61;
                r8 = SeekableTransitionState.access$getCompanion$p().getZeroVelocity();
                goto L63
            L61:
                r8 = new AnimationVector1D(1.0f / r10);
                goto L63
            L45:
                r12 = null;
                goto L46
            L42:
                if (Intrinsics.areEqual(r7, r3.getAnimationSpec()) == true) goto L70;
            L39:
                r7 = null;
            L70:
                this.L$0 = null;
                this.L$1 = null;
                this.label = 4;
                if (SeekableTransitionState.access$runAnimations(this.this$0, (Continuation) this) != r1) goto L73;
            L14:
                ResultKt.throwOnFailure(r19);
            L29:
                this.label = 3;
                if (SeekableTransitionState.access$waitForCompositionAfterTargetStateChange(this.this$0, (Continuation) this) != r1) goto L33;
            L15:
                SeekableTransitionState<S> r4 = (SeekableTransitionState) this.L$1;
                Mutex r11 = (Mutex) this.L$0;
                ResultKt.throwOnFailure(r19);
            L82:
                S r17 = r4.getComposedTargetState$animation_core();     // Catch: Throwable -> L79
                r11.unlock(null);
                if (Intrinsics.areEqual(this.$targetState, r17) == true) goto L33;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                if (SeekableTransitionState.access$doOneFrame(this.this$0, (Continuation) this) != r1) goto L29;
            L79:
                th = move-exception;
                r11.unlock(null);
                throw th;
            L16:
                ResultKt.throwOnFailure(r19);
                S r18 = this.this$0.getTargetState();
                if (Intrinsics.areEqual(this.$targetState, r18) == true) goto L19;
                SeekableTransitionState.access$moveAnimationToInitialState(this.this$0);
                SeekableTransitionState.access$setFraction(this.this$0, 0.0f);
                this.$transition.updateTarget$animation_core(this.$targetState);
                this.$transition.setPlayTimeNanos(0);
                this.this$0.setCurrentState$animation_core(r18);
                this.this$0.setTargetState$animation_core(this.$targetState);
            L19:
                Mutex r20 = this.this$0.getCompositionContinuationMutex$animation_core();
                SeekableTransitionState<S> r110 = this.this$0;
                this.L$0 = r20;
                this.L$1 = r110;
                this.label = 1;
                if (r20.lock(null, (Continuation) this) == r1) goto L75;
                r11 = r20;
                r4 = r110;
                goto L82
            }
        }

        AnonymousClass2(Transition<S> r1, SeekableTransitionState<S> r2, S r3, FiniteAnimationSpec<Float> r4, Continuation<? super AnonymousClass2> r5) {
            this.$transition = r1;
            this.this$0 = r2;
            this.$targetState = r3;
            this.$animationSpec = r4;
            super(1, r5);
        }

        public final Continuation<Unit> create(Continuation<?> r7) {
            return new AnonymousClass2(this.$transition, this.this$0, this.$targetState, this.$animationSpec, r7);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke((Continuation) r1);
        }

        public final Object invoke(Continuation<? super Unit> r1) {
            return create(r1).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object r10) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            ResultKt.throwOnFailure(r10);
        L11:
            this.$transition.onTransitionEnd$animation_core();
            return Unit.INSTANCE;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            ResultKt.throwOnFailure(r10);
            this.label = 1;
            if (CoroutineScopeKt.coroutineScope(new AnonymousClass1(this.this$0, this.$targetState, this.$transition, this.$animationSpec, null), (Continuation) this) != r0) goto L11;
            return r0;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.SeekableTransitionState$runAnimations$1, reason: invalid class name */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {}, l = {354, 357}, m = "runAnimations", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ SeekableTransitionState<S> this$0;

        AnonymousClass1(SeekableTransitionState<S> r1, Continuation<? super AnonymousClass1> r2) {
            this.this$0 = r1;
            super(r2);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return SeekableTransitionState.access$runAnimations(this.this$0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.SeekableTransitionState$seekTo$3, reason: invalid class name */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3", f = "Transition.kt", i = {}, l = {489}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ float $fraction;
        final /* synthetic */ S $oldTargetState;
        final /* synthetic */ S $targetState;
        final /* synthetic */ Transition<S> $transition;
        int label;
        final /* synthetic */ SeekableTransitionState<S> this$0;

        /* JADX INFO: renamed from: androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: Transition.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1", f = "Transition.kt", i = {}, l = {511}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ float $fraction;
            final /* synthetic */ S $oldTargetState;
            final /* synthetic */ S $targetState;
            final /* synthetic */ Transition<S> $transition;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SeekableTransitionState<S> this$0;

            /* JADX INFO: renamed from: androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: Transition.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1$1", f = "Transition.kt", i = {}, l = {507}, m = "invokeSuspend", n = {}, s = {})
            static final class C00021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ SeekableTransitionState<S> this$0;

                C00021(SeekableTransitionState<S> r1, Continuation<? super C00021> r2) {
                    this.this$0 = r1;
                    super(2, r2);
                }

                public final Continuation<Unit> create(Object r1, Continuation<?> r2) {
                    return new C00021(this.this$0, r2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                    return invoke((CoroutineScope) r1, (Continuation) r2);
                }

                public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
                    return create(r1, r2).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object r4) {
                    Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int r1 = this.label;
                    if (r1 == 0) goto L8;
                    if (r1 != 1) goto L7;
                    ResultKt.throwOnFailure(r4);
                L12:
                    return Unit.INSTANCE;
                L7:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                L8:
                    ResultKt.throwOnFailure(r4);
                    this.label = 1;
                    if (SeekableTransitionState.access$runAnimations(this.this$0, (Continuation) this) != r0) goto L12;
                    return r0;
                }
            }

            AnonymousClass1(S r1, S r2, SeekableTransitionState<S> r3, Transition<S> r4, float r5, Continuation<? super AnonymousClass1> r6) {
                this.$targetState = r1;
                this.$oldTargetState = r2;
                this.this$0 = r3;
                this.$transition = r4;
                this.$fraction = r5;
                super(2, r6);
            }

            public final Continuation<Unit> create(Object r8, Continuation<?> r9) {
                Continuation<Unit> r0 = new AnonymousClass1(this.$targetState, this.$oldTargetState, this.this$0, this.$transition, this.$fraction, r9);
                r0.L$0 = r8;
                return r0;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                return invoke((CoroutineScope) r1, (Continuation) r2);
            }

            public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
                return create(r1, r2).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object r10) {
                Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int r1 = this.label;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L7;
                ResultKt.throwOnFailure(r10);
            L25:
                SeekableTransitionState.access$seekToFraction(this.this$0);
                return Unit.INSTANCE;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                ResultKt.throwOnFailure(r10);
                CoroutineScope r3 = (CoroutineScope) this.L$0;
                if (Intrinsics.areEqual(this.$targetState, this.$oldTargetState) == true) goto L11;
                SeekableTransitionState.access$moveAnimationToInitialState(this.this$0);
            L16:
                if (Intrinsics.areEqual(this.$targetState, this.$oldTargetState) == true) goto L18;
                this.$transition.updateTarget$animation_core(this.$targetState);
                this.$transition.setPlayTimeNanos(0);
                this.this$0.setTargetState$animation_core(this.$targetState);
                this.$transition.resetAnimationFraction$animation_core(this.$fraction);
            L18:
                SeekableTransitionState.access$setFraction(this.this$0, this.$fraction);
                if (SeekableTransitionState.access$getInitialValueAnimations$p(this.this$0).isNotEmpty() == false) goto L21;
                BuildersKt.launch$default(r3, null, null, new C00021(this.this$0, null), 3, null);
            L22:
                this.label = 1;
                if (SeekableTransitionState.access$waitForCompositionAfterTargetStateChange(this.this$0, (Continuation) this) != r0) goto L25;
                return r0;
            L21:
                SeekableTransitionState.access$setLastFrameTimeNanos$p(this.this$0, Long.MIN_VALUE);
                goto L22
            L11:
                SeekableTransitionState.access$setCurrentAnimation$p(this.this$0, null);
                if (Intrinsics.areEqual(this.this$0.getCurrentState(), this.$targetState) == false) goto L16;
                return Unit.INSTANCE;
            }
        }

        AnonymousClass3(S r1, S r2, SeekableTransitionState<S> r3, Transition<S> r4, float r5, Continuation<? super AnonymousClass3> r6) {
            this.$targetState = r1;
            this.$oldTargetState = r2;
            this.this$0 = r3;
            this.$transition = r4;
            this.$fraction = r5;
            super(1, r6);
        }

        public final Continuation<Unit> create(Continuation<?> r8) {
            return new AnonymousClass3(this.$targetState, this.$oldTargetState, this.this$0, this.$transition, this.$fraction, r8);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke((Continuation) r1);
        }

        public final Object invoke(Continuation<? super Unit> r1) {
            return create(r1).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object r11) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            ResultKt.throwOnFailure(r11);
        L12:
            return Unit.INSTANCE;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            ResultKt.throwOnFailure(r11);
            this.label = 1;
            if (CoroutineScopeKt.coroutineScope(new AnonymousClass1(this.$targetState, this.$oldTargetState, this.this$0, this.$transition, this.$fraction, null), (Continuation) this) != r0) goto L12;
            return r0;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.SeekableTransitionState$snapTo$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$snapTo$2", f = "Transition.kt", i = {}, l = {458}, m = "invokeSuspend", n = {}, s = {})
    static final class C00912 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ S $targetState;
        final /* synthetic */ Transition<S> $transition;
        int label;
        final /* synthetic */ SeekableTransitionState<S> this$0;

        C00912(SeekableTransitionState<S> r1, S r2, Transition<S> r3, Continuation<? super C00912> r4) {
            this.this$0 = r1;
            this.$targetState = r2;
            this.$transition = r3;
            super(1, r4);
        }

        public final Continuation<Unit> create(Continuation<?> r4) {
            return new C00912(this.this$0, this.$targetState, this.$transition, r4);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke((Continuation) r1);
        }

        public final Object invoke(Continuation<? super Unit> r1) {
            return create(r1).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object r8) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            ResultKt.throwOnFailure(r8);
        L20:
            this.$transition.onTransitionEnd$animation_core();
            return Unit.INSTANCE;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            ResultKt.throwOnFailure(r8);
            SeekableTransitionState.access$endAllAnimations(this.this$0);
            SeekableTransitionState.access$setLastFrameTimeNanos$p(this.this$0, Long.MIN_VALUE);
            SeekableTransitionState.access$setFraction(this.this$0, 0.0f);
            S r9 = this.$targetState;
            if (Intrinsics.areEqual(r9, this.this$0.getCurrentState()) == false) goto L12;
            float r10 = -4.0f;
        L15:
            this.$transition.updateTarget$animation_core(this.$targetState);
            this.$transition.setPlayTimeNanos(0);
            this.this$0.setTargetState$animation_core(this.$targetState);
            SeekableTransitionState.access$setFraction(this.this$0, 0.0f);
            this.this$0.setCurrentState$animation_core(this.$targetState);
            this.$transition.resetAnimationFraction$animation_core(r10);
            if (r10 != (-3.0f)) goto L20;
            this.label = 1;
            if (SeekableTransitionState.access$waitForCompositionAfterTargetStateChange(this.this$0, (Continuation) this) != r0) goto L20;
            return r0;
        L12:
            if (Intrinsics.areEqual(r9, this.this$0.getTargetState()) == false) goto L14;
            r10 = -5.0f;
            goto L15
        L14:
            r10 = -3.0f;
            goto L15
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.SeekableTransitionState$waitForComposition$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {0, 1}, l = {544, 2169}, m = "waitForComposition", n = {"expectedState", "expectedState"}, s = {"L$0", "L$0"})
    static final class C00921 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ SeekableTransitionState<S> this$0;

        C00921(SeekableTransitionState<S> r1, Continuation<? super C00921> r2) {
            this.this$0 = r1;
            super(r2);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return SeekableTransitionState.access$waitForComposition(this.this$0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.SeekableTransitionState$waitForCompositionAfterTargetStateChange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {0, 1}, l = {520, 2169}, m = "waitForCompositionAfterTargetStateChange", n = {"expectedState", "expectedState"}, s = {"L$0", "L$0"})
    static final class C00931 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ SeekableTransitionState<S> this$0;

        C00931(SeekableTransitionState<S> r1, Continuation<? super C00931> r2) {
            this.this$0 = r1;
            super(r2);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return SeekableTransitionState.access$waitForCompositionAfterTargetStateChange(this.this$0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$02t-c0ZF0QwuFFSmc6zHHUqV5Rg, reason: not valid java name */
    public static /* synthetic */ Unit m271$r8$lambda$02tc0ZF0QwuFFSmc6zHHUqV5Rg(SeekableTransitionState r0, long r1) {
        return animateOneFrameLambda$lambda$4(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$0CZG0xL4tdr4uI3D7yAhoz4fSvQ(SeekableTransitionState r0) {
        return recalculateTotalDurationNanos$lambda$0(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$zzALMgfYZsY_v16FDrzd8JOO_Fc(SeekableTransitionState r0, long r1) {
        return firstFrameLambda$lambda$1(r0, r1);
    }

    public SeekableTransitionState(S r5) {
        super(null);
        this.targetState$delegate = SnapshotStateKt.mutableStateOf$default(r5, null, 2, null);
        this.currentState$delegate = SnapshotStateKt.mutableStateOf$default(r5, null, 2, null);
        this.composedTargetState = r5;
        this.recalculateTotalDurationNanos = new SeekableTransitionState$$ExternalSyntheticLambda0(this);
        this.fraction$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.compositionContinuationMutex = MutexKt.Mutex$default(false, 1, null);
        this.mutatorMutex = new MutatorMutex();
        this.lastFrameTimeNanos = Long.MIN_VALUE;
        this.initialValueAnimations = new MutableObjectList(0, 1, null);
        this.firstFrameLambda = new SeekableTransitionState$$ExternalSyntheticLambda1(this);
        this.animateOneFrameLambda = new SeekableTransitionState$$ExternalSyntheticLambda2(this);
    }

    public static final /* synthetic */ Object access$animateOneFrame(SeekableTransitionState r0, Continuation r1) {
        return r0.animateOneFrame(r1);
    }

    public static final /* synthetic */ Object access$doOneFrame(SeekableTransitionState r0, Continuation r1) {
        return r0.doOneFrame(r1);
    }

    public static final /* synthetic */ void access$endAllAnimations(SeekableTransitionState r0) {
        r0.endAllAnimations();
    }

    public static final /* synthetic */ Companion access$getCompanion$p() {
        return Companion;
    }

    public static final /* synthetic */ SeekingAnimationState access$getCurrentAnimation$p(SeekableTransitionState r0) {
        return r0.currentAnimation;
    }

    public static final /* synthetic */ MutableObjectList access$getInitialValueAnimations$p(SeekableTransitionState r0) {
        return r0.initialValueAnimations;
    }

    public static final /* synthetic */ AnimationVector1D access$getTarget1$cp() {
        return Target1;
    }

    public static final /* synthetic */ AnimationVector1D access$getZeroVelocity$cp() {
        return ZeroVelocity;
    }

    public static final /* synthetic */ void access$moveAnimationToInitialState(SeekableTransitionState r0) {
        r0.moveAnimationToInitialState();
    }

    public static final /* synthetic */ Object access$runAnimations(SeekableTransitionState r0, Continuation r1) {
        return r0.runAnimations(r1);
    }

    public static final /* synthetic */ void access$seekToFraction(SeekableTransitionState r0) {
        r0.seekToFraction();
    }

    public static final /* synthetic */ void access$setCurrentAnimation$p(SeekableTransitionState r0, SeekingAnimationState r1) {
        r0.currentAnimation = r1;
    }

    public static final /* synthetic */ void access$setFraction(SeekableTransitionState r0, float r1) {
        r0.setFraction(r1);
    }

    public static final /* synthetic */ void access$setLastFrameTimeNanos$p(SeekableTransitionState r0, long r1) {
        r0.lastFrameTimeNanos = r1;
    }

    public static final /* synthetic */ Object access$waitForComposition(SeekableTransitionState r0, Continuation r1) {
        return r0.waitForComposition(r1);
    }

    public static final /* synthetic */ Object access$waitForCompositionAfterTargetStateChange(SeekableTransitionState r0, Continuation r1) {
        return r0.waitForCompositionAfterTargetStateChange(r1);
    }

    @Override // androidx.compose.animation.core.TransitionState
    public S getTargetState() {
        return (S) this.targetState$delegate.getValue();
    }

    @Override // androidx.compose.animation.core.TransitionState
    public void setTargetState$animation_core(S r1) {
        this.targetState$delegate.setValue(r1);
    }

    @Override // androidx.compose.animation.core.TransitionState
    public S getCurrentState() {
        return (S) this.currentState$delegate.getValue();
    }

    @Override // androidx.compose.animation.core.TransitionState
    public void setCurrentState$animation_core(S r1) {
        this.currentState$delegate.setValue(r1);
    }

    public final S getComposedTargetState$animation_core() {
        return this.composedTargetState;
    }

    public final void setComposedTargetState$animation_core(S r1) {
        this.composedTargetState = r1;
    }

    public final long getTotalDurationNanos$animation_core() {
        return this.totalDurationNanos;
    }

    public final void setTotalDurationNanos$animation_core(long r1) {
        this.totalDurationNanos = r1;
    }

    private static final Unit recalculateTotalDurationNanos$lambda$0(SeekableTransitionState r2) {
        Transition<S> r0 = r2.transition;
        if (r0 == null) goto L5;
        long r1 = r0.getTotalDurationNanos();
    L6:
        r2.totalDurationNanos = r1;
        return Unit.INSTANCE;
    L5:
        r1 = 0;
        goto L6
    }

    private final void setFraction(float r1) {
        this.fraction$delegate.setFloatValue(r1);
    }

    public final float getFraction() {
        return this.fraction$delegate.getFloatValue();
    }

    public final CancellableContinuation<S> getCompositionContinuation$animation_core() {
        return this.compositionContinuation;
    }

    public final void setCompositionContinuation$animation_core(CancellableContinuation<? super S> r1) {
        this.compositionContinuation = r1;
    }

    public final Mutex getCompositionContinuationMutex$animation_core() {
        return this.compositionContinuationMutex;
    }

    private static final Unit firstFrameLambda$lambda$1(SeekableTransitionState r0, long r1) {
        r0.lastFrameTimeNanos = r1;
        return Unit.INSTANCE;
    }

    private static final Unit animateOneFrameLambda$lambda$4(SeekableTransitionState r9, long r10) {
        long r0 = r10 - r9.lastFrameTimeNanos;
        r9.lastFrameTimeNanos = r10;
        long r11 = MathKt.roundToLong(r0 / ((double) r9.durationScale));
        if (r9.initialValueAnimations.isNotEmpty() == false) goto L18;
        MutableObjectList<SeekingAnimationState> r1 = r9.initialValueAnimations;
        Object[] r2 = r1.content;
        int r3 = r1._size;
        int r4 = 0;
        int r5 = 0;
    L5:
        if (r5 >= r3) goto L7;
        SeekingAnimationState r6 = (SeekingAnimationState) r2[r5];
        r9.recalculateAnimationValue(r6, r11);
        r6.setComplete(true);
        r5 = r5 + 1;
        goto L5
    L7:
        Transition<S> r7 = r9.transition;
        if (r7 == null) goto L10;
        r7.updateInitialValues$animation_core();
    L10:
        MutableObjectList<SeekingAnimationState> r8 = r9.initialValueAnimations;
        int r12 = r8._size;
        Object[] r13 = r8.content;
        IntRange r14 = RangesKt.until(0, r8._size);
        int r15 = r14.getFirst();
        int r16 = r14.getLast();
        if (r15 > r16) goto L17;
    L12:
        r13[r15 - r4] = r13[r15];
        if (((SeekingAnimationState) r13[r15]).isComplete() == false) goto L15;
        r4 = r4 + 1;
    L15:
        if (r15 == r16) goto L17;
        r15 = r15 + 1;
    L17:
        ArraysKt.fill(r13, null, r12 - r4, r12);
        r8._size -= r4;
    L18:
        SeekingAnimationState r17 = r9.currentAnimation;
        if (r17 == null) goto L25;
        r17.setDurationNanos(r9.totalDurationNanos);
        r9.recalculateAnimationValue(r17, r11);
        r9.setFraction(r17.getValue());
        if (r17.getValue() != 1.0f) goto L23;
        r9.currentAnimation = null;
    L23:
        r9.seekToFraction();
    L25:
        return Unit.INSTANCE;
    }

    private final void endAllAnimations() {
        Transition<S> r0 = this.transition;
        if (r0 == null) goto L5;
        r0.clearInitialAnimations$animation_core();
    L5:
        this.initialValueAnimations.clear();
        if (this.currentAnimation == null) goto L9;
        this.currentAnimation = null;
        setFraction(1.0f);
        seekToFraction();
        return;
    }

    private final Object runAnimations(Continuation<? super Unit> r10) {
        if ((r10 instanceof AnonymousClass1) == false) goto L7;
        AnonymousClass1 r0 = (AnonymousClass1) r10;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r11 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L16;
        if (r2 == 1) goto L15;
        if (r2 == 2) goto L15;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        ResultKt.throwOnFailure(r11);
    L32:
        if (this.initialValueAnimations.isNotEmpty() == false) goto L34;
    L38:
        r0.label = 2;
        if (animateOneFrame(r0) != r1) goto L32;
    L40:
        return r1;
    L34:
        if (this.currentAnimation != null) goto L38;
        this.lastFrameTimeNanos = Long.MIN_VALUE;
        return Unit.INSTANCE;
    L16:
        ResultKt.throwOnFailure(r11);
        if (this.initialValueAnimations.isEmpty() == false) goto L23;
        if (this.currentAnimation != null) goto L23;
        return Unit.INSTANCE;
    L23:
        if (SuspendAnimationKt.getDurationScale(r0.getContext()) != 0.0f) goto L27;
        endAllAnimations();
        this.lastFrameTimeNanos = Long.MIN_VALUE;
        return Unit.INSTANCE;
    L27:
        if (this.lastFrameTimeNanos != Long.MIN_VALUE) goto L32;
        Function1<Long, Unit> r12 = this.firstFrameLambda;
        r0.label = 1;
        if (MonotonicFrameClockKt.withFrameNanos(r12, r0) != r1) goto L32;
    L7:
        r0 = new AnonymousClass1(this, r10);
        goto L8
    }

    private final Object doOneFrame(Continuation<? super Unit> r5) {
        if (this.lastFrameTimeNanos != Long.MIN_VALUE) goto L9;
        Object r4 = MonotonicFrameClockKt.withFrameNanos(this.firstFrameLambda, r5);
        if (r4 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L8;
        return r4;
    L8:
        return Unit.INSTANCE;
    L9:
        Object r6 = animateOneFrame(r5);
        if (r6 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L13;
        return r6;
    L13:
        return Unit.INSTANCE;
    }

    private final Object animateOneFrame(Continuation<? super Unit> r3) {
        float r0 = SuspendAnimationKt.getDurationScale(r3.getContext());
        if (r0 > 0.0f) goto L6;
        endAllAnimations();
        return Unit.INSTANCE;
    L6:
        this.durationScale = r0;
        Object r2 = MonotonicFrameClockKt.withFrameNanos(this.animateOneFrameLambda, r3);
        if (r2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L10;
        return r2;
    L10:
        return Unit.INSTANCE;
    }

    private final void recalculateAnimationValue(SeekingAnimationState r9, long r10) {
        long r3 = r9.getProgressNanos() + r10;
        r9.setProgressNanos(r3);
        long r11 = r9.getAnimationSpecDuration();
        if (r3 < r11) goto L6;
        r9.setValue(1.0f);
        return;
    L6:
        VectorizedAnimationSpec<AnimationVector1D> r2 = r9.getAnimationSpec();
        if (r2 == null) goto L13;
        AnimationVector1D r5 = r9.getStart();
        AnimationVector1D r6 = Target1;
        AnimationVector1D r12 = r9.getInitialVelocity();
        if (r12 != null) goto L11;
        r12 = ZeroVelocity;
    L11:
        r9.setValue(RangesKt.coerceIn(((AnimationVector1D) r2.getValueFromNanos(r3, r5, r6, r12)).get$animation_core(0), 0.0f, 1.0f));
        return;
    L13:
        float r1 = r3 / r11;
        r9.setValue((r9.getStart().get$animation_core(0) * (1 - r1)) + (r1 * 1.0f));
    }

    public final Object snapTo(S r7, Continuation<? super Unit> r8) {
        Transition<S> r0 = this.transition;
        if (r0 != null) goto L7;
        return Unit.INSTANCE;
    L7:
        if (Intrinsics.areEqual(getCurrentState(), r7) == true) goto L9;
    L12:
        Object r6 = MutatorMutex.mutate$default(this.mutatorMutex, null, new C00912(this, r7, r0, null), r8, 1, null);
        if (r6 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L16;
        return r6;
    L16:
        return Unit.INSTANCE;
    L9:
        if (Intrinsics.areEqual(getTargetState(), r7) == false) goto L12;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object seekTo$default(SeekableTransitionState r0, float r1, Object r2, Continuation r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = r0.getTargetState();
    L6:
        return r0.seekTo(r1, r2, r3);
    }

    public final Object seekTo(float r13, S r14, Continuation<? super Unit> r15) {
        boolean r1 = false;
        if (0.0f <= r13) goto L5;
    L7:
        if (r1 == true) goto L9;
        PreconditionsKt.throwIllegalArgumentException("Expecting fraction between 0 and 1. Got " + r13);
    L9:
        Transition<S> r5 = this.transition;
        if (r5 == null) goto L12;
        Object r12 = MutatorMutex.mutate$default(this.mutatorMutex, null, new AnonymousClass3(r14, getTargetState(), this, r5, r13, null), r15, 1, null);
        if (r12 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L17;
        return r12;
    L17:
        return Unit.INSTANCE;
    L12:
        return Unit.INSTANCE;
    L5:
        if (r13 > 1.0f) goto L7;
        r1 = true;
        goto L7
    }

    private final Object waitForCompositionAfterTargetStateChange(Continuation<? super Unit> r7) {
        if ((r7 instanceof C00931) == false) goto L7;
        C00931 r0 = (C00931) r7;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r8 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L16;
        if (r2 == 1) goto L15;
        if (r2 != 2) goto L14;
        Object r3 = r0.L$0;
        ResultKt.throwOnFailure(r8);
    L29:
        if (Intrinsics.areEqual(r8, r3) == true) goto L31;
        this.lastFrameTimeNanos = Long.MIN_VALUE;
        throw new CancellationException("snapTo() was canceled because state was changed to " + r8 + " instead of " + r3);
    L31:
        return Unit.INSTANCE;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        Object r4 = r0.L$0;
        ResultKt.throwOnFailure(r8);
        Object r9 = r4;
    L20:
        if (Intrinsics.areEqual(r9, this.composedTargetState) == false) goto L22;
        Mutex.DefaultImpls.unlock$default(this.compositionContinuationMutex, null, 1, null);
        goto L31
    L22:
        r0.L$0 = r9;
        r0.label = 2;
        Continuation r5 = (Continuation) r0;
        CancellableContinuationImpl r6 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(r5), 1);
        r6.initCancellability();
        setCompositionContinuation$animation_core((CancellableContinuation) r6);
        Mutex.DefaultImpls.unlock$default(getCompositionContinuationMutex$animation_core(), null, 1, null);
        Object r10 = r6.getResult();
        if (r10 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L25;
        DebugProbesKt.probeCoroutineSuspended(r5);
    L25:
        if (r10 != r1) goto L27;
    L26:
        return r1;
    L27:
        r3 = r9;
        r8 = r10;
        goto L29
    L16:
        ResultKt.throwOnFailure(r8);
        r9 = getTargetState();
        Mutex r11 = this.compositionContinuationMutex;
        r0.L$0 = r9;
        r0.label = 1;
        if (Mutex.DefaultImpls.lock$default(r11, null, r0, 1, null) != r1) goto L20;
    L7:
        r0 = new C00931(this, r7);
        goto L8
    }

    private final Object waitForComposition(Continuation<? super Unit> r7) {
        if ((r7 instanceof C00921) == false) goto L7;
        C00921 r0 = (C00921) r7;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r8 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L16;
        if (r2 == 1) goto L15;
        if (r2 != 2) goto L14;
        Object r3 = r0.L$0;
        ResultKt.throwOnFailure(r8);
    L26:
        if (Intrinsics.areEqual(r8, r3) == true) goto L28;
        this.lastFrameTimeNanos = Long.MIN_VALUE;
        throw new CancellationException("targetState while waiting for composition");
    L28:
        return Unit.INSTANCE;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        Object r4 = r0.L$0;
        ResultKt.throwOnFailure(r8);
        Object r9 = r4;
    L19:
        r0.L$0 = r9;
        r0.label = 2;
        Continuation r5 = (Continuation) r0;
        CancellableContinuationImpl r6 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(r5), 1);
        r6.initCancellability();
        setCompositionContinuation$animation_core((CancellableContinuation) r6);
        Mutex.DefaultImpls.unlock$default(getCompositionContinuationMutex$animation_core(), null, 1, null);
        Object r10 = r6.getResult();
        if (r10 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L22;
        DebugProbesKt.probeCoroutineSuspended(r5);
    L22:
        if (r10 != r1) goto L24;
    L23:
        return r1;
    L24:
        r3 = r9;
        r8 = r10;
        goto L26
    L16:
        ResultKt.throwOnFailure(r8);
        r9 = getTargetState();
        Mutex r11 = this.compositionContinuationMutex;
        r0.L$0 = r9;
        r0.label = 1;
        if (Mutex.DefaultImpls.lock$default(r11, null, r0, 1, null) != r1) goto L19;
    L7:
        r0 = new C00921(this, r7);
        goto L8
    }

    private final void moveAnimationToInitialState() {
        Transition<S> r0 = this.transition;
        if (r0 != null) goto L5;
        return;
    L5:
        SeekingAnimationState r1 = this.currentAnimation;
        if (r1 == null) goto L8;
    L17:
        if (r1 == null) goto L19;
        r1.setDurationNanos(this.totalDurationNanos);
        this.initialValueAnimations.add(r1);
        r0.setInitialAnimations$animation_core(r1);
    L19:
        this.currentAnimation = null;
        return;
    L8:
        if (this.totalDurationNanos > 0) goto L10;
    L16:
        r1 = null;
        goto L17
    L10:
        if (getFraction() == 1.0f) goto L16;
        if (Intrinsics.areEqual(getCurrentState(), getTargetState()) == true) goto L16;
        r1 = new SeekingAnimationState();
        r1.setValue(getFraction());
        long r3 = this.totalDurationNanos;
        r1.setDurationNanos(r3);
        r1.setAnimationSpecDuration(MathKt.roundToLong(r3 * (1.0d - ((double) getFraction()))));
        r1.getStart().set$animation_core(0, getFraction());
        goto L17
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object animateTo$default(SeekableTransitionState r0, Object r1, FiniteAnimationSpec r2, Continuation r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.getTargetState();
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = null;
    L9:
        return r0.animateTo(r1, r2, r3);
    }

    public final Object animateTo(S r8, FiniteAnimationSpec<Float> r9, Continuation<? super Unit> r10) {
        Transition<S> r1 = this.transition;
        if (r1 == null) goto L5;
        Object r7 = MutatorMutex.mutate$default(this.mutatorMutex, null, new AnonymousClass2(r1, this, r8, r9, null), r10, 1, null);
        if (r7 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L10;
        return r7;
    L10:
        return Unit.INSTANCE;
    L5:
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.animation.core.TransitionState
    public void transitionConfigured$animation_core(Transition<S> r3) {
        Transition<S> r0 = this.transition;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L11;
        PreconditionsKt.throwIllegalStateException("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.transition + ", new instance: " + r3);
    L11:
        this.transition = r3;
        return;
    L5:
        if (Intrinsics.areEqual(r3, r0) == true) goto L8;
        r1 = false;
        goto L9
    }

    @Override // androidx.compose.animation.core.TransitionState
    public void transitionRemoved$animation_core() {
        this.transition = null;
        TransitionKt.getSeekableStateObserver().clear(this);
    }

    public final void observeTotalDuration$animation_core() {
        TransitionKt.getSeekableStateObserver().observeReads(this, TransitionKt.access$getSeekableTransitionStateTotalDurationChanged$p(), this.recalculateTotalDurationNanos);
    }

    public final void onTotalDurationChanged$animation_core() {
        long r0 = this.totalDurationNanos;
        observeTotalDuration$animation_core();
        long r2 = this.totalDurationNanos;
        if (r0 == r2) goto L18;
        SeekingAnimationState r1 = this.currentAnimation;
        if (r1 == null) goto L15;
        long r3 = r1.getProgressNanos();
        long r4 = this.totalDurationNanos;
        if (r3 <= r4) goto L10;
        endAllAnimations();
        return;
    L10:
        r1.setDurationNanos(r4);
        if (r1.getAnimationSpec() != null) goto L19;
        r1.setAnimationSpecDuration(MathKt.roundToLong((1.0d - ((double) r1.getStart().get$animation_core(0))) * this.totalDurationNanos));
        return;
    L19:
        return;
    L15:
        if (r2 == 0) goto L20;
        seekToFraction();
        return;
    L20:
        return;
    }

    private final void seekToFraction() {
        Transition<S> r0 = this.transition;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.seekAnimations$animation_core(MathKt.roundToLong(((double) getFraction()) * r0.getTotalDurationNanos()));
    }

    static {
        Companion = new Companion(null);
        $stable = 8;
        ZeroVelocity = new AnimationVector1D(0.0f);
        Target1 = new AnimationVector1D(1.0f);
    }
}
