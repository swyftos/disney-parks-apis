package a0;

import androidx.core.app.FrameMetricsAggregator;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.q4;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 j*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002*/B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0013\u0010\nJ\u0010\u0010\u0014\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0018\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001c\u001a\u00020\u00062\b\b\u0001\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u0017\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ,\u0010 \u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00028\u00002\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001eH\u0086@¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\u00020\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"H\u0010¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0010¢\u0006\u0004\b&\u0010\bJ\u000f\u0010'\u001a\u00020\u0006H\u0000¢\u0006\u0004\b'\u0010\bJ\u000f\u0010(\u001a\u00020\u0006H\u0000¢\u0006\u0004\b(\u0010\bR+\u0010\u0017\u001a\u00028\u00002\u0006\u0010)\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,\"\u0004\b-\u0010\u0005R+\u00101\u001a\u00028\u00002\u0006\u0010)\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010+\u001a\u0004\b/\u0010,\"\u0004\b0\u0010\u0005R\"\u00105\u001a\u00028\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u00102\u001a\u0004\b3\u0010,\"\u0004\b4\u0010\u0005R\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\"\u0010=\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00060>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010?R+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001a8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\b8\u0010C\"\u0004\bD\u0010ER*\u0010M\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010F8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001a\u0010S\u001a\u00020N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u00108R\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\r0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010`\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R \u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010g\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR \u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010c¨\u0006k"}, d2 = {"La0/k1;", "S", "La0/u2;", "initialState", "<init>", "(Ljava/lang/Object;)V", "", "E", "()V", "Q", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "D", "z", "La0/k1$b;", "animation", "", "deltaPlayTimeNanos", "O", "(La0/k1$b;J)V", "a0", "Z", "L", "T", "targetState", "Y", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "fraction", "R", "(FLjava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "La0/h0;", "animationSpec", "B", "(Ljava/lang/Object;La0/h0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "La0/i2;", "transition", "f", "(La0/i2;)V", "g", "M", "N", "<set-?>", "b", "Ln1/b2;", "()Ljava/lang/Object;", "X", "c", "a", "d", "currentState", "Ljava/lang/Object;", "G", "U", "composedTargetState", "e", "La0/i2;", "J", "K", "()J", "setTotalDurationNanos$animation_core", "(J)V", "totalDurationNanos", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "recalculateTotalDurationNanos", "h", "Ln1/y1;", "()F", "W", "(F)V", "Lkotlinx/coroutines/n;", "i", "Lkotlinx/coroutines/n;", "H", "()Lkotlinx/coroutines/n;", "V", "(Lkotlinx/coroutines/n;)V", "compositionContinuation", "Lgn0/a;", "j", "Lgn0/a;", "I", "()Lgn0/a;", "compositionContinuationMutex", "La0/e1;", "k", "La0/e1;", "mutatorMutex", "l", "lastFrameTimeNanos", "Landroidx/collection/q0;", "m", "Landroidx/collection/q0;", "initialValueAnimations", "n", "La0/k1$b;", "currentAnimation", "Lkotlin/Function1;", "o", "Lkotlin/jvm/functions/Function1;", "firstFrameLambda", "p", "F", "durationScale", "q", "animateOneFrameLambda", "r", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n+ 5 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n+ 6 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 7 ObjectList.kt\nandroidx/collection/MutableObjectList\n+ 8 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,2168:1\n85#2:2169\n117#2,2:2170\n85#2:2172\n117#2,2:2173\n81#3:2175\n114#3,2:2176\n71#4:2178\n34#5,4:2179\n53#5,4:2207\n318#6,11:2183\n318#6,11:2194\n919#7,2:2205\n943#7,4:2217\n947#7,8:2222\n287#8,6:2211\n84#8:2221\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState\n*L\n219#1:2169\n219#1:2170,2\n222#1:2172\n222#1:2173,2\n251#1:2175\n251#1:2176,2\n414#1:2178\n483#1:2179,4\n680#1:2207,4\n524#1:2183,11\n545#1:2194,11\n574#1:2205,2\n308#1:2217,4\n308#1:2222,8\n301#1:2211,6\n308#1:2221\n*E\n"})
public final class k1<S> extends u2<S> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    private static final a f199r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f200s = 8;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    private static final o f201t = new o(0.0f);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    private static final o f202u = new o(1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 targetState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 currentState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private S composedTargetState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private i2<S> transition;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long totalDurationNanos;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<Unit> recalculateTotalDurationNanos;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.y1 fraction;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private kotlinx.coroutines.n<? super S> compositionContinuation;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final gn0.a compositionContinuationMutex;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final e1 mutatorMutex;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long lastFrameTimeNanos;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.collection.q0<b> initialValueAnimations;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private b currentAnimation;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<Long, Unit> firstFrameLambda;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private float durationScale;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<Long, Unit> animateOneFrameLambda;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"La0/k1$a;", "", "<init>", "()V", "La0/o;", "ZeroVelocity", "La0/o;", "b", "()La0/o;", "Target1", "a", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final o a() {
            return k1.f202u;
        }

        @NotNull
        public final o b() {
            return k1.f201t;
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\b\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010,\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010.\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010'\u001a\u0004\b \u0010)\"\u0004\b-\u0010+R\"\u00100\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\t\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b/\u0010\rR\"\u00102\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b1\u0010\r¨\u00063"}, d2 = {"La0/k1$b;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "a", "J", "e", "()J", "n", "(J)V", "progressNanos", "La0/r3;", "La0/o;", "b", "La0/r3;", "()La0/r3;", "i", "(La0/r3;)V", "animationSpec", "", "c", "Z", "h", "()Z", "k", "(Z)V", "isComplete", "", "d", "F", "g", "()F", "o", "(F)V", "value", "La0/o;", "f", "()La0/o;", "setStart", "(La0/o;)V", "start", "m", "initialVelocity", "l", "durationNanos", "j", "animationSpecDuration", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private long progressNanos;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private r3<o> animationSpec;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private boolean isComplete;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private float value;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private o start = new o(0.0f);

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private o initialVelocity;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private long durationNanos;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private long animationSpecDuration;

        @Nullable
        public final r3<o> a() {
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

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final o getInitialVelocity() {
            return this.initialVelocity;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getProgressNanos() {
            return this.progressNanos;
        }

        @NotNull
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

        public final void i(@Nullable r3<o> r3Var) {
            this.animationSpec = r3Var;
        }

        public final void j(long j6) {
            this.animationSpecDuration = j6;
        }

        public final void k(boolean z5) {
            this.isComplete = z5;
        }

        public final void l(long j6) {
            this.durationNanos = j6;
        }

        public final void m(@Nullable o oVar) {
            this.initialVelocity = oVar;
        }

        public final void n(long j6) {
            this.progressNanos = j6;
        }

        public final void o(float f6) {
            this.value = f6;
        }

        @NotNull
        public String toString() {
            return "progress nanos: " + this.progressNanos + ", animationSpec: " + this.animationSpec + ", isComplete: " + this.isComplete + ", value: " + this.value + ", start: " + this.start + ", initialVelocity: " + this.initialVelocity + ", durationNanos: " + this.durationNanos + ", animationSpecDuration: " + this.animationSpecDuration;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2", f = "Transition.kt", i = {}, l = {600}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f227o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ i2<S> f228p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k1<S> f229q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ S f230r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ h0<Float> f231s;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1", f = "Transition.kt", i = {0}, l = {2173, 613, 615, 669, 671}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
        @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState$animateTo$2$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,2168:1\n116#2,10:2169\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState$animateTo$2$1\n*L\n611#1:2169,10\n*E\n"})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f232o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            Object f233p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            int f234q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ k1<S> f235r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ S f236s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ i2<S> f237t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ h0<Float> f238u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k1<S> k1Var, S s5, i2<S> i2Var, h0<Float> h0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f235r = k1Var;
                this.f236s = s5;
                this.f237t = i2Var;
                this.f238u = h0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f235r, this.f236s, this.f237t, this.f238u, continuation);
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
                gn0.a aVar;
                k1<S> k1Var;
                k1<S> k1Var2;
                k1<S> k1Var3;
                b bVar;
                h0<Float> h0Var;
                r3<o> r3VarA;
                r3<o> r3VarA2;
                o oVarB;
                long jRoundToLong;
                o initialVelocity;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f234q;
                try {
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        S sB = this.f235r.b();
                        if (!Intrinsics.areEqual(this.f236s, sB)) {
                            this.f235r.L();
                            this.f235r.W(0.0f);
                            this.f237t.Y(this.f236s);
                            this.f237t.P(0L);
                            this.f235r.d(sB);
                            this.f235r.X(this.f236s);
                        }
                        gn0.a compositionContinuationMutex = this.f235r.getCompositionContinuationMutex();
                        k1<S> k1Var4 = this.f235r;
                        this.f232o = compositionContinuationMutex;
                        this.f233p = k1Var4;
                        this.f234q = 1;
                        if (compositionContinuationMutex.q((Object) null, this) != coroutine_suspended) {
                            aVar = compositionContinuationMutex;
                            k1Var = k1Var4;
                        }
                        return coroutine_suspended;
                    }
                    if (i6 == 1) {
                        k1Var = (k1) this.f233p;
                        aVar = (gn0.a) this.f232o;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i6 == 2) {
                            ResultKt.throwOnFailure(obj);
                            k1Var2 = this.f235r;
                            this.f234q = 3;
                            if (k1Var2.a0(this) != coroutine_suspended) {
                                if (!Intrinsics.areEqual(this.f235r.a(), this.f236s)) {
                                    if (this.f235r.J() < 1.0f) {
                                        bVar = ((k1) this.f235r).currentAnimation;
                                        h0Var = this.f238u;
                                        if (h0Var != null) {
                                            r3VarA = h0Var.a((w2<Float, V>) q3.O(FloatCompanionObject.INSTANCE));
                                        } else {
                                            r3VarA = null;
                                        }
                                        if (bVar != null) {
                                            if (bVar != null) {
                                                r3VarA2 = bVar.a();
                                            } else {
                                                r3VarA2 = null;
                                            }
                                            if (r3VarA2 != null) {
                                                long progressNanos = bVar.getProgressNanos();
                                                o start = bVar.getStart();
                                                o oVarA = k1.f199r.a();
                                                initialVelocity = bVar.getInitialVelocity();
                                                if (initialVelocity == null) {
                                                    initialVelocity = k1.f199r.b();
                                                }
                                                oVarB = (o) r3VarA2.d(progressNanos, start, oVarA, initialVelocity);
                                            } else if (bVar != null) {
                                                oVarB = k1.f199r.b();
                                            } else {
                                                oVarB = k1.f199r.b();
                                            }
                                            if (bVar == null) {
                                                bVar = new b();
                                            }
                                            bVar.i(r3VarA);
                                            bVar.k(false);
                                            bVar.o(this.f235r.J());
                                            bVar.getStart().e(0, this.f235r.J());
                                            bVar.l(this.f235r.getTotalDurationNanos());
                                            bVar.n(0L);
                                            bVar.m(oVarB);
                                            if (r3VarA != null) {
                                                jRoundToLong = r3VarA.b(bVar.getStart(), k1.f199r.a(), oVarB);
                                            } else {
                                                jRoundToLong = MathKt.roundToLong(this.f235r.getTotalDurationNanos() * (1.0d - ((double) this.f235r.J())));
                                            }
                                            bVar.j(jRoundToLong);
                                            ((k1) this.f235r).currentAnimation = bVar;
                                        } else {
                                            if (bVar != null) {
                                                r3VarA2 = bVar.a();
                                            } else {
                                                r3VarA2 = null;
                                            }
                                            if (r3VarA2 != null) {
                                                long progressNanos2 = bVar.getProgressNanos();
                                                o start2 = bVar.getStart();
                                                o oVarA2 = k1.f199r.a();
                                                initialVelocity = bVar.getInitialVelocity();
                                                if (initialVelocity == null) {
                                                    initialVelocity = k1.f199r.b();
                                                }
                                                oVarB = (o) r3VarA2.d(progressNanos2, start2, oVarA2, initialVelocity);
                                            } else if (bVar != null) {
                                                oVarB = k1.f199r.b();
                                            } else {
                                                oVarB = k1.f199r.b();
                                            }
                                            if (bVar == null) {
                                                bVar = new b();
                                            }
                                            bVar.i(r3VarA);
                                            bVar.k(false);
                                            bVar.o(this.f235r.J());
                                            bVar.getStart().e(0, this.f235r.J());
                                            bVar.l(this.f235r.getTotalDurationNanos());
                                            bVar.n(0L);
                                            bVar.m(oVarB);
                                            if (r3VarA != null) {
                                                jRoundToLong = r3VarA.b(bVar.getStart(), k1.f199r.a(), oVarB);
                                            } else {
                                                jRoundToLong = MathKt.roundToLong(this.f235r.getTotalDurationNanos() * (1.0d - ((double) this.f235r.J())));
                                            }
                                            bVar.j(jRoundToLong);
                                            ((k1) this.f235r).currentAnimation = bVar;
                                        }
                                    }
                                    k1Var3 = this.f235r;
                                    this.f232o = null;
                                    this.f233p = null;
                                    this.f234q = 4;
                                    if (k1Var3.Q(this) != coroutine_suspended) {
                                        this.f235r.d(this.f236s);
                                        k1<S> k1Var5 = this.f235r;
                                        this.f234q = 5;
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                            return coroutine_suspended;
                        }
                        if (i6 == 3) {
                            ResultKt.throwOnFailure(obj);
                            if (!Intrinsics.areEqual(this.f235r.a(), this.f236s)) {
                                if (this.f235r.J() < 1.0f) {
                                    bVar = ((k1) this.f235r).currentAnimation;
                                    h0Var = this.f238u;
                                    if (h0Var != null) {
                                        r3VarA = h0Var.a((w2<Float, V>) q3.O(FloatCompanionObject.INSTANCE));
                                    } else {
                                        r3VarA = null;
                                    }
                                    if (bVar != null || !Intrinsics.areEqual(r3VarA, bVar.a())) {
                                        if (bVar != null) {
                                            r3VarA2 = bVar.a();
                                        } else {
                                            r3VarA2 = null;
                                        }
                                        if (r3VarA2 != null) {
                                            long progressNanos3 = bVar.getProgressNanos();
                                            o start3 = bVar.getStart();
                                            o oVarA3 = k1.f199r.a();
                                            initialVelocity = bVar.getInitialVelocity();
                                            if (initialVelocity == null) {
                                                initialVelocity = k1.f199r.b();
                                            }
                                            oVarB = (o) r3VarA2.d(progressNanos3, start3, oVarA3, initialVelocity);
                                        } else if (bVar != null || bVar.getProgressNanos() == 0) {
                                            oVarB = k1.f199r.b();
                                        } else {
                                            long durationNanos = bVar.getDurationNanos();
                                            if (durationNanos == Long.MIN_VALUE) {
                                                durationNanos = this.f235r.getTotalDurationNanos();
                                            }
                                            float f6 = durationNanos / 1.0E9f;
                                            oVarB = f6 <= 0.0f ? k1.f199r.b() : new o(1.0f / f6);
                                        }
                                        if (bVar == null) {
                                            bVar = new b();
                                        }
                                        bVar.i(r3VarA);
                                        bVar.k(false);
                                        bVar.o(this.f235r.J());
                                        bVar.getStart().e(0, this.f235r.J());
                                        bVar.l(this.f235r.getTotalDurationNanos());
                                        bVar.n(0L);
                                        bVar.m(oVarB);
                                        if (r3VarA != null) {
                                            jRoundToLong = r3VarA.b(bVar.getStart(), k1.f199r.a(), oVarB);
                                        } else {
                                            jRoundToLong = MathKt.roundToLong(this.f235r.getTotalDurationNanos() * (1.0d - ((double) this.f235r.J())));
                                        }
                                        bVar.j(jRoundToLong);
                                        ((k1) this.f235r).currentAnimation = bVar;
                                    }
                                }
                                k1Var3 = this.f235r;
                                this.f232o = null;
                                this.f233p = null;
                                this.f234q = 4;
                                if (k1Var3.Q(this) != coroutine_suspended) {
                                    this.f235r.d(this.f236s);
                                    k1<S> k1Var6 = this.f235r;
                                    this.f234q = 5;
                                }
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        if (i6 == 4) {
                            ResultKt.throwOnFailure(obj);
                            this.f235r.d(this.f236s);
                            k1<S> k1Var7 = this.f235r;
                            this.f234q = 5;
                        } else {
                            if (i6 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                    }
                    this.f235r.W(0.0f);
                    return Unit.INSTANCE;
                    S sG = k1Var.G();
                    aVar.u((Object) null);
                    if (Intrinsics.areEqual(this.f236s, sG)) {
                        if (!Intrinsics.areEqual(this.f235r.a(), this.f236s)) {
                            if (this.f235r.J() < 1.0f) {
                                bVar = ((k1) this.f235r).currentAnimation;
                                h0Var = this.f238u;
                                if (h0Var != null) {
                                    r3VarA = h0Var.a((w2<Float, V>) q3.O(FloatCompanionObject.INSTANCE));
                                } else {
                                    r3VarA = null;
                                }
                                if (bVar != null) {
                                    if (bVar != null) {
                                        r3VarA2 = bVar.a();
                                    } else {
                                        r3VarA2 = null;
                                    }
                                    if (r3VarA2 != null) {
                                        long progressNanos4 = bVar.getProgressNanos();
                                        o start4 = bVar.getStart();
                                        o oVarA4 = k1.f199r.a();
                                        initialVelocity = bVar.getInitialVelocity();
                                        if (initialVelocity == null) {
                                            initialVelocity = k1.f199r.b();
                                        }
                                        oVarB = (o) r3VarA2.d(progressNanos4, start4, oVarA4, initialVelocity);
                                    } else if (bVar != null) {
                                        oVarB = k1.f199r.b();
                                    } else {
                                        oVarB = k1.f199r.b();
                                    }
                                    if (bVar == null) {
                                        bVar = new b();
                                    }
                                    bVar.i(r3VarA);
                                    bVar.k(false);
                                    bVar.o(this.f235r.J());
                                    bVar.getStart().e(0, this.f235r.J());
                                    bVar.l(this.f235r.getTotalDurationNanos());
                                    bVar.n(0L);
                                    bVar.m(oVarB);
                                    if (r3VarA != null) {
                                        jRoundToLong = r3VarA.b(bVar.getStart(), k1.f199r.a(), oVarB);
                                    } else {
                                        jRoundToLong = MathKt.roundToLong(this.f235r.getTotalDurationNanos() * (1.0d - ((double) this.f235r.J())));
                                    }
                                    bVar.j(jRoundToLong);
                                    ((k1) this.f235r).currentAnimation = bVar;
                                } else {
                                    if (bVar != null) {
                                        r3VarA2 = bVar.a();
                                    } else {
                                        r3VarA2 = null;
                                    }
                                    if (r3VarA2 != null) {
                                        long progressNanos5 = bVar.getProgressNanos();
                                        o start5 = bVar.getStart();
                                        o oVarA5 = k1.f199r.a();
                                        initialVelocity = bVar.getInitialVelocity();
                                        if (initialVelocity == null) {
                                            initialVelocity = k1.f199r.b();
                                        }
                                        oVarB = (o) r3VarA2.d(progressNanos5, start5, oVarA5, initialVelocity);
                                    } else if (bVar != null) {
                                        oVarB = k1.f199r.b();
                                    } else {
                                        oVarB = k1.f199r.b();
                                    }
                                    if (bVar == null) {
                                        bVar = new b();
                                    }
                                    bVar.i(r3VarA);
                                    bVar.k(false);
                                    bVar.o(this.f235r.J());
                                    bVar.getStart().e(0, this.f235r.J());
                                    bVar.l(this.f235r.getTotalDurationNanos());
                                    bVar.n(0L);
                                    bVar.m(oVarB);
                                    if (r3VarA != null) {
                                        jRoundToLong = r3VarA.b(bVar.getStart(), k1.f199r.a(), oVarB);
                                    } else {
                                        jRoundToLong = MathKt.roundToLong(this.f235r.getTotalDurationNanos() * (1.0d - ((double) this.f235r.J())));
                                    }
                                    bVar.j(jRoundToLong);
                                    ((k1) this.f235r).currentAnimation = bVar;
                                }
                            }
                            k1Var3 = this.f235r;
                            this.f232o = null;
                            this.f233p = null;
                            this.f234q = 4;
                            if (k1Var3.Q(this) != coroutine_suspended) {
                                this.f235r.d(this.f236s);
                                k1<S> k1Var8 = this.f235r;
                                this.f234q = 5;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    k1<S> k1Var9 = this.f235r;
                    this.f232o = null;
                    this.f233p = null;
                    this.f234q = 2;
                    if (k1Var9.D(this) != coroutine_suspended) {
                        k1Var2 = this.f235r;
                        this.f234q = 3;
                        if (k1Var2.a0(this) != coroutine_suspended) {
                            if (!Intrinsics.areEqual(this.f235r.a(), this.f236s)) {
                                if (this.f235r.J() < 1.0f) {
                                    bVar = ((k1) this.f235r).currentAnimation;
                                    h0Var = this.f238u;
                                    if (h0Var != null) {
                                        r3VarA = h0Var.a((w2<Float, V>) q3.O(FloatCompanionObject.INSTANCE));
                                    } else {
                                        r3VarA = null;
                                    }
                                    if (bVar != null) {
                                        if (bVar != null) {
                                            r3VarA2 = bVar.a();
                                        } else {
                                            r3VarA2 = null;
                                        }
                                        if (r3VarA2 != null) {
                                            long progressNanos6 = bVar.getProgressNanos();
                                            o start6 = bVar.getStart();
                                            o oVarA6 = k1.f199r.a();
                                            initialVelocity = bVar.getInitialVelocity();
                                            if (initialVelocity == null) {
                                                initialVelocity = k1.f199r.b();
                                            }
                                            oVarB = (o) r3VarA2.d(progressNanos6, start6, oVarA6, initialVelocity);
                                        } else if (bVar != null) {
                                            oVarB = k1.f199r.b();
                                        } else {
                                            oVarB = k1.f199r.b();
                                        }
                                        if (bVar == null) {
                                            bVar = new b();
                                        }
                                        bVar.i(r3VarA);
                                        bVar.k(false);
                                        bVar.o(this.f235r.J());
                                        bVar.getStart().e(0, this.f235r.J());
                                        bVar.l(this.f235r.getTotalDurationNanos());
                                        bVar.n(0L);
                                        bVar.m(oVarB);
                                        if (r3VarA != null) {
                                            jRoundToLong = r3VarA.b(bVar.getStart(), k1.f199r.a(), oVarB);
                                        } else {
                                            jRoundToLong = MathKt.roundToLong(this.f235r.getTotalDurationNanos() * (1.0d - ((double) this.f235r.J())));
                                        }
                                        bVar.j(jRoundToLong);
                                        ((k1) this.f235r).currentAnimation = bVar;
                                    } else {
                                        if (bVar != null) {
                                            r3VarA2 = bVar.a();
                                        } else {
                                            r3VarA2 = null;
                                        }
                                        if (r3VarA2 != null) {
                                            long progressNanos7 = bVar.getProgressNanos();
                                            o start7 = bVar.getStart();
                                            o oVarA7 = k1.f199r.a();
                                            initialVelocity = bVar.getInitialVelocity();
                                            if (initialVelocity == null) {
                                                initialVelocity = k1.f199r.b();
                                            }
                                            oVarB = (o) r3VarA2.d(progressNanos7, start7, oVarA7, initialVelocity);
                                        } else if (bVar != null) {
                                            oVarB = k1.f199r.b();
                                        } else {
                                            oVarB = k1.f199r.b();
                                        }
                                        if (bVar == null) {
                                            bVar = new b();
                                        }
                                        bVar.i(r3VarA);
                                        bVar.k(false);
                                        bVar.o(this.f235r.J());
                                        bVar.getStart().e(0, this.f235r.J());
                                        bVar.l(this.f235r.getTotalDurationNanos());
                                        bVar.n(0L);
                                        bVar.m(oVarB);
                                        if (r3VarA != null) {
                                            jRoundToLong = r3VarA.b(bVar.getStart(), k1.f199r.a(), oVarB);
                                        } else {
                                            jRoundToLong = MathKt.roundToLong(this.f235r.getTotalDurationNanos() * (1.0d - ((double) this.f235r.J())));
                                        }
                                        bVar.j(jRoundToLong);
                                        ((k1) this.f235r).currentAnimation = bVar;
                                    }
                                }
                                k1Var3 = this.f235r;
                                this.f232o = null;
                                this.f233p = null;
                                this.f234q = 4;
                                if (k1Var3.Q(this) != coroutine_suspended) {
                                    this.f235r.d(this.f236s);
                                    k1<S> k1Var10 = this.f235r;
                                    this.f234q = 5;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th) {
                    aVar.u((Object) null);
                    throw th;
                }
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i2<S> i2Var, k1<S> k1Var, S s5, h0<Float> h0Var, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f228p = i2Var;
            this.f229q = k1Var;
            this.f230r = s5;
            this.f231s = h0Var;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new c(this.f228p, this.f229q, this.f230r, this.f231s, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f227o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = new a(this.f229q, this.f230r, this.f228p, this.f231s, null);
                this.f227o = 1;
                if (kotlinx.coroutines.q0.g(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.f228p.G();
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {}, l = {354, 357}, m = "runAnimations", n = {}, s = {})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f239o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k1<S> f240p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f241q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(k1<S> k1Var, Continuation<? super d> continuation) {
            super(continuation);
            this.f240p = k1Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f239o = obj;
            this.f241q |= androidx.customview.widget.a.INVALID_ID;
            return this.f240p.Q(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3", f = "Transition.kt", i = {}, l = {489}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f242o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ S f243p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ S f244q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k1<S> f245r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ i2<S> f246s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ float f247t;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1", f = "Transition.kt", i = {}, l = {FrameMetricsAggregator.EVERY_DURATION}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f248o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private /* synthetic */ Object f249p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ S f250q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ S f251r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ k1<S> f252s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ i2<S> f253t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ float f254u;

            /* JADX INFO: renamed from: a0.k1$e$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1$1", f = "Transition.kt", i = {}, l = {507}, m = "invokeSuspend", n = {}, s = {})
            static final class C0003a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f255o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ k1<S> f256p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0003a(k1<S> k1Var, Continuation<? super C0003a> continuation) {
                    super(2, continuation);
                    this.f256p = k1Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0003a(this.f256p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f255o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        k1<S> k1Var = this.f256p;
                        this.f255o = 1;
                        if (k1Var.Q(this) == coroutine_suspended) {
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
            a(S s5, S s6, k1<S> k1Var, i2<S> i2Var, float f6, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f250q = s5;
                this.f251r = s6;
                this.f252s = k1Var;
                this.f253t = i2Var;
                this.f254u = f6;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f250q, this.f251r, this.f252s, this.f253t, this.f254u, continuation);
                aVar.f249p = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f248o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f249p;
                    if (Intrinsics.areEqual(this.f250q, this.f251r)) {
                        ((k1) this.f252s).currentAnimation = null;
                        if (Intrinsics.areEqual(this.f252s.a(), this.f250q)) {
                            return Unit.INSTANCE;
                        }
                    } else {
                        this.f252s.L();
                    }
                    if (!Intrinsics.areEqual(this.f250q, this.f251r)) {
                        this.f253t.Y(this.f250q);
                        this.f253t.P(0L);
                        this.f252s.X(this.f250q);
                        this.f253t.L(this.f254u);
                    }
                    this.f252s.W(this.f254u);
                    if (((k1) this.f252s).initialValueAnimations.h()) {
                        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0003a(this.f252s, null), 3, (Object) null);
                    } else {
                        ((k1) this.f252s).lastFrameTimeNanos = Long.MIN_VALUE;
                    }
                    k1<S> k1Var = this.f252s;
                    this.f248o = 1;
                    if (k1Var.a0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.f252s.T();
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(S s5, S s6, k1<S> k1Var, i2<S> i2Var, float f6, Continuation<? super e> continuation) {
            super(1, continuation);
            this.f243p = s5;
            this.f244q = s6;
            this.f245r = k1Var;
            this.f246s = i2Var;
            this.f247t = f6;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new e(this.f243p, this.f244q, this.f245r, this.f246s, this.f247t, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f242o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = new a(this.f243p, this.f244q, this.f245r, this.f246s, this.f247t, null);
                this.f242o = 1;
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f257o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k1<S> f258p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ S f259q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ i2<S> f260r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(k1<S> k1Var, S s5, i2<S> i2Var, Continuation<? super f> continuation) {
            super(1, continuation);
            this.f258p = k1Var;
            this.f259q = s5;
            this.f260r = i2Var;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new f(this.f258p, this.f259q, this.f260r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            float f6;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f257o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                this.f258p.E();
                ((k1) this.f258p).lastFrameTimeNanos = Long.MIN_VALUE;
                this.f258p.W(0.0f);
                S s5 = this.f259q;
                if (Intrinsics.areEqual(s5, this.f258p.a())) {
                    f6 = -4.0f;
                } else {
                    f6 = Intrinsics.areEqual(s5, this.f258p.b()) ? -5.0f : -3.0f;
                }
                this.f260r.Y(this.f259q);
                this.f260r.P(0L);
                this.f258p.X(this.f259q);
                this.f258p.W(0.0f);
                this.f258p.d(this.f259q);
                this.f260r.L(f6);
                if (f6 == -3.0f) {
                    k1<S> k1Var = this.f258p;
                    this.f257o = 1;
                    if (k1Var.a0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.f260r.G();
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {0, 1}, l = {544, 2169}, m = "waitForComposition", n = {"expectedState", "expectedState"}, s = {"L$0", "L$0"})
    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f261o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f262p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k1<S> f263q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f264r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(k1<S> k1Var, Continuation<? super g> continuation) {
            super(continuation);
            this.f263q = k1Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f262p = obj;
            this.f264r |= androidx.customview.widget.a.INVALID_ID;
            return this.f263q.Z(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {0, 1}, l = {520, 2169}, m = "waitForCompositionAfterTargetStateChange", n = {"expectedState", "expectedState"}, s = {"L$0", "L$0"})
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f265o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f266p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k1<S> f267q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f268r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(k1<S> k1Var, Continuation<? super h> continuation) {
            super(continuation);
            this.f267q = k1Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f266p = obj;
            this.f268r |= androidx.customview.widget.a.INVALID_ID;
            return this.f267q.a0(this);
        }
    }

    public k1(S s5) {
        super(null);
        this.targetState = q4.d(s5, null, 2, null);
        this.currentState = q4.d(s5, null, 2, null);
        this.composedTargetState = s5;
        this.recalculateTotalDurationNanos = new Function0() { // from class: a0.h1
            public final Object invoke() {
                return k1.P(this.f136a);
            }
        };
        this.fraction = p008n1.r2.a(0.0f);
        this.compositionContinuationMutex = gn0.g.b(false, 1, (Object) null);
        this.mutatorMutex = new e1();
        this.lastFrameTimeNanos = Long.MIN_VALUE;
        this.initialValueAnimations = new androidx.collection.q0<>(0, 1, null);
        this.firstFrameLambda = new Function1() { // from class: a0.i1
            public final Object invoke(Object obj) {
                return k1.F(this.f140a, ((Long) obj).longValue());
            }
        };
        this.animateOneFrameLambda = new Function1() { // from class: a0.j1
            public final Object invoke(Object obj) {
                return k1.A(this.f194a, ((Long) obj).longValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(k1 k1Var, long j6) {
        long j7 = j6 - k1Var.lastFrameTimeNanos;
        k1Var.lastFrameTimeNanos = j6;
        long jRoundToLong = MathKt.roundToLong(j7 / ((double) k1Var.durationScale));
        if (k1Var.initialValueAnimations.h()) {
            androidx.collection.q0<b> q0Var = k1Var.initialValueAnimations;
            Object[] objArr = q0Var.content;
            int i6 = q0Var._size;
            int i7 = 0;
            for (int i8 = 0; i8 < i6; i8++) {
                b bVar = (b) objArr[i8];
                k1Var.O(bVar, jRoundToLong);
                bVar.k(true);
            }
            i2<S> i2Var = k1Var.transition;
            if (i2Var != null) {
                i2Var.X();
            }
            androidx.collection.q0<b> q0Var2 = k1Var.initialValueAnimations;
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
        b bVar2 = k1Var.currentAnimation;
        if (bVar2 != null) {
            bVar2.l(k1Var.totalDurationNanos);
            k1Var.O(bVar2, jRoundToLong);
            k1Var.W(bVar2.getValue());
            if (bVar2.getValue() == 1.0f) {
                k1Var.currentAnimation = null;
            }
            k1Var.T();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object C(k1 k1Var, Object obj, h0 h0Var, Continuation continuation, int i6, Object obj2) {
        if ((i6 & 1) != 0) {
            obj = k1Var.b();
        }
        if ((i6 & 2) != 0) {
            h0Var = null;
        }
        return k1Var.B(obj, h0Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object D(Continuation<? super Unit> continuation) {
        if (this.lastFrameTimeNanos == Long.MIN_VALUE) {
            Object objC = p008n1.t1.c(this.firstFrameLambda, continuation);
            return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
        }
        Object objZ = z(continuation);
        return objZ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZ : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        i2<S> i2Var = this.transition;
        if (i2Var != null) {
            i2Var.n();
        }
        this.initialValueAnimations.u();
        if (this.currentAnimation != null) {
            this.currentAnimation = null;
            W(1.0f);
            T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(k1 k1Var, long j6) {
        k1Var.lastFrameTimeNanos = j6;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L() {
        i2<S> i2Var = this.transition;
        if (i2Var == null) {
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
            i2Var.O(bVar);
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
        r3<o> r3VarA = animation.a();
        if (r3VarA == null) {
            float f6 = progressNanos / animationSpecDuration;
            animation.o((animation.getStart().a(0) * (1 - f6)) + (f6 * 1.0f));
        } else {
            o start = animation.getStart();
            o oVar = f202u;
            o initialVelocity = animation.getInitialVelocity();
            if (initialVelocity == null) {
                initialVelocity = f201t;
            }
            animation.o(RangesKt.coerceIn(((o) r3VarA.c(progressNanos, start, oVar, initialVelocity)).a(0), 0.0f, 1.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(k1 k1Var) {
        i2<S> i2Var = k1Var.transition;
        k1Var.totalDurationNanos = i2Var != null ? i2Var.x() : 0L;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Q(Continuation<? super Unit> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i6 = dVar.f241q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar.f241q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar = new d(this, continuation);
            }
        } else {
            dVar = new d(this, continuation);
        }
        Object obj = dVar.f239o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = dVar.f241q;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.initialValueAnimations.g() && this.currentAnimation == null) {
                return Unit.INSTANCE;
            }
            if (c2.E(dVar.getContext()) == 0.0f) {
                E();
                this.lastFrameTimeNanos = Long.MIN_VALUE;
                return Unit.INSTANCE;
            }
            if (this.lastFrameTimeNanos == Long.MIN_VALUE) {
                Function1<Long, Unit> function1 = this.firstFrameLambda;
                dVar.f241q = 1;
                if (p008n1.t1.c(function1, dVar) != coroutine_suspended) {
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
            dVar.f241q = 2;
        } while (z(dVar) != coroutine_suspended);
        return coroutine_suspended;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object S(k1 k1Var, float f6, Object obj, Continuation continuation, int i6, Object obj2) {
        if ((i6 & 2) != 0) {
            obj = k1Var.b();
        }
        return k1Var.R(f6, obj, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T() {
        i2<S> i2Var = this.transition;
        if (i2Var == null) {
            return;
        }
        i2Var.N(MathKt.roundToLong(((double) J()) * i2Var.x()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W(float f6) {
        this.fraction.n(f6);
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
            int i6 = gVar.f264r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                gVar.f264r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                gVar = new g(this, continuation);
            }
        } else {
            gVar = new g(this, continuation);
        }
        Object obj2 = gVar.f262p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = gVar.f264r;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj2);
            objB = b();
            gn0.a aVar = this.compositionContinuationMutex;
            gVar.f261o = objB;
            gVar.f264r = 1;
            if (gn0.a.a.a(aVar, (Object) null, gVar, 1, (Object) null) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i7 == 1) {
            Object obj3 = gVar.f261o;
            ResultKt.throwOnFailure(obj2);
            objB = obj3;
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = gVar.f261o;
            ResultKt.throwOnFailure(obj2);
        }
        if (Intrinsics.areEqual(obj2, obj)) {
            return Unit.INSTANCE;
        }
        this.lastFrameTimeNanos = Long.MIN_VALUE;
        throw new CancellationException("targetState while waiting for composition");
        gVar.f261o = objB;
        gVar.f264r = 2;
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(gVar), 1);
        pVar.C();
        V(pVar);
        gn0.a.a.c(getCompositionContinuationMutex(), (Object) null, 1, (Object) null);
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(gVar);
        }
        if (objU != coroutine_suspended) {
            obj = objB;
            obj2 = objU;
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
            int i6 = hVar.f268r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                hVar.f268r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                hVar = new h(this, continuation);
            }
        } else {
            hVar = new h(this, continuation);
        }
        Object obj2 = hVar.f266p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = hVar.f268r;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj2);
            objB = b();
            gn0.a aVar = this.compositionContinuationMutex;
            hVar.f265o = objB;
            hVar.f268r = 1;
            if (gn0.a.a.a(aVar, (Object) null, hVar, 1, (Object) null) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i7 == 1) {
            Object obj3 = hVar.f265o;
            ResultKt.throwOnFailure(obj2);
            objB = obj3;
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = hVar.f265o;
            ResultKt.throwOnFailure(obj2);
        }
        if (!Intrinsics.areEqual(obj2, obj)) {
            this.lastFrameTimeNanos = Long.MIN_VALUE;
            throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
        }
        return Unit.INSTANCE;
        if (!Intrinsics.areEqual(objB, this.composedTargetState)) {
            hVar.f265o = objB;
            hVar.f268r = 2;
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(hVar), 1);
            pVar.C();
            V(pVar);
            gn0.a.a.c(getCompositionContinuationMutex(), (Object) null, 1, (Object) null);
            Object objU = pVar.u();
            if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(hVar);
            }
            if (objU != coroutine_suspended) {
                obj = objB;
                obj2 = objU;
                if (!Intrinsics.areEqual(obj2, obj)) {
                    this.lastFrameTimeNanos = Long.MIN_VALUE;
                    throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
                }
            }
            return coroutine_suspended;
        }
        gn0.a.a.c(this.compositionContinuationMutex, (Object) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    private final Object z(Continuation<? super Unit> continuation) {
        float fE = c2.E(continuation.getContext());
        if (fE <= 0.0f) {
            E();
            return Unit.INSTANCE;
        }
        this.durationScale = fE;
        Object objC = p008n1.t1.c(this.animateOneFrameLambda, continuation);
        return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
    }

    @Nullable
    public final Object B(S s5, @Nullable h0<Float> h0Var, @NotNull Continuation<? super Unit> continuation) {
        Object objE;
        i2<S> i2Var = this.transition;
        return (i2Var != null && (objE = e1.e(this.mutatorMutex, null, new c(i2Var, this, s5, h0Var, null), continuation, 1, null)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objE : Unit.INSTANCE;
    }

    public final S G() {
        return this.composedTargetState;
    }

    @Nullable
    public final kotlinx.coroutines.n<S> H() {
        return this.compositionContinuation;
    }

    @NotNull
    /* JADX INFO: renamed from: I, reason: from getter */
    public final gn0.a getCompositionContinuationMutex() {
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
        t2.v().k(this, t2.f383a, this.recalculateTotalDurationNanos);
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

    @Nullable
    public final Object R(float f6, S s5, @NotNull Continuation<? super Unit> continuation) {
        boolean z5 = false;
        if (0.0f <= f6 && f6 <= 1.0f) {
            z5 = true;
        }
        if (!z5) {
            f1.a("Expecting fraction between 0 and 1. Got " + f6);
        }
        i2<S> i2Var = this.transition;
        if (i2Var == null) {
            return Unit.INSTANCE;
        }
        Object objE = e1.e(this.mutatorMutex, null, new e(s5, b(), this, i2Var, f6, null), continuation, 1, null);
        return objE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE : Unit.INSTANCE;
    }

    public final void U(S s5) {
        this.composedTargetState = s5;
    }

    public final void V(@Nullable kotlinx.coroutines.n<? super S> nVar) {
        this.compositionContinuation = nVar;
    }

    public void X(S s5) {
        this.targetState.setValue(s5);
    }

    @Nullable
    public final Object Y(S s5, @NotNull Continuation<? super Unit> continuation) {
        Object objE;
        i2<S> i2Var = this.transition;
        if (i2Var == null) {
            return Unit.INSTANCE;
        }
        return (!(Intrinsics.areEqual(a(), s5) && Intrinsics.areEqual(b(), s5)) && (objE = e1.e(this.mutatorMutex, null, new f(this, s5, i2Var, null), continuation, 1, null)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objE : Unit.INSTANCE;
    }

    @Override // a0.u2
    public S a() {
        return (S) this.currentState.getValue();
    }

    @Override // a0.u2
    public S b() {
        return (S) this.targetState.getValue();
    }

    @Override // a0.u2
    public void d(S s5) {
        this.currentState.setValue(s5);
    }

    @Override // a0.u2
    public void f(@NotNull i2<S> transition) {
        i2<S> i2Var = this.transition;
        if (!(i2Var == null || Intrinsics.areEqual(transition, i2Var))) {
            f1.b("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.transition + ", new instance: " + transition);
        }
        this.transition = transition;
    }

    @Override // a0.u2
    public void g() {
        this.transition = null;
        t2.v().g(this);
    }
}
