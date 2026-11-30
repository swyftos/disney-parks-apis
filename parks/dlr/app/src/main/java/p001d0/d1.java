package p001d0;

import a0.AnimationState;
import a0.c2;
import a0.g0;
import a0.j;
import a0.l;
import a0.n;
import a0.o;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.compose.foundation.r1;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.t1;
import t2.PointerInputChange;
import t2.q;
import t2.s;
import x3.y;
import ym0.a;
import ym0.k;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001NBR\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00121\u0010\r\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020\f*\u00020\u0014H\u0002¢\u0006\u0004\b \u0010!J=\u0010%\u001a\u00020\f*\u00020\u00022'\u0010$\u001a#\b\u0001\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0002\b#H\u0082@¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020'2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b(\u0010)J\u001b\u0010,\u001a\u0004\u0018\u00010+*\b\u0012\u0004\u0012\u00020+0*H\u0002¢\u0006\u0004\b,\u0010-J\u001a\u0010.\u001a\u00020+*\b\u0012\u0004\u0012\u00020+0*H\u0082@¢\u0006\u0004\b.\u0010/J+\u00103\u001a\b\u0012\u0004\u0012\u00028\u000002\"\u0004\b\u0000\u0010%2\u000e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u000000H\u0002¢\u0006\u0004\b3\u00104J\u001b\u00107\u001a\u00020'*\u00020\u00022\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\f2\u0006\u00106\u001a\u00020+H\u0002¢\u0006\u0004\b9\u0010:J,\u0010>\u001a\u00020\f*\u00020\u00022\u0006\u00106\u001a\u00020+2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;H\u0082@¢\u0006\u0004\b>\u0010?J[\u0010I\u001a\u00020\f*\u00020\"2\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020A0@2\u0006\u0010C\u001a\u00020;2\u0006\u0010E\u001a\u00020D2!\u0010H\u001a\u001d\u0012\u0013\u0012\u00110;¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020'0FH\u0082@¢\u0006\u0004\bI\u0010JJ\u001b\u0010L\u001a\u00020;*\u00020\"2\u0006\u0010K\u001a\u00020;H\u0002¢\u0006\u0004\bL\u0010MR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR?\u0010\r\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010[\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006d"}, d2 = {"Ld0/d1;", "", "Ld0/d2;", "scrollingLogic", "Ld0/m1;", "mouseWheelScrollConfig", "Lkotlin/Function2;", "Lx3/y;", "Lkotlin/ParameterName;", "name", "velocity", "Lkotlin/coroutines/Continuation;", "", "onScrollStopped", "Lx3/d;", "density", "<init>", "(Ld0/d2;Ld0/m1;Lkotlin/jvm/functions/Function2;Lx3/d;)V", "D", "(Lx3/d;)V", "Lt2/o;", "pointerEvent", "Lt2/q;", "pass", "Lx3/r;", "bounds", "x", "(Lt2/o;Lt2/q;J)V", "Lkotlinx/coroutines/p0;", "coroutineScope", "y", "(Lkotlinx/coroutines/p0;)V", "s", "(Lt2/o;)V", "Ld0/h1;", "Lkotlin/ExtensionFunctionType;", "block", "E", "(Ld0/d2;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "w", "(Lt2/o;J)Z", "Lym0/g;", "Ld0/d1$a;", "z", "(Lym0/g;)Ld0/d1$a;", "q", "(Lym0/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "builderAction", "Lkotlin/sequences/Sequence;", "C", "(Lkotlin/jvm/functions/Function0;)Lkotlin/sequences/Sequence;", "Lh2/e;", "scrollDelta", "r", "(Ld0/d2;J)Z", "B", "(Ld0/d1$a;)V", "", "threshold", "speed", "u", "(Ld0/d2;Ld0/d1$a;FFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "La0/m;", "La0/o;", "animationState", "targetValue", "", "durationMillis", "Lkotlin/Function1;", "lastValue", "shouldCancelAnimation", "o", "(Ld0/h1;La0/m;FILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "t", "(Ld0/h1;F)F", "a", "Ld0/d2;", "b", "Ld0/m1;", "c", "Lkotlin/jvm/functions/Function2;", "d", "Lx3/d;", "e", "Lym0/g;", "channel", "f", "Z", "isScrolling", "Lkotlinx/coroutines/f2;", "g", "Lkotlinx/coroutines/f2;", "receivingMouseWheelEventsJob", "Ld0/g1;", "h", "Ld0/g1;", "velocityTracker", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMouseWheelScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MouseWheelScrollable.kt\nandroidx/compose/foundation/gestures/MouseWheelScrollingLogic\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,359:1\n73#1:360\n103#2:361\n35#2,5:362\n104#2:367\n103#2:368\n35#2,5:369\n104#2:374\n35#2,5:375\n1#3:380\n*S KotlinDebug\n*F\n+ 1 MouseWheelScrollable.kt\nandroidx/compose/foundation/gestures/MouseWheelScrollingLogic\n*L\n63#1:360\n63#1:361\n63#1:362,5\n63#1:367\n73#1:368\n73#1:369,5\n73#1:374\n75#1:375,5\n*E\n"})
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d2 scrollingLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final m1 mouseWheelScrollConfig;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function2<y, Continuation<? super Unit>, Object> onScrollStopped;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private x3.d density;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isScrolling;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f2 receivingMouseWheelEventsJob;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final ym0.g<MouseWheelScrollDelta> channel = ym0.j.b(Integer.MAX_VALUE, (a) null, (Function1) null, 6, (Object) null);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final g1 velocityTracker = new g1();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0.d1$a, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, d2 = {"Ld0/d1$a;", "", "Lh2/e;", "value", "", "timeMillis", "", "shouldApplyImmediately", "<init>", "(JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "f", "(Ld0/d1$a;)Ld0/d1$a;", "a", "(JJZ)Ld0/d1$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "equals", "(Ljava/lang/Object;)Z", "J", "e", "()J", "b", "d", "c", "Z", "()Z", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final /* data */ class MouseWheelScrollDelta {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final long value;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final long timeMillis;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean shouldApplyImmediately;

        public /* synthetic */ MouseWheelScrollDelta(long j6, long j7, boolean z5, DefaultConstructorMarker defaultConstructorMarker) {
            this(j6, j7, z5);
        }

        public static /* synthetic */ MouseWheelScrollDelta b(MouseWheelScrollDelta mouseWheelScrollDelta, long j6, long j7, boolean z5, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                j6 = mouseWheelScrollDelta.value;
            }
            long j8 = j6;
            if ((i6 & 2) != 0) {
                j7 = mouseWheelScrollDelta.timeMillis;
            }
            long j9 = j7;
            if ((i6 & 4) != 0) {
                z5 = mouseWheelScrollDelta.shouldApplyImmediately;
            }
            return mouseWheelScrollDelta.a(j8, j9, z5);
        }

        @NotNull
        public final MouseWheelScrollDelta a(long value, long timeMillis, boolean shouldApplyImmediately) {
            return new MouseWheelScrollDelta(value, timeMillis, shouldApplyImmediately, null);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getShouldApplyImmediately() {
            return this.shouldApplyImmediately;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getTimeMillis() {
            return this.timeMillis;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getValue() {
            return this.value;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MouseWheelScrollDelta)) {
                return false;
            }
            MouseWheelScrollDelta mouseWheelScrollDelta = (MouseWheelScrollDelta) other;
            return h2.e.j(this.value, mouseWheelScrollDelta.value) && this.timeMillis == mouseWheelScrollDelta.timeMillis && this.shouldApplyImmediately == mouseWheelScrollDelta.shouldApplyImmediately;
        }

        @NotNull
        public final MouseWheelScrollDelta f(@NotNull MouseWheelScrollDelta other) {
            return new MouseWheelScrollDelta(h2.e.q(this.value, other.value), Math.max(this.timeMillis, other.timeMillis), this.shouldApplyImmediately, null);
        }

        public int hashCode() {
            return (((h2.e.o(this.value) * 31) + Long.hashCode(this.timeMillis)) * 31) + Boolean.hashCode(this.shouldApplyImmediately);
        }

        @NotNull
        public String toString() {
            return "MouseWheelScrollDelta(value=" + ((Object) h2.e.s(this.value)) + ", timeMillis=" + this.timeMillis + ", shouldApplyImmediately=" + this.shouldApplyImmediately + ')';
        }

        private MouseWheelScrollDelta(long j6, long j7, boolean z5) {
            this.value = j6;
            this.timeMillis = j7;
            this.shouldApplyImmediately = z5;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Ld0/d1$a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ld0/d1$a;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$busyReceive$2", f = "MouseWheelScrollable.kt", i = {0}, l = {170}, m = "invokeSuspend", n = {"job"}, s = {"L$0"})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super MouseWheelScrollDelta>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10577o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f10578p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ym0.g<MouseWheelScrollDelta> f10579q;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$busyReceive$2$job$1", f = "MouseWheelScrollable.kt", i = {0}, l = {166}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f10580o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private /* synthetic */ Object f10581p;

            a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit d(long j6) {
                return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation);
                aVar.f10581p = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                p0 p0Var;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f10580o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    p0Var = (p0) this.f10581p;
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p0Var = (p0) this.f10581p;
                    ResultKt.throwOnFailure(obj);
                }
                while (i2.p(p0Var.getCoroutineContext())) {
                    Function1 function1 = new Function1() { // from class: d0.e1
                        public final Object invoke(Object obj2) {
                            return d1.b.a.d(((Long) obj2).longValue());
                        }
                    };
                    this.f10581p = p0Var;
                    this.f10580o = 1;
                    if (t1.c(function1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ym0.g<MouseWheelScrollDelta> gVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f10579q = gVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f10579q, continuation);
            bVar.f10578p = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            f2 f2Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10577o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                f2 f2VarD = kotlinx.coroutines.i.d((p0) this.f10578p, (CoroutineContext) null, (r0) null, new a(null), 3, (Object) null);
                try {
                    ym0.g<MouseWheelScrollDelta> gVar = this.f10579q;
                    this.f10578p = f2VarD;
                    this.f10577o = 1;
                    Object objL = gVar.l(this);
                    if (objL == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objL;
                    f2Var = f2VarD;
                } catch (Throwable th2) {
                    th = th2;
                    f2Var = f2VarD;
                    f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                    throw th;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f2Var = (f2) this.f10578p;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th3) {
                    th = th3;
                    f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                    throw th;
                }
            }
            MouseWheelScrollDelta mouseWheelScrollDelta = (MouseWheelScrollDelta) obj;
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            return mouseWheelScrollDelta;
        }

        public final Object invoke(p0 p0Var, Continuation<? super MouseWheelScrollDelta> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic", f = "MouseWheelScrollable.kt", i = {0, 0, 0}, l = {244, 295}, m = "dispatchMouseWheelScroll", n = {"$this$dispatchMouseWheelScroll", "targetValue", "speed"}, s = {"L$0", "L$1", "F$0"})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10582o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f10583p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        float f10584q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f10585r;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f10587t;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10585r = obj;
            this.f10587t |= androidx.customview.widget.a.INVALID_ID;
            return d1.this.u(null, null, 0.0f, 0.0f, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/h1;", "", "<anonymous>", "(Ld0/h1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$3", f = "MouseWheelScrollable.kt", i = {0, 0, 1, 1, 1, 2, 2}, l = {253, 266, 283}, m = "invokeSuspend", n = {"$this$userScroll", "requiredAnimation", "$this$userScroll", "requiredAnimation", "durationMillis", "$this$userScroll", "requiredAnimation"}, s = {"L$0", "L$1", "L$0", "L$1", "I$0", "L$0", "L$1"})
    static final class d extends SuspendLambda implements Function2<h1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10588o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f10589p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f10590q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f10591r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private /* synthetic */ Object f10592s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f10593t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<AnimationState<Float, o>> f10594u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<MouseWheelScrollDelta> f10595v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ float f10596w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ d1 f10597x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ float f10598y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ d2 f10599z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Ref.FloatRef floatRef, Ref.ObjectRef<AnimationState<Float, o>> objectRef, Ref.ObjectRef<MouseWheelScrollDelta> objectRef2, float f6, d1 d1Var, float f7, d2 d2Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f10593t = floatRef;
            this.f10594u = objectRef;
            this.f10595v = objectRef2;
            this.f10596w = f6;
            this.f10597x = d1Var;
            this.f10598y = f7;
            this.f10599z = d2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean d(d1 d1Var, Ref.ObjectRef objectRef, Ref.FloatRef floatRef, d2 d2Var, Ref.BooleanRef booleanRef, float f6) {
            MouseWheelScrollDelta mouseWheelScrollDeltaZ = d1Var.z(d1Var.channel);
            if (mouseWheelScrollDeltaZ != null) {
                d1Var.B(mouseWheelScrollDeltaZ);
                MouseWheelScrollDelta mouseWheelScrollDeltaF = ((MouseWheelScrollDelta) objectRef.element).f(mouseWheelScrollDeltaZ);
                objectRef.element = mouseWheelScrollDeltaF;
                float fI = d2Var.I(d2Var.B(mouseWheelScrollDeltaF.getValue()));
                floatRef.element = fI;
                booleanRef.element = !a1.d(fI - f6);
            }
            return mouseWheelScrollDeltaZ != null;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h1 h1Var, Continuation<? super Unit> continuation) {
            return create(h1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f10593t, this.f10594u, this.f10595v, this.f10596w, this.f10597x, this.f10598y, this.f10599z, continuation);
            dVar.f10592s = obj;
            return dVar;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x006b  */
        /* JADX WARN: Code duplicated, block: B:17:0x008f  */
        /* JADX WARN: Code duplicated, block: B:36:0x0181  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x014f -> B:30:0x0151). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x015d -> B:13:0x0067). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 401
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: d0.d1.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic", f = "MouseWheelScrollable.kt", i = {0, 0, 0, 0, 0}, l = {227}, m = "dispatchMouseWheelScroll$waitNextScrollDelta", n = {"this$0", "targetScrollDelta", "targetValue", "$this_dispatchMouseWheelScroll", "animationState"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10600o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f10601p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f10602q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f10603r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f10604s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f10605t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f10606u;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10605t = obj;
            this.f10606u |= androidx.customview.widget.a.INVALID_ID;
            return d1.v(null, null, null, null, null, 0L, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Ld0/d1$a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ld0/d1$a;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$2", f = "MouseWheelScrollable.kt", i = {}, l = {227}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super MouseWheelScrollDelta>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10607o;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d1.this.new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10607o;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            d1 d1Var = d1.this;
            ym0.g gVar = d1Var.channel;
            this.f10607o = 1;
            Object objQ = d1Var.q(gVar, this);
            return objQ == coroutine_suspended ? coroutine_suspended : objQ;
        }

        public final Object invoke(p0 p0Var, Continuation<? super MouseWheelScrollDelta> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$startReceivingMouseWheelEvents$1", f = "MouseWheelScrollable.kt", i = {0, 1}, l = {107, 110}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nMouseWheelScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MouseWheelScrollable.kt\nandroidx/compose/foundation/gestures/MouseWheelScrollingLogic$startReceivingMouseWheelEvents$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,359:1\n1#2:360\n*E\n"})
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10609o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f10610p;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = d1.this.new g(continuation);
            gVar.f10610p = obj;
            return gVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
        
            if (r5.u(r6, r7, r8, r9, r10) == r0) goto L28;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0085 -> B:40:0x0036). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            g gVar;
            p0 p0Var;
            Throwable th2;
            p0 p0Var2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10609o;
            try {
                if (i6 != 0) {
                    try {
                        try {
                            if (i6 == 1) {
                                p0Var = (p0) this.f10610p;
                                ResultKt.throwOnFailure(obj);
                            } else {
                                if (i6 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                p0Var = (p0) this.f10610p;
                                ResultKt.throwOnFailure(obj);
                                gVar = this;
                                p0Var2 = p0Var;
                                this = gVar;
                            }
                            MouseWheelScrollDelta mouseWheelScrollDelta = (MouseWheelScrollDelta) obj;
                            float fT1 = d1.this.density.T1(a1.f10537a);
                            float fT2 = d1.this.density.T1(a1.f10538b);
                            d1 d1Var = d1.this;
                            d2 d2Var = d1Var.scrollingLogic;
                            this.f10610p = p0Var;
                            this.f10609o = 2;
                            gVar = this;
                        } catch (Throwable th3) {
                            th2 = th3;
                            th = th2;
                            d1.this.receivingMouseWheelEventsJob = null;
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        gVar = this;
                        d1.this.receivingMouseWheelEventsJob = null;
                        throw th;
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    p0Var2 = (p0) this.f10610p;
                }
                if (!i2.p(p0Var2.getCoroutineContext())) {
                    d1.this.receivingMouseWheelEventsJob = null;
                    return Unit.INSTANCE;
                }
                ym0.g gVar2 = d1.this.channel;
                this.f10610p = p0Var2;
                this.f10609o = 1;
                Object objL = gVar2.l(this);
                if (objL != coroutine_suspended) {
                    p0Var = p0Var2;
                    obj = objL;
                    MouseWheelScrollDelta mouseWheelScrollDelta2 = (MouseWheelScrollDelta) obj;
                    float fT3 = d1.this.density.T1(a1.f10537a);
                    float fT4 = d1.this.density.T1(a1.f10538b);
                    d1 d1Var2 = d1.this;
                    d2 d2Var2 = d1Var2.scrollingLogic;
                    this.f10610p = p0Var;
                    this.f10609o = 2;
                    gVar = this;
                }
                return coroutine_suspended;
            } catch (Throwable th5) {
                th2 = th5;
                gVar = this;
                th = th2;
                d1.this.receivingMouseWheelEventsJob = null;
                throw th;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "E", "Lkotlin/sequences/SequenceScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$untilNull$1", f = "MouseWheelScrollable.kt", i = {0}, l = {179}, m = "invokeSuspend", n = {"$this$sequence"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nMouseWheelScrollable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MouseWheelScrollable.kt\nandroidx/compose/foundation/gestures/MouseWheelScrollingLogic$untilNull$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,359:1\n1#2:360\n*E\n"})
    static final class h<E> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super E>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10612o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f10613p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private /* synthetic */ Object f10614q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function0<E> f10615r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        h(Function0<? extends E> function0, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f10615r = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.f10615r, continuation);
            hVar.f10614q = obj;
            return hVar;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002d  */
        /* JADX WARN: Code duplicated, block: B:13:0x0039 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x003a  */
        /* JADX WARN: Code duplicated, block: B:16:0x003d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0037 -> B:15:0x003b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003a -> B:15:0x003b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x003d
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.f10613p
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r1 = r4.f10612o
                java.lang.Object r3 = r4.f10614q
                kotlin.sequences.SequenceScope r3 = (kotlin.sequences.SequenceScope) r3
                kotlin.ResultKt.throwOnFailure(r5)
                goto L3b
            L15:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1d:
                kotlin.ResultKt.throwOnFailure(r5)
                java.lang.Object r5 = r4.f10614q
                kotlin.sequences.SequenceScope r5 = (kotlin.sequences.SequenceScope) r5
                r3 = r5
            L25:
                kotlin.jvm.functions.Function0<E> r5 = r4.f10615r
                java.lang.Object r1 = r5.invoke()
                if (r1 == 0) goto L3a
                r4.f10614q = r3
                r4.f10612o = r1
                r4.f10613p = r2
                java.lang.Object r5 = r3.yield(r1, r4)
                if (r5 != r0) goto L3b
                return r0
            L3a:
                r1 = 0
            L3b:
                if (r1 != 0) goto L25
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: d0.d1.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(SequenceScope<? super E> sequenceScope, Continuation<? super Unit> continuation) {
            return create(sequenceScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic", f = "MouseWheelScrollable.kt", i = {}, l = {122}, m = "userScroll", n = {}, s = {})
    static final class i extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f10616o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f10618q;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10616o = obj;
            this.f10618q |= androidx.customview.widget.a.INVALID_ID;
            return d1.this.E(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$userScroll$2", f = "MouseWheelScrollable.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    static final class j extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10619o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ d2 f10620p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<h1, Continuation<? super Unit>, Object> f10621q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(d2 d2Var, Function2<? super h1, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f10620p = d2Var;
            this.f10621q = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f10620p, this.f10621q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10619o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                d2 d2Var = this.f10620p;
                r1 r1Var = r1.UserInput;
                Function2<h1, Continuation<? super Unit>, Object> function2 = this.f10621q;
                this.f10619o = 1;
                if (d2Var.C(r1Var, function2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d1(@NotNull d2 d2Var, @NotNull m1 m1Var, @NotNull Function2<? super y, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull x3.d dVar) {
        this.scrollingLogic = d2Var;
        this.mouseWheelScrollConfig = m1Var;
        this.onScrollStopped = function2;
        this.density = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MouseWheelScrollDelta A(ym0.g gVar) {
        return (MouseWheelScrollDelta) k.f(gVar.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(MouseWheelScrollDelta scrollDelta) {
        this.velocityTracker.a(scrollDelta.getTimeMillis(), scrollDelta.getValue());
    }

    private final <E> Sequence<E> C(Function0<? extends E> builderAction) {
        return SequencesKt.sequence(new h(builderAction, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E(d2 d2Var, Function2<? super h1, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        i iVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i6 = iVar.f10618q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                iVar.f10618q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        Object obj = iVar.f10616o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = iVar.f10618q;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            this.isScrolling = true;
            j jVar = new j(d2Var, function2, null);
            iVar.f10618q = 1;
            if (b3.c(jVar, iVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.isScrolling = false;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object o(final h1 h1Var, AnimationState<Float, o> animationState, float f6, int i6, final Function1<? super Float, Boolean> function1, Continuation<? super Unit> continuation) {
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = animationState.getValue().floatValue();
        Object objX = c2.x(animationState, Boxing.boxFloat(f6), l.l(i6, 0, g0.e(), 2, null), true, new Function1() { // from class: d0.c1
            public final Object invoke(Object obj) {
                return d1.p(floatRef, this, h1Var, function1, (j) obj);
            }
        }, continuation);
        return objX == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objX : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Ref.FloatRef floatRef, d1 d1Var, h1 h1Var, Function1 function1, a0.j jVar) {
        float fFloatValue = ((Number) jVar.e()).floatValue() - floatRef.element;
        if (!a1.d(fFloatValue)) {
            if (!a1.d(fFloatValue - d1Var.t(h1Var, fFloatValue))) {
                jVar.a();
                return Unit.INSTANCE;
            }
            floatRef.element += fFloatValue;
        }
        if (((Boolean) function1.invoke(Float.valueOf(floatRef.element))).booleanValue()) {
            jVar.a();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object q(ym0.g<MouseWheelScrollDelta> gVar, Continuation<? super MouseWheelScrollDelta> continuation) {
        return q0.g(new b(gVar, null), continuation);
    }

    private final boolean r(d2 d2Var, long j6) {
        float fI = d2Var.I(d2Var.B(j6));
        if (fI == 0.0f) {
            return false;
        }
        return fI > 0.0f ? d2Var.getScrollableState().getCanScrollForward() : d2Var.getScrollableState().getCanScrollBackward();
    }

    private final void s(t2.o oVar) {
        List<PointerInputChange> listC = oVar.c();
        int size = listC.size();
        for (int i6 = 0; i6 < size; i6++) {
            listC.get(i6).a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float t(h1 h1Var, float f6) {
        d2 d2Var = this.scrollingLogic;
        return d2Var.I(d2Var.B(h1Var.b(d2Var.J(d2Var.A(f6)), s2.e.INSTANCE.c())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0107, code lost:
    
        if (r0.invoke(r1, r9) == r10) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(d2 d2Var, MouseWheelScrollDelta mouseWheelScrollDelta, float f6, float f7, Continuation<? super Unit> continuation) {
        c cVar;
        Ref.FloatRef floatRef;
        float f8;
        d2 d2Var2;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i6 = cVar.f10587t;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f10587t = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        c cVar2 = cVar;
        Object obj = cVar2.f10585r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = cVar2.f10587t;
        if (i7 != 0) {
            if (i7 == 1) {
                f8 = cVar2.f10584q;
                floatRef = (Ref.FloatRef) cVar2.f10583p;
                d2Var2 = (d2) cVar2.f10582o;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = mouseWheelScrollDelta;
        B(mouseWheelScrollDelta);
        MouseWheelScrollDelta mouseWheelScrollDeltaZ = z(this.channel);
        if (mouseWheelScrollDeltaZ != null) {
            B(mouseWheelScrollDeltaZ);
            objectRef.element = ((MouseWheelScrollDelta) objectRef.element).f(mouseWheelScrollDeltaZ);
        }
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        float fI = d2Var.I(d2Var.B(((MouseWheelScrollDelta) objectRef.element).getValue()));
        floatRef2.element = fI;
        if (a1.d(fI)) {
            return Unit.INSTANCE;
        }
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = n.c(0.0f, 0.0f, 0L, 0L, false, 30, null);
        d dVar = new d(floatRef2, objectRef2, objectRef, f6, this, f7, d2Var, null);
        cVar2.f10582o = d2Var;
        cVar2.f10583p = floatRef2;
        cVar2.f10584q = f7;
        cVar2.f10587t = 1;
        if (E(d2Var, dVar, cVar2) != coroutine_suspended) {
            floatRef = floatRef2;
            f8 = f7;
            d2Var2 = d2Var;
        }
        return coroutine_suspended;
        long jB = this.velocityTracker.b();
        if (y.g(jB, y.INSTANCE.a())) {
            jB = d2Var2.K(d2Var2.A(Math.signum(floatRef.element)) * Math.min(Math.abs(floatRef.element) / 100, f8) * CameraAccessExceptionCompat.CAMERA_DEPRECATED_HAL);
        }
        Function2<y, Continuation<? super Unit>, Object> function2 = this.onScrollStopped;
        y yVarB = y.b(jB);
        cVar2.f10582o = null;
        cVar2.f10583p = null;
        cVar2.f10587t = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object v(d1 d1Var, Ref.ObjectRef<MouseWheelScrollDelta> objectRef, Ref.FloatRef floatRef, d2 d2Var, Ref.ObjectRef<AnimationState<Float, o>> objectRef2, long j6, Continuation<? super Boolean> continuation) {
        e eVar;
        Ref.FloatRef floatRef2;
        d2 d2Var2;
        Ref.ObjectRef<AnimationState<Float, o>> objectRef3;
        Ref.ObjectRef<MouseWheelScrollDelta> objectRef4;
        d1 d1Var2 = d1Var;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i6 = eVar.f10606u;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                eVar.f10606u = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objE = eVar.f10605t;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = eVar.f10606u;
        boolean z5 = false;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objE);
            if (j6 < 0) {
                return Boxing.boxBoolean(false);
            }
            f fVar = d1Var2.new f(null);
            eVar.f10600o = d1Var2;
            eVar.f10601p = objectRef;
            floatRef2 = floatRef;
            eVar.f10602q = floatRef2;
            d2Var2 = d2Var;
            eVar.f10603r = d2Var2;
            objectRef3 = objectRef2;
            eVar.f10604s = objectRef3;
            eVar.f10606u = 1;
            objE = m3.e(j6, fVar, eVar);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef4 = objectRef;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref.ObjectRef<AnimationState<Float, o>> objectRef5 = (Ref.ObjectRef) eVar.f10604s;
            d2 d2Var3 = (d2) eVar.f10603r;
            Ref.FloatRef floatRef3 = (Ref.FloatRef) eVar.f10602q;
            objectRef4 = (Ref.ObjectRef) eVar.f10601p;
            d1 d1Var3 = (d1) eVar.f10600o;
            ResultKt.throwOnFailure(objE);
            objectRef3 = objectRef5;
            d2Var2 = d2Var3;
            floatRef2 = floatRef3;
            d1Var2 = d1Var3;
        }
        MouseWheelScrollDelta mouseWheelScrollDelta = (MouseWheelScrollDelta) objE;
        if (mouseWheelScrollDelta != null) {
            MouseWheelScrollDelta mouseWheelScrollDeltaB = MouseWheelScrollDelta.b(mouseWheelScrollDelta, 0L, 0L, ((MouseWheelScrollDelta) objectRef4.element).getShouldApplyImmediately(), 3, null);
            objectRef4.element = mouseWheelScrollDeltaB;
            floatRef2.element = d2Var2.I(d2Var2.B(mouseWheelScrollDeltaB.getValue()));
            objectRef3.element = n.c(0.0f, 0.0f, 0L, 0L, false, 30, null);
            d1Var2.B(mouseWheelScrollDelta);
            z5 = !a1.d(floatRef2.element);
        }
        return Boxing.boxBoolean(z5);
    }

    private final boolean w(t2.o pointerEvent, long bounds) {
        long jB = this.mouseWheelScrollConfig.b(this.density, pointerEvent, bounds);
        if (r(this.scrollingLogic, jB)) {
            return k.j(this.channel.e(new MouseWheelScrollDelta(jB, ((PointerInputChange) CollectionsKt.first(pointerEvent.c())).getUptimeMillis(), !this.mouseWheelScrollConfig.a() || this.mouseWheelScrollConfig.c(pointerEvent), null)));
        }
        return this.isScrolling;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MouseWheelScrollDelta z(final ym0.g<MouseWheelScrollDelta> gVar) {
        MouseWheelScrollDelta mouseWheelScrollDeltaF = null;
        for (MouseWheelScrollDelta mouseWheelScrollDelta : C(new Function0() { // from class: d0.b1
            public final Object invoke() {
                return d1.A(gVar);
            }
        })) {
            mouseWheelScrollDeltaF = mouseWheelScrollDeltaF == null ? mouseWheelScrollDelta : mouseWheelScrollDeltaF.f(mouseWheelScrollDelta);
        }
        return mouseWheelScrollDeltaF;
    }

    public final void D(@NotNull x3.d density) {
        this.density = density;
    }

    public final void x(@NotNull t2.o pointerEvent, @NotNull q pass, long bounds) {
        if (pass == q.Main && s.i(pointerEvent.getType(), s.INSTANCE.f())) {
            List<PointerInputChange> listC = pointerEvent.c();
            int size = listC.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (listC.get(i6).p()) {
                    return;
                }
            }
            if (w(pointerEvent, bounds)) {
                s(pointerEvent);
            }
        }
    }

    public final void y(@NotNull p0 coroutineScope) {
        if (this.receivingMouseWheelEventsJob == null) {
            this.receivingMouseWheelEventsJob = kotlinx.coroutines.i.d(coroutineScope, (CoroutineContext) null, (r0) null, new g(null), 3, (Object) null);
        }
    }
}
