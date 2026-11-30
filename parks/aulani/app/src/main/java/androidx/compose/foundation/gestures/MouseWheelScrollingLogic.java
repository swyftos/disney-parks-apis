package androidx.compose.foundation.gestures;

import androidx.autofill.HintConstants;
import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Velocity;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: compiled from: MouseWheelScrollable.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001SBR\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00121\u0010\u0006\u001a-\b\u0001\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ%\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\f\u0010 \u001a\u00020\r*\u00020\u0016H\u0002J\u000e\u0010'\u001a\u00020\r2\u0006\u0010(\u001a\u00020)J;\u0010*\u001a\u00020\r*\u00020\u00032'\u0010+\u001a#\b\u0001\u0012\u0004\u0012\u00020,\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\u0002\b-H\u0082@¢\u0006\u0002\u0010.J\u001f\u0010/\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0002¢\u0006\u0004\b0\u00101J\u0014\u00102\u001a\u0004\u0018\u00010#*\b\u0012\u0004\u0012\u00020#0\"H\u0002J\u0018\u00103\u001a\u00020#*\b\u0012\u0004\u0012\u00020#0\"H\u0082@¢\u0006\u0002\u00104J$\u00105\u001a\b\u0012\u0004\u0012\u0002H706\"\u0004\b\u0000\u001072\u000e\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H709H\u0002J\u001b\u0010:\u001a\u00020\u001e*\u00020\u00032\u0006\u0010;\u001a\u00020<H\u0002¢\u0006\u0004\b=\u0010>J\u0010\u0010A\u001a\u00020\r2\u0006\u0010;\u001a\u00020#H\u0002J*\u0010B\u001a\u00020\r*\u00020\u00032\u0006\u0010;\u001a\u00020#2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020DH\u0082@¢\u0006\u0002\u0010FJY\u0010G\u001a\u00020\r*\u00020,2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020J0I2\u0006\u0010K\u001a\u00020D2\u0006\u0010L\u001a\u00020M2!\u0010N\u001a\u001d\u0012\u0013\u0012\u00110D¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(P\u0012\u0004\u0012\u00020\u001e0OH\u0082@¢\u0006\u0002\u0010QJ\u0014\u0010B\u001a\u00020D*\u00020,2\u0006\u0010R\u001a\u00020DH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R;\u0010\u0006\u001a-\b\u0001\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u001d\u001a\u00020\u001e*\u00020\u00168Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001fR\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020@X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006T"}, d2 = {"Landroidx/compose/foundation/gestures/MouseWheelScrollingLogic;", "", "scrollingLogic", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "mouseWheelScrollConfig", "Landroidx/compose/foundation/gestures/ScrollConfig;", "onScrollStopped", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/Velocity;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "velocity", "Lkotlin/coroutines/Continuation;", "", "density", "Landroidx/compose/ui/unit/Density;", "<init>", "(Landroidx/compose/foundation/gestures/ScrollingLogic;Landroidx/compose/foundation/gestures/ScrollConfig;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/unit/Density;)V", "Lkotlin/jvm/functions/Function2;", "updateDensity", "onPointerEvent", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "isConsumed", "", "(Landroidx/compose/ui/input/pointer/PointerEvent;)Z", "consume", "channel", "Lkotlinx/coroutines/channels/Channel;", "Landroidx/compose/foundation/gestures/MouseWheelScrollingLogic$MouseWheelScrollDelta;", "isScrolling", "receivingMouseWheelEventsJob", "Lkotlinx/coroutines/Job;", "startReceivingMouseWheelEvents", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "userScroll", "block", "Landroidx/compose/foundation/gestures/NestedScrollScope;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/gestures/ScrollingLogic;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onMouseWheel", "onMouseWheel-O0kMr_c", "(Landroidx/compose/ui/input/pointer/PointerEvent;J)Z", "sumOrNull", "busyReceive", "(Lkotlinx/coroutines/channels/Channel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "untilNull", "Lkotlin/sequences/Sequence;", "E", "builderAction", "Lkotlin/Function0;", "canConsumeDelta", "scrollDelta", "Landroidx/compose/ui/geometry/Offset;", "canConsumeDelta-Uv8p0NA", "(Landroidx/compose/foundation/gestures/ScrollingLogic;J)Z", "velocityTracker", "Landroidx/compose/foundation/gestures/MouseWheelVelocityTracker;", "trackVelocity", "dispatchMouseWheelScroll", "threshold", "", "speed", "(Landroidx/compose/foundation/gestures/ScrollingLogic;Landroidx/compose/foundation/gestures/MouseWheelScrollingLogic$MouseWheelScrollDelta;FFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateMouseWheelScroll", "animationState", "Landroidx/compose/animation/core/AnimationState;", "Landroidx/compose/animation/core/AnimationVector1D;", "targetValue", "durationMillis", "", "shouldCancelAnimation", "Lkotlin/Function1;", "lastValue", "(Landroidx/compose/foundation/gestures/NestedScrollScope;Landroidx/compose/animation/core/AnimationState;FILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "MouseWheelScrollDelta", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MouseWheelScrollingLogic {
    public static final int $stable = 8;
    private final Channel<MouseWheelScrollDelta> channel;
    private Density density;
    private boolean isScrolling;
    private final ScrollConfig mouseWheelScrollConfig;
    private final Function2<Velocity, Continuation<? super Unit>, Object> onScrollStopped;
    private Job receivingMouseWheelEventsJob;
    private final ScrollingLogic scrollingLogic;
    private final MouseWheelVelocityTracker velocityTracker;

    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000H\u0086\u0002J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J.\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/gestures/MouseWheelScrollingLogic$MouseWheelScrollDelta;", "", "value", "Landroidx/compose/ui/geometry/Offset;", "timeMillis", "", "shouldApplyImmediately", "", "<init>", "(JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getValue-F1C5BW0", "()J", "J", "getTimeMillis", "getShouldApplyImmediately", "()Z", "plus", "other", "component1", "component1-F1C5BW0", "component2", "component3", "copy", "copy-9KIMszo", "(JJZ)Landroidx/compose/foundation/gestures/MouseWheelScrollingLogic$MouseWheelScrollDelta;", "equals", "hashCode", "", "toString", "", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class MouseWheelScrollDelta {
        private final boolean shouldApplyImmediately;
        private final long timeMillis;
        private final long value;

        public /* synthetic */ MouseWheelScrollDelta(long r1, long r3, boolean r5, DefaultConstructorMarker r6) {
            this(r1, r3, r5);
        }

        /* JADX INFO: renamed from: copy-9KIMszo$default, reason: not valid java name */
        public static /* synthetic */ MouseWheelScrollDelta m656copy9KIMszo$default(MouseWheelScrollDelta r6, long r7, long r9, boolean r11, int r12, Object r13) {
            if ((r12 & 1) == 0) goto L5;
            r7 = r6.value;
        L5:
            long r1 = r7;
            if ((r12 & 2) == 0) goto L8;
            r9 = r6.timeMillis;
        L8:
            long r3 = r9;
            if ((r12 & 4) == 0) goto L12;
            r11 = r6.shouldApplyImmediately;
        L12:
            return r6.m658copy9KIMszo(r1, r3, r11);
        }

        /* JADX INFO: renamed from: component1-F1C5BW0, reason: not valid java name */
        public final long m657component1F1C5BW0() {
            return this.value;
        }

        public final long component2() {
            return this.timeMillis;
        }

        public final boolean component3() {
            return this.shouldApplyImmediately;
        }

        /* JADX INFO: renamed from: copy-9KIMszo, reason: not valid java name */
        public final MouseWheelScrollDelta m658copy9KIMszo(long r8, long r10, boolean r12) {
            return new MouseWheelScrollDelta(r8, r10, r12, null);
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof MouseWheelScrollDelta) == true) goto L8;
            return false;
        L8:
            MouseWheelScrollDelta r9 = (MouseWheelScrollDelta) r8;
            if (Offset.equals-impl0(this.value, r9.value) == true) goto L12;
            return false;
        L12:
            if (this.timeMillis == r9.timeMillis) goto L15;
            return false;
        L15:
            if (this.shouldApplyImmediately == r9.shouldApplyImmediately) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            return (((Offset.hashCode-impl(this.value) * 31) + Long.hashCode(this.timeMillis)) * 31) + Boolean.hashCode(this.shouldApplyImmediately);
        }

        public String toString() {
            return "MouseWheelScrollDelta(value=" + Offset.toString-impl(this.value) + ", timeMillis=" + this.timeMillis + ", shouldApplyImmediately=" + this.shouldApplyImmediately + ')';
        }

        private MouseWheelScrollDelta(long r1, long r3, boolean r5) {
            this.value = r1;
            this.timeMillis = r3;
            this.shouldApplyImmediately = r5;
        }

        /* JADX INFO: renamed from: getValue-F1C5BW0, reason: not valid java name */
        public final long m659getValueF1C5BW0() {
            return this.value;
        }

        public final long getTimeMillis() {
            return this.timeMillis;
        }

        public final boolean getShouldApplyImmediately() {
            return this.shouldApplyImmediately;
        }

        public final MouseWheelScrollDelta plus(MouseWheelScrollDelta r8) {
            return new MouseWheelScrollDelta(Offset.plus-MK-Hz9U(this.value, r8.value), Math.max(this.timeMillis, r8.timeMillis), this.shouldApplyImmediately, null);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.MouseWheelScrollingLogic$busyReceive$2, reason: invalid class name */
    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroidx/compose/foundation/gestures/MouseWheelScrollingLogic$MouseWheelScrollDelta;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$busyReceive$2", f = "MouseWheelScrollable.kt", i = {0}, l = {170}, m = "invokeSuspend", n = {"job"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MouseWheelScrollDelta>, Object> {
        final /* synthetic */ Channel<MouseWheelScrollDelta> $this_busyReceive;
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Channel<MouseWheelScrollDelta> r1, Continuation<? super AnonymousClass2> r2) {
            this.$this_busyReceive = r1;
            super(2, r2);
        }

        public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
            Continuation<Unit> r0 = new AnonymousClass2(this.$this_busyReceive, r3);
            r0.L$0 = r2;
            return r0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((CoroutineScope) r1, (Continuation) r2);
        }

        public final Object invoke(CoroutineScope r1, Continuation<? super MouseWheelScrollDelta> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object r12) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L12;
            if (r1 != 1) goto L11;
            Job r11 = (Job) this.L$0;
            ResultKt.throwOnFailure(r12);     // Catch: Throwable -> L8
        L17:
            MouseWheelScrollDelta r13 = (MouseWheelScrollDelta) r12;     // Catch: Throwable -> L8
            Job.DefaultImpls.cancel$default(r11, null, 1, null);
            return r13;
        L8:
            th = move-exception;
            Throwable r14 = th;
        L22:
            Job.DefaultImpls.cancel$default(r11, null, 1, null);
            throw r14;
        L11:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L12:
            ResultKt.throwOnFailure(r12);
            Job r15 = BuildersKt.launch$default((CoroutineScope) this.L$0, null, null, new MouseWheelScrollingLogic$busyReceive$2$job$1(null), 3, null);
            this.L$0 = r15;     // Catch: Throwable -> L20
            this.label = 1;     // Catch: Throwable -> L20
            Object r16 = this.$this_busyReceive.receive((Continuation) this);     // Catch: Throwable -> L20
            if (r16 != r0) goto L16;
            return r0;
        L16:
            r12 = r16;
            r11 = r15;
        L20:
            th = move-exception;
            r14 = th;
            r11 = r15;
            goto L22
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$1, reason: invalid class name */
    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic", f = "MouseWheelScrollable.kt", i = {0, 0, 0}, l = {244, 295}, m = "dispatchMouseWheelScroll", n = {"$this$dispatchMouseWheelScroll", "targetValue", "speed"}, s = {"L$0", "L$1", "F$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ MouseWheelScrollingLogic this$0;

        AnonymousClass1(MouseWheelScrollingLogic r1, Continuation<? super AnonymousClass1> r2) {
            this.this$0 = r1;
            super(r2);
        }

        public final Object invokeSuspend(Object r7) {
            this.result = r7;
            this.label |= Integer.MIN_VALUE;
            return MouseWheelScrollingLogic.access$dispatchMouseWheelScroll(this.this$0, null, null, 0.0f, 0.0f, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$3, reason: invalid class name */
    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/NestedScrollScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$3", f = "MouseWheelScrollable.kt", i = {0, 0, 1, 1, 1, 2, 2}, l = {253, 266, 283}, m = "invokeSuspend", n = {"$this$userScroll", "requiredAnimation", "$this$userScroll", "requiredAnimation", "durationMillis", "$this$userScroll", "requiredAnimation"}, s = {"L$0", "L$1", "L$0", "L$1", "I$0", "L$0", "L$1"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<NestedScrollScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<AnimationState<Float, AnimationVector1D>> $animationState;
        final /* synthetic */ float $speed;
        final /* synthetic */ Ref.ObjectRef<MouseWheelScrollDelta> $targetScrollDelta;
        final /* synthetic */ Ref.FloatRef $targetValue;
        final /* synthetic */ ScrollingLogic $this_dispatchMouseWheelScroll;
        final /* synthetic */ float $threshold;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ MouseWheelScrollingLogic this$0;

        public static /* synthetic */ boolean $r8$lambda$tX_Q6kFJEcDJAuOkN6ez5M_IY0E(MouseWheelScrollingLogic r0, Ref.ObjectRef r1, Ref.FloatRef r2, ScrollingLogic r3, Ref.BooleanRef r4, float r5) {
            return invokeSuspend$lambda$0(r0, r1, r2, r3, r4, r5);
        }

        AnonymousClass3(Ref.FloatRef r1, Ref.ObjectRef<AnimationState<Float, AnimationVector1D>> r2, Ref.ObjectRef<MouseWheelScrollDelta> r3, float r4, MouseWheelScrollingLogic r5, float r6, ScrollingLogic r7, Continuation<? super AnonymousClass3> r8) {
            this.$targetValue = r1;
            this.$animationState = r2;
            this.$targetScrollDelta = r3;
            this.$threshold = r4;
            this.this$0 = r5;
            this.$speed = r6;
            this.$this_dispatchMouseWheelScroll = r7;
            super(2, r8);
        }

        public final Continuation<Unit> create(Object r10, Continuation<?> r11) {
            Continuation<Unit> r0 = new AnonymousClass3(this.$targetValue, this.$animationState, this.$targetScrollDelta, this.$threshold, this.this$0, this.$speed, this.$this_dispatchMouseWheelScroll, r11);
            r0.L$0 = r10;
            return r0;
        }

        public final Object invoke(NestedScrollScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((NestedScrollScope) r1, (Continuation) r2);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x012d -> B:14:0x0067). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0159 -> B:31:0x015a). Please report as a decompilation issue!!! */
        public final Object invokeSuspend(Object r26) {
            Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r2 = this.label;
            if (r2 == 0) goto L12;
            if (r2 == 1) goto L11;
            if (r2 == 2) goto L10;
            if (r2 != 3) goto L9;
            Ref.BooleanRef r3 = (Ref.BooleanRef) this.L$2;
            Ref.BooleanRef r6 = (Ref.BooleanRef) this.L$1;
            NestedScrollScope r7 = (NestedScrollScope) this.L$0;
            ResultKt.throwOnFailure(r26);
            final Ref.BooleanRef r14 = r3;
            NestedScrollScope r8 = r7;
            Object r4 = r26;
        L31:
            r14.element = ((Boolean) r4).booleanValue();
        L13:
            r14 = r6;
        L15:
            if (r14.element == false) goto L38;
            r14.element = false;
            float r5 = this.$targetValue.element - ((Number) ((AnimationState) this.$animationState.element).getValue()).floatValue();
            if (((MouseWheelScrollDelta) this.$targetScrollDelta.element).getShouldApplyImmediately() == false) goto L19;
        L32:
            MouseWheelScrollingLogic.access$dispatchMouseWheelScroll(this.this$0, r8, r5);
            this.L$0 = r8;
            this.L$1 = r14;
            this.L$2 = r14;
            this.label = 1;
            Object r9 = MouseWheelScrollingLogic.access$dispatchMouseWheelScroll$waitNextScrollDelta(this.this$0, this.$targetScrollDelta, this.$targetValue, this.$this_dispatchMouseWheelScroll, this.$animationState, 50, (Continuation) this);
            if (r9 != r1) goto L35;
        L34:
            return r1;
        L35:
            r6 = r14;
            r14.element = ((Boolean) r9).booleanValue();
            goto L13
        L19:
            if (Math.abs(r5) < this.$threshold) goto L32;
            float r10 = Math.signum(r5) * this.$threshold;
            MouseWheelScrollingLogic.access$dispatchMouseWheelScroll(this.this$0, r8, r10);
            Ref.ObjectRef<AnimationState<Float, AnimationVector1D>> r11 = this.$animationState;
            r11.element = AnimationStateKt.copy$default((AnimationState) r11.element, ((Number) ((AnimationState) this.$animationState.element).getValue()).floatValue() + r10, 0.0f, 0, 0, false, 30, null);
            int r12 = RangesKt.coerceAtMost(MathKt.roundToInt(Math.abs(this.$targetValue.element - ((Number) ((AnimationState) this.$animationState.element).getValue()).floatValue()) / this.$speed), 100);
            MouseWheelScrollingLogic r13 = this.this$0;
            AnimationState r15 = (AnimationState) this.$animationState.element;
            float r16 = this.$targetValue.element;
            final MouseWheelScrollingLogic r17 = this.this$0;
            final Ref.ObjectRef<MouseWheelScrollDelta> r18 = this.$targetScrollDelta;
            final Ref.FloatRef r19 = this.$targetValue;
            final ScrollingLogic r110 = this.$this_dispatchMouseWheelScroll;
            this.L$0 = r8;
            this.L$1 = r14;
            this.L$2 = null;
            this.I$0 = r12;
            this.label = 2;
            if (MouseWheelScrollingLogic.access$animateMouseWheelScroll(r13, r8, r15, r16, r12, new MouseWheelScrollingLogic$dispatchMouseWheelScroll$3$$ExternalSyntheticLambda0(r17, r18, r19, r110, r14), (Continuation) this) == r1) goto L34;
            int r20 = r12;
        L26:
            if (r14.element == true) goto L15;
            this.L$0 = r8;
            this.L$1 = r14;
            this.L$2 = r14;
            this.label = 3;
            r4 = MouseWheelScrollingLogic.access$dispatchMouseWheelScroll$waitNextScrollDelta(this.this$0, this.$targetScrollDelta, this.$targetValue, this.$this_dispatchMouseWheelScroll, this.$animationState, 50 - ((long) r20), (Continuation) this);
            if (r4 == r1) goto L34;
            r6 = r14;
            goto L31
        L38:
            return Unit.INSTANCE;
        L9:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L10:
            r20 = this.I$0;
            Ref.BooleanRef r21 = (Ref.BooleanRef) this.L$1;
            NestedScrollScope r22 = (NestedScrollScope) this.L$0;
            ResultKt.throwOnFailure(r26);
            r14 = r21;
            r8 = r22;
            goto L26
        L11:
            Ref.BooleanRef r23 = (Ref.BooleanRef) this.L$2;
            r6 = (Ref.BooleanRef) this.L$1;
            NestedScrollScope r24 = (NestedScrollScope) this.L$0;
            ResultKt.throwOnFailure(r26);
            r8 = r24;
            r23.element = ((Boolean) r26).booleanValue();
            goto L13
        L12:
            ResultKt.throwOnFailure(r26);
            NestedScrollScope r25 = (NestedScrollScope) this.L$0;
            r6 = new Ref.BooleanRef();
            r6.element = true;
            r8 = r25;
            goto L13
        }

        private static final boolean invokeSuspend$lambda$0(MouseWheelScrollingLogic r2, Ref.ObjectRef r3, Ref.FloatRef r4, ScrollingLogic r5, Ref.BooleanRef r6, float r7) {
            MouseWheelScrollDelta r0 = MouseWheelScrollingLogic.access$sumOrNull(r2, MouseWheelScrollingLogic.access$getChannel$p(r2));
            if (r0 == null) goto L5;
            MouseWheelScrollingLogic.access$trackVelocity(r2, r0);
            r3.element = ((MouseWheelScrollDelta) r3.element).plus(r0);
            r4.element = r5.m738toFloatk4lQ0M(r5.m736reverseIfNeededMKHz9U(((MouseWheelScrollDelta) r3.element).m659getValueF1C5BW0()));
            r6.element = !MouseWheelScrollableKt.access$isLowScrollingDelta(r4.element - r7);
        L5:
            if (r0 == null) goto L7;
            return true;
        L7:
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.MouseWheelScrollingLogic$startReceivingMouseWheelEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$startReceivingMouseWheelEvents$1", f = "MouseWheelScrollable.kt", i = {0, 1}, l = {107, 110}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    static final class C01191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MouseWheelScrollingLogic this$0;

        C01191(MouseWheelScrollingLogic r1, Continuation<? super C01191> r2) {
            this.this$0 = r1;
            super(2, r2);
        }

        public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
            Continuation<Unit> r0 = new C01191(this.this$0, r3);
            r0.L$0 = r2;
            return r0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((CoroutineScope) r1, (Continuation) r2);
        }

        public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0084 -> B:8:0x0016). Please report as a decompilation issue!!! */
        public final Object invokeSuspend(Object r13) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L16;
            if (r1 == 1) goto L11;
            if (r1 != 2) goto L10;
            CoroutineScope r2 = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(r13);     // Catch: Throwable -> L14
        L8:
            CoroutineScope r14 = r2;
        L17:
            if (JobKt.isActive(r14.getCoroutineContext()) == false) goto L26;
            this.L$0 = r14;     // Catch: Throwable -> L14
            this.label = 1;     // Catch: Throwable -> L14
            Object r3 = MouseWheelScrollingLogic.access$getChannel$p(this.this$0).receive((Continuation) this);     // Catch: Throwable -> L14
            if (r3 == r0) goto L25;
            r2 = r14;
            r13 = r3;
        L23:
            MouseWheelScrollDelta r7 = (MouseWheelScrollDelta) r13;     // Catch: Throwable -> L14
            float r8 = MouseWheelScrollingLogic.access$getDensity$p(this.this$0).toPx-0680j_4(MouseWheelScrollableKt.access$getAnimationThreshold$p());     // Catch: Throwable -> L14
            float r9 = MouseWheelScrollingLogic.access$getDensity$p(this.this$0).toPx-0680j_4(MouseWheelScrollableKt.access$getAnimationSpeed$p());     // Catch: Throwable -> L14
            MouseWheelScrollingLogic r5 = this.this$0;     // Catch: Throwable -> L14
            this.L$0 = r2;     // Catch: Throwable -> L14
            this.label = 2;     // Catch: Throwable -> L14
            if (MouseWheelScrollingLogic.access$dispatchMouseWheelScroll(r5, MouseWheelScrollingLogic.access$getScrollingLogic$p(r5), r7, r8, r9, (Continuation) this) != r0) goto L8;
        L25:
            return r0;
        L26:
            MouseWheelScrollingLogic.access$setReceivingMouseWheelEventsJob$p(this.this$0, null);
            return Unit.INSTANCE;
        L10:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L11:
            r2 = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(r13);     // Catch: Throwable -> L14
            goto L23
        L16:
            ResultKt.throwOnFailure(r13);
            r14 = (CoroutineScope) this.L$0;
        L14:
            th = move-exception;
            MouseWheelScrollingLogic.access$setReceivingMouseWheelEventsJob$p(this.this$0, null);
            throw th;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.MouseWheelScrollingLogic$untilNull$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "E", "Lkotlin/sequences/SequenceScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$untilNull$1", f = "MouseWheelScrollable.kt", i = {0}, l = {179}, m = "invokeSuspend", n = {"$this$sequence"}, s = {"L$0"})
    static final class C01201<E> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super E>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<E> $builderAction;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: Multi-variable type inference failed */
        C01201(Function0<? extends E> r1, Continuation<? super C01201> r2) {
            this.$builderAction = r1;
            super(2, r2);
        }

        public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
            Continuation<Unit> r0 = new C01201(this.$builderAction, r3);
            r0.L$0 = r2;
            return r0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((SequenceScope) r1, (Continuation) r2);
        }

        public final Object invoke(SequenceScope<? super E> r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0038 -> B:15:0x003c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003b -> B:15:0x003c). Please report as a decompilation issue!!! */
        public final Object invokeSuspend(Object r5) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            Object r2 = this.L$1;
            SequenceScope r3 = (SequenceScope) this.L$0;
            ResultKt.throwOnFailure(r5);
        L15:
            if (r2 == null) goto L17;
        L9:
            r2 = this.$builderAction.invoke();
            if (r2 == null) goto L14;
            this.L$0 = r3;
            this.L$1 = r2;
            this.label = 1;
            if (r3.yield(r2, this) != r0) goto L15;
            return r0;
        L14:
            r2 = null;
            goto L15
        L17:
            return Unit.INSTANCE;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            ResultKt.throwOnFailure(r5);
            r3 = (SequenceScope) this.L$0;
            goto L9
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.MouseWheelScrollingLogic$userScroll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic", f = "MouseWheelScrollable.kt", i = {}, l = {122}, m = "userScroll", n = {}, s = {})
    static final class C01211 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ MouseWheelScrollingLogic this$0;

        C01211(MouseWheelScrollingLogic r1, Continuation<? super C01211> r2) {
            this.this$0 = r1;
            super(r2);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return MouseWheelScrollingLogic.access$userScroll(this.this$0, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.MouseWheelScrollingLogic$userScroll$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MouseWheelScrollable.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$userScroll$2", f = "MouseWheelScrollable.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    static final class C01222 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<NestedScrollScope, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ ScrollingLogic $this_userScroll;
        int label;

        /* JADX WARN: Multi-variable type inference failed */
        C01222(ScrollingLogic r1, Function2<? super NestedScrollScope, ? super Continuation<? super Unit>, ? extends Object> r2, Continuation<? super C01222> r3) {
            this.$this_userScroll = r1;
            this.$block = r2;
            super(2, r3);
        }

        public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
            return new C01222(this.$this_userScroll, this.$block, r3);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((CoroutineScope) r1, (Continuation) r2);
        }

        public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object r6) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            ResultKt.throwOnFailure(r6);
        L12:
            return Unit.INSTANCE;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            ResultKt.throwOnFailure(r6);
            this.label = 1;
            if (this.$this_userScroll.scroll(MutatePriority.UserInput, this.$block, (Continuation) this) != r0) goto L12;
            return r0;
        }
    }

    public static /* synthetic */ MouseWheelScrollDelta $r8$lambda$AgrK3EklOlJkGavWg258hMccUQs(Channel r0) {
        return sumOrNull$lambda$4(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$mpyO10WPXFpXyq8DDFs8_tsi-dE, reason: not valid java name */
    public static /* synthetic */ Unit m652$r8$lambda$mpyO10WPXFpXyq8DDFs8_tsidE(Ref.FloatRef r0, MouseWheelScrollingLogic r1, NestedScrollScope r2, Function1 r3, AnimationScope r4) {
        return animateMouseWheelScroll$lambda$7(r0, r1, r2, r3, r4);
    }

    static {
    }

    public MouseWheelScrollingLogic(ScrollingLogic r1, ScrollConfig r2, Function2<? super Velocity, ? super Continuation<? super Unit>, ? extends Object> r3, Density r4) {
        this.scrollingLogic = r1;
        this.mouseWheelScrollConfig = r2;
        this.onScrollStopped = r3;
        this.density = r4;
        this.channel = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        this.velocityTracker = new MouseWheelVelocityTracker();
    }

    public static final /* synthetic */ Object access$animateMouseWheelScroll(MouseWheelScrollingLogic r0, NestedScrollScope r1, AnimationState r2, float r3, int r4, Function1 r5, Continuation r6) {
        return r0.animateMouseWheelScroll(r1, r2, r3, r4, r5, r6);
    }

    public static final /* synthetic */ Object access$busyReceive(MouseWheelScrollingLogic r0, Channel r1, Continuation r2) {
        return r0.busyReceive(r1, r2);
    }

    public static final /* synthetic */ float access$dispatchMouseWheelScroll(MouseWheelScrollingLogic r0, NestedScrollScope r1, float r2) {
        return r0.dispatchMouseWheelScroll(r1, r2);
    }

    public static final /* synthetic */ Object access$dispatchMouseWheelScroll(MouseWheelScrollingLogic r0, ScrollingLogic r1, MouseWheelScrollDelta r2, float r3, float r4, Continuation r5) {
        return r0.dispatchMouseWheelScroll(r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ Object access$dispatchMouseWheelScroll$waitNextScrollDelta(MouseWheelScrollingLogic r0, Ref.ObjectRef r1, Ref.FloatRef r2, ScrollingLogic r3, Ref.ObjectRef r4, long r5, Continuation r7) {
        return dispatchMouseWheelScroll$waitNextScrollDelta(r0, r1, r2, r3, r4, r5, r7);
    }

    public static final /* synthetic */ Channel access$getChannel$p(MouseWheelScrollingLogic r0) {
        return r0.channel;
    }

    public static final /* synthetic */ Density access$getDensity$p(MouseWheelScrollingLogic r0) {
        return r0.density;
    }

    public static final /* synthetic */ ScrollingLogic access$getScrollingLogic$p(MouseWheelScrollingLogic r0) {
        return r0.scrollingLogic;
    }

    public static final /* synthetic */ void access$setReceivingMouseWheelEventsJob$p(MouseWheelScrollingLogic r0, Job r1) {
        r0.receivingMouseWheelEventsJob = r1;
    }

    public static final /* synthetic */ MouseWheelScrollDelta access$sumOrNull(MouseWheelScrollingLogic r0, Channel r1) {
        return r0.sumOrNull(r1);
    }

    public static final /* synthetic */ void access$trackVelocity(MouseWheelScrollingLogic r0, MouseWheelScrollDelta r1) {
        r0.trackVelocity(r1);
    }

    public static final /* synthetic */ Object access$userScroll(MouseWheelScrollingLogic r0, ScrollingLogic r1, Function2 r2, Continuation r3) {
        return r0.userScroll(r1, r2, r3);
    }

    public final void updateDensity(Density r1) {
        this.density = r1;
    }

    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY, reason: not valid java name */
    public final void m655onPointerEventH0pRuoY(PointerEvent r4, PointerEventPass r5, long r6) {
        if (r5 == PointerEventPass.Main) goto L5;
        return;
    L5:
        if (PointerEventType.equals-impl0(r4.getType-7fucELk(), PointerEventType.Companion.getScroll-7fucELk()) == false) goto L19;
        List r7 = r4.getChanges();
        int r0 = r7.size();
        int r1 = 0;
    L7:
        if (r1 >= r0) goto L13;
        if (((PointerInputChange) r7.get(r1)).isConsumed() == true) goto L10;
        r1 = r1 + 1;
        goto L7
    L10:
        return;
    L13:
        if (m654onMouseWheelO0kMr_c(r4, r6) == false) goto L20;
        consume(r4);
        return;
    L20:
        return;
    }

    private final boolean isConsumed(PointerEvent r4) {
        List r3 = r4.getChanges();
        int r5 = r3.size();
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L9;
        if (((PointerInputChange) r3.get(r1)).isConsumed() == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private final void consume(PointerEvent r3) {
        List r2 = r3.getChanges();
        int r4 = r2.size();
        int r0 = 0;
    L3:
        if (r0 >= r4) goto L5;
        ((PointerInputChange) r2.get(r0)).consume();
        r0 = r0 + 1;
        goto L3
    }

    public final void startReceivingMouseWheelEvents(CoroutineScope r9) {
        if (this.receivingMouseWheelEventsJob != null) goto L6;
        this.receivingMouseWheelEventsJob = BuildersKt.launch$default(r9, null, null, new C01191(this, null), 3, null);
        return;
    }

    private final Object userScroll(ScrollingLogic r5, Function2<? super NestedScrollScope, ? super Continuation<? super Unit>, ? extends Object> r6, Continuation<? super Unit> r7) {
        if ((r7 instanceof C01211) == false) goto L7;
        C01211 r0 = (C01211) r7;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r8 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L14;
        if (r2 != 1) goto L13;
        ResultKt.throwOnFailure(r8);
    L17:
        this.isScrolling = false;
        return Unit.INSTANCE;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r8);
        this.isScrolling = true;
        C01222 r9 = new C01222(r5, r6, null);
        r0.label = 1;
        if (SupervisorKt.supervisorScope(r9, r0) != r1) goto L17;
        return r1;
    L7:
        r0 = new C01211(this, r7);
        goto L8
    }

    /* JADX INFO: renamed from: onMouseWheel-O0kMr_c, reason: not valid java name */
    private final boolean m654onMouseWheelO0kMr_c(PointerEvent r10, long r11) {
        long r3 = this.mouseWheelScrollConfig.mo582calculateMouseWheelScroll8xgXZGE(this.density, r10, r11);
        if (m653canConsumeDeltaUv8p0NA(this.scrollingLogic, r3) == false) goto L14;
        Channel<MouseWheelScrollDelta> r12 = this.channel;
        long r5 = ((PointerInputChange) CollectionsKt.first(r10.getChanges())).getUptimeMillis();
        if (this.mouseWheelScrollConfig.isSmoothScrollingEnabled() == true) goto L7;
    L10:
        boolean r9 = true;
    L12:
        return ChannelResult.isSuccess-impl(r12.trySend-JP2dKIU(new MouseWheelScrollDelta(r3, r5, r9, null)));
    L7:
        if (this.mouseWheelScrollConfig.isPreciseWheelScroll(r10) == true) goto L10;
        r9 = false;
        goto L12
    L14:
        return this.isScrolling;
    }

    private final MouseWheelScrollDelta sumOrNull(final Channel<MouseWheelScrollDelta> r2) {
        Iterator r1 = untilNull(new MouseWheelScrollingLogic$$ExternalSyntheticLambda0(r2)).iterator();
        MouseWheelScrollDelta r3 = null;
    L4:
        if (r1.hasNext() == false) goto L9;
        MouseWheelScrollDelta r0 = (MouseWheelScrollDelta) r1.next();
        if (r3 == null) goto L7;
        r3 = r3.plus(r0);
        goto L4
    L7:
        r3 = r0;
        goto L4
    L9:
        return r3;
    }

    private static final MouseWheelScrollDelta sumOrNull$lambda$4(Channel r0) {
        return (MouseWheelScrollDelta) ChannelResult.getOrNull-impl(r0.tryReceive-PtdJZtk());
    }

    private final Object busyReceive(Channel<MouseWheelScrollDelta> r2, Continuation<? super MouseWheelScrollDelta> r3) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(r2, null), r3);
    }

    private final <E> Sequence<E> untilNull(Function0<? extends E> r2) {
        return SequencesKt.sequence(new C01201(r2, null));
    }

    /* JADX INFO: renamed from: canConsumeDelta-Uv8p0NA, reason: not valid java name */
    private final boolean m653canConsumeDeltaUv8p0NA(ScrollingLogic r1, long r2) {
        float r0 = r1.m738toFloatk4lQ0M(r1.m736reverseIfNeededMKHz9U(r2));
        if (r0 != 0.0f) goto L7;
        return false;
    L7:
        if (r0 <= 0.0f) goto L11;
        return r1.getScrollableState().getCanScrollForward();
    L11:
        return r1.getScrollableState().getCanScrollBackward();
    }

    private final void trackVelocity(MouseWheelScrollDelta r5) {
        this.velocityTracker.m660addDeltaUv8p0NA(r5.getTimeMillis(), r5.m659getValueF1C5BW0());
    }

    private final Object dispatchMouseWheelScroll(ScrollingLogic r23, MouseWheelScrollDelta r24, float r25, float r26, Continuation<? super Unit> r27) {
        if ((r27 instanceof AnonymousClass1) == false) goto L7;
        AnonymousClass1 r2 = (AnonymousClass1) r27;
        if ((r2.label & Integer.MIN_VALUE) == 0) goto L7;
        r2.label -= Integer.MIN_VALUE;
    L8:
        AnonymousClass1 r9 = r2;
        Object r1 = r9.result;
        Object r10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r3 = r9.label;
        if (r3 == 0) goto L16;
        if (r3 == 1) goto L15;
        if (r3 != 2) goto L14;
        ResultKt.throwOnFailure(r1);
    L34:
        return Unit.INSTANCE;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        float r0 = r9.F$0;
        Ref.FloatRef r4 = (Ref.FloatRef) r9.L$1;
        ScrollingLogic r5 = (ScrollingLogic) r9.L$0;
        ResultKt.throwOnFailure(r1);
    L27:
        long r6 = this.velocityTracker.m661calculateVelocity9UxMQ8M();
        if (Velocity.equals-impl0(r6, Velocity.Companion.getZero-9UxMQ8M()) == false) goto L30;
        r6 = r5.m740toVelocityadjELrA((r5.reverseIfNeeded(Math.signum(r4.element)) * Math.min(Math.abs(r4.element) / 100, r0)) * 1000);
    L30:
        Function2<Velocity, Continuation<? super Unit>, Object> r7 = this.onScrollStopped;
        Velocity r8 = Velocity.box-impl(r6);
        r9.L$0 = null;
        r9.L$1 = null;
        r9.label = 2;
        if (r7.invoke(r8, r9) != r10) goto L34;
    L32:
        return r10;
    L16:
        ResultKt.throwOnFailure(r1);
        Ref.ObjectRef r11 = new Ref.ObjectRef();
        r11.element = r24;
        trackVelocity(r24);
        MouseWheelScrollDelta r12 = sumOrNull(this.channel);
        if (r12 == null) goto L19;
        trackVelocity(r12);
        r11.element = ((MouseWheelScrollDelta) r11.element).plus(r12);
    L19:
        Ref.FloatRef r13 = new Ref.FloatRef();
        r13.element = r23.m738toFloatk4lQ0M(r23.m736reverseIfNeededMKHz9U(((MouseWheelScrollDelta) r11.element).m659getValueF1C5BW0()));
        if (MouseWheelScrollableKt.access$isLowScrollingDelta(r13.element) == true) goto L22;
        Ref.ObjectRef r14 = new Ref.ObjectRef();
        r14.element = AnimationStateKt.AnimationState$default(0.0f, 0.0f, 0, 0, false, 30, null);
        AnonymousClass3 r15 = new AnonymousClass3(r13, r14, r11, r25, this, r26, r23, null);
        r9.L$0 = r23;
        r9.L$1 = r13;
        r9.F$0 = r26;
        r9.label = 1;
        if (userScroll(r23, r15, r9) == r10) goto L32;
        r4 = r13;
        r0 = r26;
        r5 = r23;
        goto L27
    L22:
        return Unit.INSTANCE;
    L7:
        r2 = new AnonymousClass1(this, r27);
        goto L8
    }

    private static final Object dispatchMouseWheelScroll$waitNextScrollDelta(MouseWheelScrollingLogic r21, Ref.ObjectRef<MouseWheelScrollDelta> r22, Ref.FloatRef r23, ScrollingLogic r24, Ref.ObjectRef<AnimationState<Float, AnimationVector1D>> r25, long r26, Continuation<? super Boolean> r28) {
        MouseWheelScrollingLogic r0 = r21;
        if ((r28 instanceof MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1) == false) goto L7;
        MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1 r4 = (MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1) r28;
        if ((r4.label & Integer.MIN_VALUE) == 0) goto L7;
        r4.label -= Integer.MIN_VALUE;
    L8:
        Object r3 = r4.result;
        Object r5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r6 = r4.label;
        boolean r7 = false;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        Ref.ObjectRef<AnimationState<Float, AnimationVector1D>> r1 = (Ref.ObjectRef) r4.L$4;
        ScrollingLogic r2 = (ScrollingLogic) r4.L$3;
        Ref.FloatRef r8 = (Ref.FloatRef) r4.L$2;
        Ref.ObjectRef<MouseWheelScrollDelta> r9 = (Ref.ObjectRef) r4.L$1;
        MouseWheelScrollingLogic r10 = (MouseWheelScrollingLogic) r4.L$0;
        ResultKt.throwOnFailure(r3);
        Ref.ObjectRef<AnimationState<Float, AnimationVector1D>> r11 = r1;
        ScrollingLogic r12 = r2;
        Ref.FloatRef r13 = r8;
        r0 = r10;
    L22:
        MouseWheelScrollDelta r14 = (MouseWheelScrollDelta) r3;
        if (r14 == null) goto L26;
        r9.element = MouseWheelScrollDelta.m656copy9KIMszo$default(r14, 0, 0, ((MouseWheelScrollDelta) r9.element).getShouldApplyImmediately(), 3, null);
        r13.element = r12.m738toFloatk4lQ0M(r12.m736reverseIfNeededMKHz9U(((MouseWheelScrollDelta) r9.element).m659getValueF1C5BW0()));
        r11.element = AnimationStateKt.AnimationState$default(0.0f, 0.0f, 0, 0, false, 30, null);
        r0.trackVelocity(r14);
        r7 = !MouseWheelScrollableKt.access$isLowScrollingDelta(r13.element);
    L26:
        return Boxing.boxBoolean(r7);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r3);
        if (r26 < 0) goto L17;
        MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$2 r15 = new MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$2(r0, null);
        r4.L$0 = r0;
        r4.L$1 = r22;
        r13 = r23;
        r4.L$2 = r13;
        r12 = r24;
        r4.L$3 = r12;
        r11 = r25;
        r4.L$4 = r11;
        r4.label = 1;
        r3 = TimeoutKt.withTimeoutOrNull(r26, r15, r4);
        if (r3 != r5) goto L21;
        return r5;
    L21:
        r9 = r22;
        goto L22
    L17:
        return Boxing.boxBoolean(false);
    L7:
        r4 = new MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1(r28);
        goto L8
    }

    private final Object animateMouseWheelScroll(final NestedScrollScope r6, AnimationState<Float, AnimationVector1D> r7, float r8, int r9, final Function1<? super Float, Boolean> r10, Continuation<? super Unit> r11) {
        final Ref.FloatRef r0 = new Ref.FloatRef();
        r0.element = r7.getValue().floatValue();
        Object r5 = SuspendAnimationKt.animateTo(r7, Boxing.boxFloat(r8), AnimationSpecKt.tween$default(r9, 0, EasingKt.getLinearEasing(), 2, null), true, new MouseWheelScrollingLogic$$ExternalSyntheticLambda1(r0, this, r6, r10), r11);
        if (r5 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r5;
    L6:
        return Unit.INSTANCE;
    }

    private static final Unit animateMouseWheelScroll$lambda$7(Ref.FloatRef r2, MouseWheelScrollingLogic r3, NestedScrollScope r4, Function1 r5, AnimationScope r6) {
        float r0 = ((Number) r6.getValue()).floatValue() - r2.element;
        if (MouseWheelScrollableKt.access$isLowScrollingDelta(r0) == true) goto L10;
        if (MouseWheelScrollableKt.access$isLowScrollingDelta(r0 - r3.dispatchMouseWheelScroll(r4, r0)) == true) goto L8;
        r6.cancelAnimation();
        return Unit.INSTANCE;
    L8:
        r2.element += r0;
    L10:
        if (((Boolean) r5.invoke(Float.valueOf(r2.element))).booleanValue() == false) goto L13;
        r6.cancelAnimation();
    L13:
        return Unit.INSTANCE;
    }

    private final float dispatchMouseWheelScroll(NestedScrollScope r3, float r4) {
        ScrollingLogic r2 = this.scrollingLogic;
        return r2.m738toFloatk4lQ0M(r2.m736reverseIfNeededMKHz9U(r3.mo662scrollByOzD1aCk(r2.m739toOffsettuRUvjQ(r2.reverseIfNeeded(r4)), NestedScrollSource.Companion.getUserInput-WNlRxjI())));
    }
}
