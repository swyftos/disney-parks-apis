package z;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 j*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002*/B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0013\u0010\nJ\u0010\u0010\u0014\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0018\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001c\u001a\u00020\u00062\b\b\u0001\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u0017\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ,\u0010 \u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00028\u00002\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001eH\u0086@¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\u00020\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"H\u0010¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0010¢\u0006\u0004\b&\u0010\bJ\u000f\u0010'\u001a\u00020\u0006H\u0000¢\u0006\u0004\b'\u0010\bJ\u000f\u0010(\u001a\u00020\u0006H\u0000¢\u0006\u0004\b(\u0010\bR+\u0010\u0017\u001a\u00028\u00002\u0006\u0010)\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,\"\u0004\b-\u0010\u0005R+\u00101\u001a\u00028\u00002\u0006\u0010)\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010+\u001a\u0004\b/\u0010,\"\u0004\b0\u0010\u0005R\"\u00105\u001a\u00028\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u00102\u001a\u0004\b3\u0010,\"\u0004\b4\u0010\u0005R\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\"\u0010=\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00060>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010?R+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001a8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\b8\u0010C\"\u0004\bD\u0010ER*\u0010M\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010F8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001a\u0010S\u001a\u00020N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u00108R\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\r0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010`\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R \u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010g\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR \u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010c¨\u0006k"}, d2 = {"Lz/j1;", "S", "Lz/t2;", "initialState", "<init>", "(Ljava/lang/Object;)V", "", "E", "()V", "Q", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "D", "z", "Lz/j1$b;", "animation", "", "deltaPlayTimeNanos", "O", "(Lz/j1$b;J)V", "a0", "Z", "L", "T", "targetState", "Y", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "fraction", "R", "(FLjava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lz/h0;", "animationSpec", "B", "(Ljava/lang/Object;Lz/h0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lz/h2;", "transition", "f", "(Lz/h2;)V", "g", "M", "N", "<set-?>", "b", "Lk1/o1;", "()Ljava/lang/Object;", "X", "c", "a", "d", "currentState", "Ljava/lang/Object;", "G", "U", "composedTargetState", "e", "Lz/h2;", "J", "K", "()J", "setTotalDurationNanos$animation_core", "(J)V", "totalDurationNanos", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "recalculateTotalDurationNanos", "h", "Lk1/l1;", "()F", "W", "(F)V", "Lkotlinx/coroutines/n;", "i", "Lkotlinx/coroutines/n;", "H", "()Lkotlinx/coroutines/n;", "V", "(Lkotlinx/coroutines/n;)V", "compositionContinuation", "Lrn0/a;", "j", "Lrn0/a;", "I", "()Lrn0/a;", "compositionContinuationMutex", "Lz/d1;", "k", "Lz/d1;", "mutatorMutex", "l", "lastFrameTimeNanos", "Landroidx/collection/q0;", "m", "Landroidx/collection/q0;", "initialValueAnimations", "n", "Lz/j1$b;", "currentAnimation", "Lkotlin/Function1;", "o", "Lkotlin/jvm/functions/Function1;", "firstFrameLambda", "p", "F", "durationScale", "q", "animateOneFrameLambda", "r", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n+ 5 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n+ 6 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 7 ObjectList.kt\nandroidx/collection/MutableObjectList\n+ 8 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,2168:1\n85#2:2169\n117#2,2:2170\n85#2:2172\n117#2,2:2173\n81#3:2175\n114#3,2:2176\n71#4:2178\n34#5,4:2179\n53#5,4:2207\n318#6,11:2183\n318#6,11:2194\n919#7,2:2205\n943#7,4:2217\n947#7,8:2222\n287#8,6:2211\n84#8:2221\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState\n*L\n219#1:2169\n219#1:2170,2\n222#1:2172\n222#1:2173,2\n251#1:2175\n251#1:2176,2\n414#1:2178\n483#1:2179,4\n680#1:2207,4\n524#1:2183,11\n545#1:2194,11\n574#1:2205,2\n308#1:2217,4\n308#1:2222,8\n301#1:2211,6\n308#1:2221\n*E\n"})
public final class j1<S> extends t2<S> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final a f24214r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f24215s = 8;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final o f24216t = new o(0.0f);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final o f24217u = new o(1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 targetState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 currentState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private S composedTargetState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private h2<S> transition;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long totalDurationNanos;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Function0<Unit> recalculateTotalDurationNanos;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final p008k1.l1 fraction;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private kotlinx.coroutines.n<? super S> compositionContinuation;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final rn0.a compositionContinuationMutex;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final d1 mutatorMutex;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long lastFrameTimeNanos;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final androidx.collection.q0<b> initialValueAnimations;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private b currentAnimation;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Function1<Long, Unit> firstFrameLambda;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private float durationScale;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final Function1<Long, Unit> animateOneFrameLambda;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lz/j1$a;", "", "<init>", "()V", "Lz/o;", "ZeroVelocity", "Lz/o;", "b", "()Lz/o;", "Target1", "a", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final o a() {
            return j1.f24217u;
        }

        public final o b() {
            return j1.f24216t;
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\b\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010,\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010.\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010'\u001a\u0004\b \u0010)\"\u0004\b-\u0010+R\"\u00100\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\t\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b/\u0010\rR\"\u00102\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b1\u0010\r¨\u00063"}, d2 = {"Lz/j1$b;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "a", "J", "e", "()J", "n", "(J)V", "progressNanos", "Lz/q3;", "Lz/o;", "b", "Lz/q3;", "()Lz/q3;", "i", "(Lz/q3;)V", "animationSpec", "", "c", "Z", "h", "()Z", "k", "(Z)V", "isComplete", "", "d", "F", "g", "()F", "o", "(F)V", "value", "Lz/o;", "f", "()Lz/o;", "setStart", "(Lz/o;)V", "start", "m", "initialVelocity", "l", "durationNanos", "j", "animationSpecDuration", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private long progressNanos;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private q3<o> animationSpec;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private boolean isComplete;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private float value;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private o start = new o(0.0f);

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private o initialVelocity;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private long durationNanos;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private long animationSpecDuration;

        public final q3<o> a() {
            return this.animationSpec;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getAnimationSpecDuration() {
            return this.animationSpecDuration;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getDurationNanos() {
            return this.durationNanos;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final o getInitialVelocity() {
            return this.initialVelocity;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getProgressNanos() {
            return this.progressNanos;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final o getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final float getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getIsComplete() {
            return this.isComplete;
        }

        public final void i(q3<o> q3Var) {
            this.animationSpec = q3Var;
        }

        public final void j(long j6) {
            this.animationSpecDuration = j6;
        }

        public final void k(boolean z6) {
            this.isComplete = z6;
        }

        public final void l(long j6) {
            this.durationNanos = j6;
        }

        public final void m(o oVar) {
            this.initialVelocity = oVar;
        }

        public final void n(long j6) {
            this.progressNanos = j6;
        }

        public final void o(float f6) {
            this.value = f6;
        }

        public String toString() {
            return "progress nanos: " + this.progressNanos + ", animationSpec: " + this.animationSpec + ", isComplete: " + this.isComplete + ", value: " + this.value + ", start: " + this.start + ", initialVelocity: " + this.initialVelocity + ", durationNanos: " + this.durationNanos + ", animationSpecDuration: " + this.animationSpecDuration;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2", f = "Transition.kt", i = {}, l = {600}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f24242j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ h2<S> f24243k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ j1<S> f24244l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ S f24245m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ h0<Float> f24246n;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1", f = "Transition.kt", i = {0}, l = {2173, 613, 615, 669, 671}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
        @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState$animateTo$2$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,2168:1\n116#2,10:2169\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState$animateTo$2$1\n*L\n611#1:2169,10\n*E\n"})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f24247j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f24248k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f24249l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ j1<S> f24250m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ S f24251n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ h2<S> f24252o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ h0<Float> f24253p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(j1<S> j1Var, S s6, h2<S> h2Var, h0<Float> h0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f24250m = j1Var;
                this.f24251n = s6;
                this.f24252o = h2Var;
                this.f24253p = h0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f24250m, this.f24251n, this.f24252o, this.f24253p, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:32:0x00bb  */
            /* JADX WARN: Code duplicated, block: B:34:0x00c9  */
            /* JADX WARN: Code duplicated, block: B:36:0x00d5  */
            /* JADX WARN: Code duplicated, block: B:38:0x00df  */
            /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
            /* JADX WARN: Code duplicated, block: B:41:0x00ed  */
            /* JADX WARN: Code duplicated, block: B:43:0x00f7 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:44:0x00f9  */
            /* JADX WARN: Code duplicated, block: B:45:0x00ff  */
            /* JADX WARN: Code duplicated, block: B:47:0x0102  */
            /* JADX WARN: Code duplicated, block: B:49:0x0118  */
            /* JADX WARN: Code duplicated, block: B:51:0x0129  */
            /* JADX WARN: Code duplicated, block: B:52:0x012b  */
            /* JADX WARN: Code duplicated, block: B:62:0x015e  */
            /* JADX WARN: Code duplicated, block: B:64:0x0168  */
            /* JADX WARN: Code duplicated, block: B:67:0x019b  */
            /* JADX WARN: Code duplicated, block: B:68:0x01ac  */
            /* JADX WARN: Code duplicated, block: B:73:0x01d9  */
            /* JADX WARN: Code restructure failed: missing block: B:74:0x01e8, code lost:
            
                if (r2.Z(r18) == r1) goto L75;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                rn0.a aVar;
                j1<S> j1Var;
                j1<S> j1Var2;
                j1<S> j1Var3;
                b bVar;
                h0<Float> h0Var;
                q3<o> q3VarA;
                q3<o> q3VarA2;
                o oVarB;
                long jRoundToLong;
                o initialVelocity;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f24249l;
                try {
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        S sB = this.f24250m.b();
                        if (!Intrinsics.areEqual(this.f24251n, sB)) {
                            this.f24250m.L();
                            this.f24250m.W(0.0f);
                            this.f24252o.Y(this.f24251n);
                            this.f24252o.P(0L);
                            this.f24250m.d(sB);
                            this.f24250m.X(this.f24251n);
                        }
                        rn0.a compositionContinuationMutex = this.f24250m.getCompositionContinuationMutex();
                        j1<S> j1Var4 = this.f24250m;
                        this.f24247j = compositionContinuationMutex;
                        this.f24248k = j1Var4;
                        this.f24249l = 1;
                        if (compositionContinuationMutex.i((Object) null, this) != coroutine_suspended) {
                            aVar = compositionContinuationMutex;
                            j1Var = j1Var4;
                        }
                        return coroutine_suspended;
                    }
                    if (i6 == 1) {
                        j1Var = (j1) this.f24248k;
                        aVar = (rn0.a) this.f24247j;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i6 == 2) {
                            ResultKt.throwOnFailure(obj);
                            j1Var2 = this.f24250m;
                            this.f24249l = 3;
                            if (j1Var2.a0(this) != coroutine_suspended) {
                                if (!Intrinsics.areEqual(this.f24250m.a(), this.f24251n)) {
                                    if (this.f24250m.J() < 1.0f) {
                                        bVar = ((j1) this.f24250m).currentAnimation;
                                        h0Var = this.f24253p;
                                        if (h0Var != null) {
                                            q3VarA = h0Var.a((v2<Float, V>) p3.O(FloatCompanionObject.INSTANCE));
                                        } else {
                                            q3VarA = null;
                                        }
                                        if (bVar != null) {
                                            if (bVar != null) {
                                                q3VarA2 = bVar.a();
                                            } else {
                                                q3VarA2 = null;
                                            }
                                            if (q3VarA2 != null) {
                                                long progressNanos = bVar.getProgressNanos();
                                                o start = bVar.getStart();
                                                o oVarA = j1.f24214r.a();
                                                initialVelocity = bVar.getInitialVelocity();
                                                if (initialVelocity == null) {
                                                    initialVelocity = j1.f24214r.b();
                                                }
                                                oVarB = (o) q3VarA2.g(progressNanos, start, oVarA, initialVelocity);
                                            } else if (bVar != null) {
                                                oVarB = j1.f24214r.b();
                                            } else {
                                                oVarB = j1.f24214r.b();
                                            }
                                            if (bVar == null) {
                                                bVar = new b();
                                            }
                                            bVar.i(q3VarA);
                                            bVar.k(false);
                                            bVar.o(this.f24250m.J());
                                            bVar.getStart().e(0, this.f24250m.J());
                                            bVar.l(this.f24250m.getTotalDurationNanos());
                                            bVar.n(0L);
                                            bVar.m(oVarB);
                                            if (q3VarA != null) {
                                                jRoundToLong = q3VarA.b(bVar.getStart(), j1.f24214r.a(), oVarB);
                                            } else {
                                                jRoundToLong = MathKt.roundToLong(this.f24250m.getTotalDurationNanos() * (1.0d - ((double) this.f24250m.J())));
                                            }
                                            bVar.j(jRoundToLong);
                                            ((j1) this.f24250m).currentAnimation = bVar;
                                        } else {
                                            if (bVar != null) {
                                                q3VarA2 = bVar.a();
                                            } else {
                                                q3VarA2 = null;
                                            }
                                            if (q3VarA2 != null) {
                                                long progressNanos2 = bVar.getProgressNanos();
                                                o start2 = bVar.getStart();
                                                o oVarA2 = j1.f24214r.a();
                                                initialVelocity = bVar.getInitialVelocity();
                                                if (initialVelocity == null) {
                                                    initialVelocity = j1.f24214r.b();
                                                }
                                                oVarB = (o) q3VarA2.g(progressNanos2, start2, oVarA2, initialVelocity);
                                            } else if (bVar != null) {
                                                oVarB = j1.f24214r.b();
                                            } else {
                                                oVarB = j1.f24214r.b();
                                            }
                                            if (bVar == null) {
                                                bVar = new b();
                                            }
                                            bVar.i(q3VarA);
                                            bVar.k(false);
                                            bVar.o(this.f24250m.J());
                                            bVar.getStart().e(0, this.f24250m.J());
                                            bVar.l(this.f24250m.getTotalDurationNanos());
                                            bVar.n(0L);
                                            bVar.m(oVarB);
                                            if (q3VarA != null) {
                                                jRoundToLong = q3VarA.b(bVar.getStart(), j1.f24214r.a(), oVarB);
                                            } else {
                                                jRoundToLong = MathKt.roundToLong(this.f24250m.getTotalDurationNanos() * (1.0d - ((double) this.f24250m.J())));
                                            }
                                            bVar.j(jRoundToLong);
                                            ((j1) this.f24250m).currentAnimation = bVar;
                                        }
                                    }
                                    j1Var3 = this.f24250m;
                                    this.f24247j = null;
                                    this.f24248k = null;
                                    this.f24249l = 4;
                                    if (j1Var3.Q(this) != coroutine_suspended) {
                                        this.f24250m.d(this.f24251n);
                                        j1<S> j1Var5 = this.f24250m;
                                        this.f24249l = 5;
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                            return coroutine_suspended;
                        }
                        if (i6 == 3) {
                            ResultKt.throwOnFailure(obj);
                            if (!Intrinsics.areEqual(this.f24250m.a(), this.f24251n)) {
                                if (this.f24250m.J() < 1.0f) {
                                    bVar = ((j1) this.f24250m).currentAnimation;
                                    h0Var = this.f24253p;
                                    if (h0Var != null) {
                                        q3VarA = h0Var.a((v2<Float, V>) p3.O(FloatCompanionObject.INSTANCE));
                                    } else {
                                        q3VarA = null;
                                    }
                                    if (bVar != null || !Intrinsics.areEqual(q3VarA, bVar.a())) {
                                        if (bVar != null) {
                                            q3VarA2 = bVar.a();
                                        } else {
                                            q3VarA2 = null;
                                        }
                                        if (q3VarA2 != null) {
                                            long progressNanos3 = bVar.getProgressNanos();
                                            o start3 = bVar.getStart();
                                            o oVarA3 = j1.f24214r.a();
                                            initialVelocity = bVar.getInitialVelocity();
                                            if (initialVelocity == null) {
                                                initialVelocity = j1.f24214r.b();
                                            }
                                            oVarB = (o) q3VarA2.g(progressNanos3, start3, oVarA3, initialVelocity);
                                        } else if (bVar != null || bVar.getProgressNanos() == 0) {
                                            oVarB = j1.f24214r.b();
                                        } else {
                                            long durationNanos = bVar.getDurationNanos();
                                            if (durationNanos == Long.MIN_VALUE) {
                                                durationNanos = this.f24250m.getTotalDurationNanos();
                                            }
                                            float f6 = durationNanos / 1.0E9f;
                                            oVarB = f6 <= 0.0f ? j1.f24214r.b() : new o(1.0f / f6);
                                        }
                                        if (bVar == null) {
                                            bVar = new b();
                                        }
                                        bVar.i(q3VarA);
                                        bVar.k(false);
                                        bVar.o(this.f24250m.J());
                                        bVar.getStart().e(0, this.f24250m.J());
                                        bVar.l(this.f24250m.getTotalDurationNanos());
                                        bVar.n(0L);
                                        bVar.m(oVarB);
                                        if (q3VarA != null) {
                                            jRoundToLong = q3VarA.b(bVar.getStart(), j1.f24214r.a(), oVarB);
                                        } else {
                                            jRoundToLong = MathKt.roundToLong(this.f24250m.getTotalDurationNanos() * (1.0d - ((double) this.f24250m.J())));
                                        }
                                        bVar.j(jRoundToLong);
                                        ((j1) this.f24250m).currentAnimation = bVar;
                                    }
                                }
                                j1Var3 = this.f24250m;
                                this.f24247j = null;
                                this.f24248k = null;
                                this.f24249l = 4;
                                if (j1Var3.Q(this) != coroutine_suspended) {
                                    this.f24250m.d(this.f24251n);
                                    j1<S> j1Var6 = this.f24250m;
                                    this.f24249l = 5;
                                }
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        if (i6 == 4) {
                            ResultKt.throwOnFailure(obj);
                            this.f24250m.d(this.f24251n);
                            j1<S> j1Var7 = this.f24250m;
                            this.f24249l = 5;
                        } else {
                            if (i6 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                    }
                    this.f24250m.W(0.0f);
                    return Unit.INSTANCE;
                    S sG = j1Var.G();
                    aVar.k((Object) null);
                    if (Intrinsics.areEqual(this.f24251n, sG)) {
                        if (!Intrinsics.areEqual(this.f24250m.a(), this.f24251n)) {
                            if (this.f24250m.J() < 1.0f) {
                                bVar = ((j1) this.f24250m).currentAnimation;
                                h0Var = this.f24253p;
                                if (h0Var != null) {
                                    q3VarA = h0Var.a((v2<Float, V>) p3.O(FloatCompanionObject.INSTANCE));
                                } else {
                                    q3VarA = null;
                                }
                                if (bVar != null) {
                                    if (bVar != null) {
                                        q3VarA2 = bVar.a();
                                    } else {
                                        q3VarA2 = null;
                                    }
                                    if (q3VarA2 != null) {
                                        long progressNanos4 = bVar.getProgressNanos();
                                        o start4 = bVar.getStart();
                                        o oVarA4 = j1.f24214r.a();
                                        initialVelocity = bVar.getInitialVelocity();
                                        if (initialVelocity == null) {
                                            initialVelocity = j1.f24214r.b();
                                        }
                                        oVarB = (o) q3VarA2.g(progressNanos4, start4, oVarA4, initialVelocity);
                                    } else if (bVar != null) {
                                        oVarB = j1.f24214r.b();
                                    } else {
                                        oVarB = j1.f24214r.b();
                                    }
                                    if (bVar == null) {
                                        bVar = new b();
                                    }
                                    bVar.i(q3VarA);
                                    bVar.k(false);
                                    bVar.o(this.f24250m.J());
                                    bVar.getStart().e(0, this.f24250m.J());
                                    bVar.l(this.f24250m.getTotalDurationNanos());
                                    bVar.n(0L);
                                    bVar.m(oVarB);
                                    if (q3VarA != null) {
                                        jRoundToLong = q3VarA.b(bVar.getStart(), j1.f24214r.a(), oVarB);
                                    } else {
                                        jRoundToLong = MathKt.roundToLong(this.f24250m.getTotalDurationNanos() * (1.0d - ((double) this.f24250m.J())));
                                    }
                                    bVar.j(jRoundToLong);
                                    ((j1) this.f24250m).currentAnimation = bVar;
                                } else {
                                    if (bVar != null) {
                                        q3VarA2 = bVar.a();
                                    } else {
                                        q3VarA2 = null;
                                    }
                                    if (q3VarA2 != null) {
                                        long progressNanos5 = bVar.getProgressNanos();
                                        o start5 = bVar.getStart();
                                        o oVarA5 = j1.f24214r.a();
                                        initialVelocity = bVar.getInitialVelocity();
                                        if (initialVelocity == null) {
                                            initialVelocity = j1.f24214r.b();
                                        }
                                        oVarB = (o) q3VarA2.g(progressNanos5, start5, oVarA5, initialVelocity);
                                    } else if (bVar != null) {
                                        oVarB = j1.f24214r.b();
                                    } else {
                                        oVarB = j1.f24214r.b();
                                    }
                                    if (bVar == null) {
                                        bVar = new b();
                                    }
                                    bVar.i(q3VarA);
                                    bVar.k(false);
                                    bVar.o(this.f24250m.J());
                                    bVar.getStart().e(0, this.f24250m.J());
                                    bVar.l(this.f24250m.getTotalDurationNanos());
                                    bVar.n(0L);
                                    bVar.m(oVarB);
                                    if (q3VarA != null) {
                                        jRoundToLong = q3VarA.b(bVar.getStart(), j1.f24214r.a(), oVarB);
                                    } else {
                                        jRoundToLong = MathKt.roundToLong(this.f24250m.getTotalDurationNanos() * (1.0d - ((double) this.f24250m.J())));
                                    }
                                    bVar.j(jRoundToLong);
                                    ((j1) this.f24250m).currentAnimation = bVar;
                                }
                            }
                            j1Var3 = this.f24250m;
                            this.f24247j = null;
                            this.f24248k = null;
                            this.f24249l = 4;
                            if (j1Var3.Q(this) != coroutine_suspended) {
                                this.f24250m.d(this.f24251n);
                                j1<S> j1Var8 = this.f24250m;
                                this.f24249l = 5;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    j1<S> j1Var9 = this.f24250m;
                    this.f24247j = null;
                    this.f24248k = null;
                    this.f24249l = 2;
                    if (j1Var9.D(this) != coroutine_suspended) {
                        j1Var2 = this.f24250m;
                        this.f24249l = 3;
                        if (j1Var2.a0(this) != coroutine_suspended) {
                            if (!Intrinsics.areEqual(this.f24250m.a(), this.f24251n)) {
                                if (this.f24250m.J() < 1.0f) {
                                    bVar = ((j1) this.f24250m).currentAnimation;
                                    h0Var = this.f24253p;
                                    if (h0Var != null) {
                                        q3VarA = h0Var.a((v2<Float, V>) p3.O(FloatCompanionObject.INSTANCE));
                                    } else {
                                        q3VarA = null;
                                    }
                                    if (bVar != null) {
                                        if (bVar != null) {
                                            q3VarA2 = bVar.a();
                                        } else {
                                            q3VarA2 = null;
                                        }
                                        if (q3VarA2 != null) {
                                            long progressNanos6 = bVar.getProgressNanos();
                                            o start6 = bVar.getStart();
                                            o oVarA6 = j1.f24214r.a();
                                            initialVelocity = bVar.getInitialVelocity();
                                            if (initialVelocity == null) {
                                                initialVelocity = j1.f24214r.b();
                                            }
                                            oVarB = (o) q3VarA2.g(progressNanos6, start6, oVarA6, initialVelocity);
                                        } else if (bVar != null) {
                                            oVarB = j1.f24214r.b();
                                        } else {
                                            oVarB = j1.f24214r.b();
                                        }
                                        if (bVar == null) {
                                            bVar = new b();
                                        }
                                        bVar.i(q3VarA);
                                        bVar.k(false);
                                        bVar.o(this.f24250m.J());
                                        bVar.getStart().e(0, this.f24250m.J());
                                        bVar.l(this.f24250m.getTotalDurationNanos());
                                        bVar.n(0L);
                                        bVar.m(oVarB);
                                        if (q3VarA != null) {
                                            jRoundToLong = q3VarA.b(bVar.getStart(), j1.f24214r.a(), oVarB);
                                        } else {
                                            jRoundToLong = MathKt.roundToLong(this.f24250m.getTotalDurationNanos() * (1.0d - ((double) this.f24250m.J())));
                                        }
                                        bVar.j(jRoundToLong);
                                        ((j1) this.f24250m).currentAnimation = bVar;
                                    } else {
                                        if (bVar != null) {
                                            q3VarA2 = bVar.a();
                                        } else {
                                            q3VarA2 = null;
                                        }
                                        if (q3VarA2 != null) {
                                            long progressNanos7 = bVar.getProgressNanos();
                                            o start7 = bVar.getStart();
                                            o oVarA7 = j1.f24214r.a();
                                            initialVelocity = bVar.getInitialVelocity();
                                            if (initialVelocity == null) {
                                                initialVelocity = j1.f24214r.b();
                                            }
                                            oVarB = (o) q3VarA2.g(progressNanos7, start7, oVarA7, initialVelocity);
                                        } else if (bVar != null) {
                                            oVarB = j1.f24214r.b();
                                        } else {
                                            oVarB = j1.f24214r.b();
                                        }
                                        if (bVar == null) {
                                            bVar = new b();
                                        }
                                        bVar.i(q3VarA);
                                        bVar.k(false);
                                        bVar.o(this.f24250m.J());
                                        bVar.getStart().e(0, this.f24250m.J());
                                        bVar.l(this.f24250m.getTotalDurationNanos());
                                        bVar.n(0L);
                                        bVar.m(oVarB);
                                        if (q3VarA != null) {
                                            jRoundToLong = q3VarA.b(bVar.getStart(), j1.f24214r.a(), oVarB);
                                        } else {
                                            jRoundToLong = MathKt.roundToLong(this.f24250m.getTotalDurationNanos() * (1.0d - ((double) this.f24250m.J())));
                                        }
                                        bVar.j(jRoundToLong);
                                        ((j1) this.f24250m).currentAnimation = bVar;
                                    }
                                }
                                j1Var3 = this.f24250m;
                                this.f24247j = null;
                                this.f24248k = null;
                                this.f24249l = 4;
                                if (j1Var3.Q(this) != coroutine_suspended) {
                                    this.f24250m.d(this.f24251n);
                                    j1<S> j1Var10 = this.f24250m;
                                    this.f24249l = 5;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th) {
                    aVar.k((Object) null);
                    throw th;
                }
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(h2<S> h2Var, j1<S> j1Var, S s6, h0<Float> h0Var, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f24243k = h2Var;
            this.f24244l = j1Var;
            this.f24245m = s6;
            this.f24246n = h0Var;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new c(this.f24243k, this.f24244l, this.f24245m, this.f24246n, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f24242j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = new a(this.f24244l, this.f24245m, this.f24243k, this.f24246n, null);
                this.f24242j = 1;
                if (kotlinx.coroutines.q0.g(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.f24243k.G();
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {}, l = {354, 357}, m = "runAnimations", n = {}, s = {})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f24254j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ j1<S> f24255k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f24256l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(j1<S> j1Var, Continuation<? super d> continuation) {
            super(continuation);
            this.f24255k = j1Var;
        }

        public final Object invokeSuspend(Object obj) {
            this.f24254j = obj;
            this.f24256l |= Integer.MIN_VALUE;
            return this.f24255k.Q(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3", f = "Transition.kt", i = {}, l = {489}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f24257j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ S f24258k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ S f24259l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ j1<S> f24260m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ h2<S> f24261n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ float f24262o;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1", f = "Transition.kt", i = {}, l = {511}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f24263j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private /* synthetic */ Object f24264k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ S f24265l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ S f24266m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ j1<S> f24267n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ h2<S> f24268o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ float f24269p;

            /* JADX INFO: renamed from: z.j1$e$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1$1", f = "Transition.kt", i = {}, l = {507}, m = "invokeSuspend", n = {}, s = {})
            static final class C0317a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f24270j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ j1<S> f24271k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0317a(j1<S> j1Var, Continuation<? super C0317a> continuation) {
                    super(2, continuation);
                    this.f24271k = j1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0317a(this.f24271k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f24270j;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        j1<S> j1Var = this.f24271k;
                        this.f24270j = 1;
                        if (j1Var.Q(this) == coroutine_suspended) {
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

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(S s6, S s7, j1<S> j1Var, h2<S> h2Var, float f6, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f24265l = s6;
                this.f24266m = s7;
                this.f24267n = j1Var;
                this.f24268o = h2Var;
                this.f24269p = f6;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f24265l, this.f24266m, this.f24267n, this.f24268o, this.f24269p, continuation);
                aVar.f24264k = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f24263j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f24264k;
                    if (Intrinsics.areEqual(this.f24265l, this.f24266m)) {
                        ((j1) this.f24267n).currentAnimation = null;
                        if (Intrinsics.areEqual(this.f24267n.a(), this.f24265l)) {
                            return Unit.INSTANCE;
                        }
                    } else {
                        this.f24267n.L();
                    }
                    if (!Intrinsics.areEqual(this.f24265l, this.f24266m)) {
                        this.f24268o.Y(this.f24265l);
                        this.f24268o.P(0L);
                        this.f24267n.X(this.f24265l);
                        this.f24268o.L(this.f24269p);
                    }
                    this.f24267n.W(this.f24269p);
                    if (((j1) this.f24267n).initialValueAnimations.h()) {
                        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0317a(this.f24267n, null), 3, (Object) null);
                    } else {
                        ((j1) this.f24267n).lastFrameTimeNanos = Long.MIN_VALUE;
                    }
                    j1<S> j1Var = this.f24267n;
                    this.f24263j = 1;
                    if (j1Var.a0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.f24267n.T();
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(S s6, S s7, j1<S> j1Var, h2<S> h2Var, float f6, Continuation<? super e> continuation) {
            super(1, continuation);
            this.f24258k = s6;
            this.f24259l = s7;
            this.f24260m = j1Var;
            this.f24261n = h2Var;
            this.f24262o = f6;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new e(this.f24258k, this.f24259l, this.f24260m, this.f24261n, this.f24262o, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f24257j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = new a(this.f24258k, this.f24259l, this.f24260m, this.f24261n, this.f24262o, null);
                this.f24257j = 1;
                if (kotlinx.coroutines.q0.g(aVar, this) == coroutine_suspended) {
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

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$snapTo$2", f = "Transition.kt", i = {}, l = {458}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f24272j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ j1<S> f24273k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ S f24274l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ h2<S> f24275m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(j1<S> j1Var, S s6, h2<S> h2Var, Continuation<? super f> continuation) {
            super(1, continuation);
            this.f24273k = j1Var;
            this.f24274l = s6;
            this.f24275m = h2Var;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new f(this.f24273k, this.f24274l, this.f24275m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            float f6;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f24272j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                this.f24273k.E();
                ((j1) this.f24273k).lastFrameTimeNanos = Long.MIN_VALUE;
                this.f24273k.W(0.0f);
                S s6 = this.f24274l;
                if (Intrinsics.areEqual(s6, this.f24273k.a())) {
                    f6 = -4.0f;
                } else {
                    f6 = Intrinsics.areEqual(s6, this.f24273k.b()) ? -5.0f : -3.0f;
                }
                this.f24275m.Y(this.f24274l);
                this.f24275m.P(0L);
                this.f24273k.X(this.f24274l);
                this.f24273k.W(0.0f);
                this.f24273k.d(this.f24274l);
                this.f24275m.L(f6);
                if (f6 == -3.0f) {
                    j1<S> j1Var = this.f24273k;
                    this.f24272j = 1;
                    if (j1Var.a0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.f24275m.G();
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {0, 1}, l = {544, 2169}, m = "waitForComposition", n = {"expectedState", "expectedState"}, s = {"L$0", "L$0"})
    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f24276j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f24277k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ j1<S> f24278l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f24279m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(j1<S> j1Var, Continuation<? super g> continuation) {
            super(continuation);
            this.f24278l = j1Var;
        }

        public final Object invokeSuspend(Object obj) {
            this.f24277k = obj;
            this.f24279m |= Integer.MIN_VALUE;
            return this.f24278l.Z(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {0, 1}, l = {520, 2169}, m = "waitForCompositionAfterTargetStateChange", n = {"expectedState", "expectedState"}, s = {"L$0", "L$0"})
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f24280j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f24281k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ j1<S> f24282l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f24283m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(j1<S> j1Var, Continuation<? super h> continuation) {
            super(continuation);
            this.f24282l = j1Var;
        }

        public final Object invokeSuspend(Object obj) {
            this.f24281k = obj;
            this.f24283m |= Integer.MIN_VALUE;
            return this.f24282l.a0(this);
        }
    }

    public j1(S s6) {
        super(null);
        this.targetState = androidx.compose.runtime.k0.d(s6, null, 2, null);
        this.currentState = androidx.compose.runtime.k0.d(s6, null, 2, null);
        this.composedTargetState = s6;
        this.recalculateTotalDurationNanos = new Function0() { // from class: z.g1
            public final Object invoke() {
                return j1.P(this.f24153a);
            }
        };
        this.fraction = p008k1.c2.a(0.0f);
        this.compositionContinuationMutex = rn0.g.b(false, 1, (Object) null);
        this.mutatorMutex = new d1();
        this.lastFrameTimeNanos = Long.MIN_VALUE;
        this.initialValueAnimations = new androidx.collection.q0<>(0, 1, null);
        this.firstFrameLambda = new Function1() { // from class: z.h1
            public final Object invoke(Object obj) {
                return j1.F(this.f24155a, ((Long) obj).longValue());
            }
        };
        this.animateOneFrameLambda = new Function1() { // from class: z.i1
            public final Object invoke(Object obj) {
                return j1.A(this.f24202a, ((Long) obj).longValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(j1 j1Var, long j6) {
        long j7 = j6 - j1Var.lastFrameTimeNanos;
        j1Var.lastFrameTimeNanos = j6;
        long jRoundToLong = MathKt.roundToLong(j7 / ((double) j1Var.durationScale));
        if (j1Var.initialValueAnimations.h()) {
            androidx.collection.q0<b> q0Var = j1Var.initialValueAnimations;
            Object[] objArr = q0Var.content;
            int i6 = q0Var._size;
            int i7 = 0;
            for (int i8 = 0; i8 < i6; i8++) {
                b bVar = (b) objArr[i8];
                j1Var.O(bVar, jRoundToLong);
                bVar.k(true);
            }
            h2<S> h2Var = j1Var.transition;
            if (h2Var != null) {
                h2Var.X();
            }
            androidx.collection.q0<b> q0Var2 = j1Var.initialValueAnimations;
            int i9 = q0Var2._size;
            Object[] objArr2 = q0Var2.content;
            IntRange intRangeUntil = RangesKt.until(0, i9);
            int first = intRangeUntil.getFirst();
            int last = intRangeUntil.getLast();
            if (first <= last) {
                while (true) {
                    objArr2[first - i7] = objArr2[first];
                    if (((b) objArr2[first]).getIsComplete()) {
                        i7++;
                    }
                    if (first == last) {
                        break;
                    }
                    first++;
                }
            }
            ArraysKt.fill(objArr2, (Object) null, i9 - i7, i9);
            q0Var2._size -= i7;
        }
        b bVar2 = j1Var.currentAnimation;
        if (bVar2 != null) {
            bVar2.l(j1Var.totalDurationNanos);
            j1Var.O(bVar2, jRoundToLong);
            j1Var.W(bVar2.getValue());
            if (bVar2.getValue() == 1.0f) {
                j1Var.currentAnimation = null;
            }
            j1Var.T();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object C(j1 j1Var, Object obj, h0 h0Var, Continuation continuation, int i6, Object obj2) {
        if ((i6 & 1) != 0) {
            obj = j1Var.b();
        }
        if ((i6 & 2) != 0) {
            h0Var = null;
        }
        return j1Var.B(obj, h0Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object D(Continuation<? super Unit> continuation) {
        if (this.lastFrameTimeNanos == Long.MIN_VALUE) {
            Object objC = p008k1.g1.c(this.firstFrameLambda, continuation);
            return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
        }
        Object objZ = z(continuation);
        return objZ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZ : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        h2<S> h2Var = this.transition;
        if (h2Var != null) {
            h2Var.n();
        }
        this.initialValueAnimations.u();
        if (this.currentAnimation != null) {
            this.currentAnimation = null;
            W(1.0f);
            T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(j1 j1Var, long j6) {
        j1Var.lastFrameTimeNanos = j6;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L() {
        h2<S> h2Var = this.transition;
        if (h2Var == null) {
            return;
        }
        b bVar = this.currentAnimation;
        if (bVar == null) {
            if (this.totalDurationNanos <= 0 || J() == 1.0f || Intrinsics.areEqual(a(), b())) {
                bVar = null;
            } else {
                bVar = new b();
                bVar.o(J());
                long j6 = this.totalDurationNanos;
                bVar.l(j6);
                bVar.j(MathKt.roundToLong(j6 * (1.0d - ((double) J()))));
                bVar.getStart().e(0, J());
            }
        }
        if (bVar != null) {
            bVar.l(this.totalDurationNanos);
            this.initialValueAnimations.n(bVar);
            h2Var.O(bVar);
        }
        this.currentAnimation = null;
    }

    private final void O(b animation, long deltaPlayTimeNanos) {
        long progressNanos = animation.getProgressNanos() + deltaPlayTimeNanos;
        animation.n(progressNanos);
        long animationSpecDuration = animation.getAnimationSpecDuration();
        if (progressNanos >= animationSpecDuration) {
            animation.o(1.0f);
            return;
        }
        q3<o> q3VarA = animation.a();
        if (q3VarA == null) {
            float f6 = progressNanos / animationSpecDuration;
            animation.o((animation.getStart().a(0) * (1 - f6)) + (f6 * 1.0f));
        } else {
            o start = animation.getStart();
            o oVar = f24217u;
            o initialVelocity = animation.getInitialVelocity();
            if (initialVelocity == null) {
                initialVelocity = f24216t;
            }
            animation.o(RangesKt.coerceIn(((o) q3VarA.e(progressNanos, start, oVar, initialVelocity)).a(0), 0.0f, 1.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(j1 j1Var) {
        h2<S> h2Var = j1Var.transition;
        j1Var.totalDurationNanos = h2Var != null ? h2Var.x() : 0L;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Q(Continuation<? super Unit> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i6 = dVar.f24256l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                dVar.f24256l = i6 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, continuation);
            }
        } else {
            dVar = new d(this, continuation);
        }
        Object obj = dVar.f24254j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = dVar.f24256l;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.initialValueAnimations.g() && this.currentAnimation == null) {
                return Unit.INSTANCE;
            }
            if (b2.E(dVar.getContext()) == 0.0f) {
                E();
                this.lastFrameTimeNanos = Long.MIN_VALUE;
                return Unit.INSTANCE;
            }
            if (this.lastFrameTimeNanos == Long.MIN_VALUE) {
                Function1<Long, Unit> function1 = this.firstFrameLambda;
                dVar.f24256l = 1;
                if (p008k1.g1.c(function1, dVar) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i7 != 1 && i7 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            if (!this.initialValueAnimations.h() && this.currentAnimation == null) {
                this.lastFrameTimeNanos = Long.MIN_VALUE;
                return Unit.INSTANCE;
            }
            dVar.f24256l = 2;
        } while (z(dVar) != coroutine_suspended);
        return coroutine_suspended;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object S(j1 j1Var, float f6, Object obj, Continuation continuation, int i6, Object obj2) {
        if ((i6 & 2) != 0) {
            obj = j1Var.b();
        }
        return j1Var.R(f6, obj, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T() {
        h2<S> h2Var = this.transition;
        if (h2Var == null) {
            return;
        }
        h2Var.N(MathKt.roundToLong(((double) J()) * h2Var.x()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W(float f6) {
        this.fraction.o(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x0084  */
    /* JADX WARN: Code duplicated, block: B:29:0x0087  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Z(Continuation<? super Unit> continuation) {
        g gVar;
        Object objB;
        Object obj;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i6 = gVar.f24279m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                gVar.f24279m = i6 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, continuation);
            }
        } else {
            gVar = new g(this, continuation);
        }
        Object obj2 = gVar.f24277k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = gVar.f24279m;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj2);
            objB = b();
            rn0.a aVar = this.compositionContinuationMutex;
            gVar.f24276j = objB;
            gVar.f24279m = 1;
            if (rn0.a.a.a(aVar, (Object) null, gVar, 1, (Object) null) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i7 == 1) {
            Object obj3 = gVar.f24276j;
            ResultKt.throwOnFailure(obj2);
            objB = obj3;
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = gVar.f24276j;
            ResultKt.throwOnFailure(obj2);
        }
        if (Intrinsics.areEqual(obj2, obj)) {
            return Unit.INSTANCE;
        }
        this.lastFrameTimeNanos = Long.MIN_VALUE;
        throw new CancellationException("targetState while waiting for composition");
        gVar.f24276j = objB;
        gVar.f24279m = 2;
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(gVar), 1);
        pVar.D();
        V(pVar);
        rn0.a.a.c(getCompositionContinuationMutex(), (Object) null, 1, (Object) null);
        Object objV = pVar.v();
        if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(gVar);
        }
        if (objV != coroutine_suspended) {
            obj = objB;
            obj2 = objV;
            if (Intrinsics.areEqual(obj2, obj)) {
                return Unit.INSTANCE;
            }
            this.lastFrameTimeNanos = Long.MIN_VALUE;
            throw new CancellationException("targetState while waiting for composition");
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x0095, please report this as an issue */
    public final Object a0(Continuation<? super Unit> continuation) {
        h hVar;
        Object objB;
        Object obj;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i6 = hVar.f24283m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                hVar.f24283m = i6 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, continuation);
            }
        } else {
            hVar = new h(this, continuation);
        }
        Object obj2 = hVar.f24281k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = hVar.f24283m;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj2);
            objB = b();
            rn0.a aVar = this.compositionContinuationMutex;
            hVar.f24280j = objB;
            hVar.f24283m = 1;
            if (rn0.a.a.a(aVar, (Object) null, hVar, 1, (Object) null) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i7 == 1) {
            Object obj3 = hVar.f24280j;
            ResultKt.throwOnFailure(obj2);
            objB = obj3;
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = hVar.f24280j;
            ResultKt.throwOnFailure(obj2);
        }
        if (!Intrinsics.areEqual(obj2, obj)) {
            this.lastFrameTimeNanos = Long.MIN_VALUE;
            throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
        }
        return Unit.INSTANCE;
        if (!Intrinsics.areEqual(objB, this.composedTargetState)) {
            hVar.f24280j = objB;
            hVar.f24283m = 2;
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(hVar), 1);
            pVar.D();
            V(pVar);
            rn0.a.a.c(getCompositionContinuationMutex(), (Object) null, 1, (Object) null);
            Object objV = pVar.v();
            if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(hVar);
            }
            if (objV != coroutine_suspended) {
                obj = objB;
                obj2 = objV;
                if (!Intrinsics.areEqual(obj2, obj)) {
                    this.lastFrameTimeNanos = Long.MIN_VALUE;
                    throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
                }
            }
            return coroutine_suspended;
        }
        rn0.a.a.c(this.compositionContinuationMutex, (Object) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    private final Object z(Continuation<? super Unit> continuation) {
        float fE = b2.E(continuation.getContext());
        if (fE <= 0.0f) {
            E();
            return Unit.INSTANCE;
        }
        this.durationScale = fE;
        Object objC = p008k1.g1.c(this.animateOneFrameLambda, continuation);
        return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
    }

    public final Object B(S s6, h0<Float> h0Var, Continuation<? super Unit> continuation) {
        Object objE;
        h2<S> h2Var = this.transition;
        return (h2Var != null && (objE = d1.e(this.mutatorMutex, null, new c(h2Var, this, s6, h0Var, null), continuation, 1, null)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objE : Unit.INSTANCE;
    }

    public final S G() {
        return this.composedTargetState;
    }

    public final kotlinx.coroutines.n<S> H() {
        return this.compositionContinuation;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final rn0.a getCompositionContinuationMutex() {
        return this.compositionContinuationMutex;
    }

    public final float J() {
        return this.fraction.a();
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final long getTotalDurationNanos() {
        return this.totalDurationNanos;
    }

    public final void M() {
        s2.v().k(this, s2.f24396a, this.recalculateTotalDurationNanos);
    }

    public final void N() {
        long j6 = this.totalDurationNanos;
        M();
        long j7 = this.totalDurationNanos;
        if (j6 != j7) {
            b bVar = this.currentAnimation;
            if (bVar == null) {
                if (j7 != 0) {
                    T();
                    return;
                }
                return;
            }
            long progressNanos = bVar.getProgressNanos();
            long j8 = this.totalDurationNanos;
            if (progressNanos > j8) {
                E();
                return;
            }
            bVar.l(j8);
            if (bVar.a() == null) {
                bVar.j(MathKt.roundToLong((1.0d - ((double) bVar.getStart().a(0))) * this.totalDurationNanos));
            }
        }
    }

    public final Object R(float f6, S s6, Continuation<? super Unit> continuation) {
        boolean z6 = false;
        if (0.0f <= f6 && f6 <= 1.0f) {
            z6 = true;
        }
        if (!z6) {
            e1.a("Expecting fraction between 0 and 1. Got " + f6);
        }
        h2<S> h2Var = this.transition;
        if (h2Var == null) {
            return Unit.INSTANCE;
        }
        Object objE = d1.e(this.mutatorMutex, null, new e(s6, b(), this, h2Var, f6, null), continuation, 1, null);
        return objE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE : Unit.INSTANCE;
    }

    public final void U(S s6) {
        this.composedTargetState = s6;
    }

    public final void V(kotlinx.coroutines.n<? super S> nVar) {
        this.compositionContinuation = nVar;
    }

    public void X(S s6) {
        this.targetState.setValue(s6);
    }

    public final Object Y(S s6, Continuation<? super Unit> continuation) {
        Object objE;
        h2<S> h2Var = this.transition;
        if (h2Var == null) {
            return Unit.INSTANCE;
        }
        return (!(Intrinsics.areEqual(a(), s6) && Intrinsics.areEqual(b(), s6)) && (objE = d1.e(this.mutatorMutex, null, new f(this, s6, h2Var, null), continuation, 1, null)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objE : Unit.INSTANCE;
    }

    @Override // z.t2
    public S a() {
        return (S) this.currentState.getValue();
    }

    @Override // z.t2
    public S b() {
        return (S) this.targetState.getValue();
    }

    @Override // z.t2
    public void d(S s6) {
        this.currentState.setValue(s6);
    }

    @Override // z.t2
    public void f(h2<S> transition) {
        h2<S> h2Var = this.transition;
        if (!(h2Var == null || Intrinsics.areEqual(transition, h2Var))) {
            e1.b("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.transition + ", new instance: " + transition);
        }
        this.transition = transition;
    }

    @Override // z.t2
    public void g() {
        this.transition = null;
        s2.v().g(this);
    }
}
