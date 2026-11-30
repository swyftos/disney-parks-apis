package kotlin;

import a0.b;
import a0.k;
import androidx.customview.widget.a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.C0305u0;
import p001d0.p0;
import p001d0.v0;
import p008n1.b2;
import p008n1.j4;
import p008n1.q4;
import p008n1.r2;
import p008n1.v4;
import p008n1.y1;
import x1.c0;
import x1.d0;
import x1.z;
import zm0.i;
import zm0.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 .*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001#BD\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J8\u0010\u001b\u001a\u00020\u00102\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0016H\u0080@¢\u0006\u0004\b\u001b\u0010\u001cJ(\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00028\u00002\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0087@¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\"\u0010\u0012R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R5\u0010\f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R+\u00102\u001a\u00028\u00002\u0006\u0010+\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R+\u00108\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010-\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010>\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010@\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010;R\u001c\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010-RC\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00162\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00168@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010-\u001a\u0004\bD\u0010E\"\u0004\bF\u0010\u0019R&\u0010J\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00160H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010IR\"\u0010Q\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010U\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bR\u0010L\u001a\u0004\bS\u0010N\"\u0004\bT\u0010PRO\u0010Z\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050V2\u0018\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050V8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010-\u001a\u0004\bW\u0010X\"\u0004\bL\u0010YR+\u0010]\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00058@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bD\u0010;\u001a\u0004\b[\u0010N\"\u0004\b\\\u0010PR/\u0010c\u001a\u0004\u0018\u00010^2\b\u0010+\u001a\u0004\u0018\u00010^8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010-\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001a\u0010h\u001a\u00020d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010e\u001a\u0004\bf\u0010gR\u0017\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00050i8F¢\u0006\u0006\u001a\u0004\bj\u0010kR\u001a\u0010\u001d\u001a\u00028\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\bn\u0010o\u001a\u0004\bm\u0010/¨\u0006p"}, d2 = {"Lc1/h8;", "T", "", "initialValue", "La0/k;", "", "animationSpec", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newValue", "", "confirmStateChange", "<init>", "(Ljava/lang/Object;La0/k;Lkotlin/jvm/functions/Function1;)V", "target", "", "H", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spec", "i", "(FLa0/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "newAnchors", "m", "(Ljava/util/Map;)V", "oldAnchors", "A", "(Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetValue", "anim", "j", "(Ljava/lang/Object;La0/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "velocity", "z", "a", "La0/k;", "o", "()La0/k;", "b", "Lkotlin/jvm/functions/Function1;", "p", "()Lkotlin/jvm/functions/Function1;", "<set-?>", "c", "Ln1/b2;", "q", "()Ljava/lang/Object;", "D", "(Ljava/lang/Object;)V", "currentValue", "d", "x", "()Z", "C", "(Z)V", "isAnimationRunning", "Ln1/y1;", "e", "Ln1/y1;", "offsetState", "f", "overflowState", "g", "absoluteOffset", "Ln1/b2;", "h", "animationTarget", "n", "()Ljava/util/Map;", "B", "anchors", "Lzm0/i;", "Lzm0/i;", "latestNonEmptyAnchorsFlow", "k", "F", "getMinBound$material", "()F", "setMinBound$material", "(F)V", "minBound", "l", "getMaxBound$material", "setMaxBound$material", "maxBound", "Lkotlin/Function2;", "v", "()Lkotlin/jvm/functions/Function2;", "(Lkotlin/jvm/functions/Function2;)V", "thresholds", "w", "G", "velocityThreshold", "Lc1/c6;", "t", "()Lc1/c6;", "E", "(Lc1/c6;)V", "resistance", "Ld0/v0;", "Ld0/v0;", "r", "()Ld0/v0;", "draggableState", "Ln1/v4;", "s", "()Ln1/v4;", "offset", "u", "getTargetValue$annotations", "()V", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Deprecated(message = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.")
@SourceDebugExtension({"SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableState\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,881:1\n17#2:882\n19#2:886\n46#3:883\n51#3:885\n105#4:884\n85#5:887\n117#5,2:888\n85#5:890\n117#5,2:891\n85#5:893\n117#5,2:894\n85#5:925\n117#5,2:926\n85#5:931\n117#5,2:932\n1#6:896\n2341#7,14:897\n2341#7,14:911\n81#8:928\n114#8,2:929\n*S KotlinDebug\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableState\n*L\n131#1:882\n131#1:886\n131#1:883\n131#1:885\n131#1:884\n97#1:887\n97#1:888,2\n101#1:890\n101#1:891,2\n128#1:893\n128#1:894,2\n191#1:925\n191#1:926,2\n195#1:931\n195#1:932,2\n170#1:897,14\n176#1:911,14\n193#1:928\n193#1:929,2\n*E\n"})
public class h8<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k<Float> animationSpec;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<T, Boolean> confirmStateChange;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 currentValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 isAnimationRunning = q4.d(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y1 offsetState = r2.a(0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y1 overflowState = r2.a(0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y1 absoluteOffset = r2.a(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2<Float> animationTarget = q4.d(null, null, 2, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 anchors = q4.d(MapsKt.emptyMap(), null, 2, null);

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final i<Map<Float, T>> latestNonEmptyAnchorsFlow = zm0.k.f0(new g(j4.p(new Function0() { // from class: c1.c8
        public final Object invoke() {
            return h8.y(this.f8851a);
        }
    })), 1);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private float minBound = Float.NEGATIVE_INFINITY;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private float maxBound = Float.POSITIVE_INFINITY;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 thresholds = q4.d(new Function2() { // from class: c1.d8
        public final Object invoke(Object obj, Object obj2) {
            return Float.valueOf(h8.I(((Float) obj).floatValue(), ((Float) obj2).floatValue()));
        }
    }, null, 2, null);

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y1 velocityThreshold = r2.a(0.0f);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 resistance = q4.d(null, null, 2, null);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v0 draggableState = C0305u0.b(new Function1() { // from class: c1.e8
        public final Object invoke(Object obj) {
            return h8.l(this.f8929a, ((Float) obj).floatValue());
        }
    });

    /* JADX INFO: renamed from: c1.h8$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f\u0012\u0004\u0012\u00028\u00010\u000b\"\b\b\u0001\u0010\u0004*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lc1/h8$a;", "", "<init>", "()V", "T", "La0/k;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmStateChange", "Lx1/z;", "Lc1/h8;", "c", "(La0/k;Lkotlin/jvm/functions/Function1;)Lx1/z;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object d(d0 d0Var, h8 h8Var) {
            return h8Var.q();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final h8 e(k kVar, Function1 function1, Object obj) {
            return new h8(obj, kVar, function1);
        }

        @NotNull
        public final <T> z<h8<T>, T> c(@NotNull final k<Float> animationSpec, @NotNull final Function1<? super T, Boolean> confirmStateChange) {
            return c0.e(new Function2() { // from class: c1.f8
                public final Object invoke(Object obj, Object obj2) {
                    return h8.Companion.d((d0) obj, (h8) obj2);
                }
            }, new Function1() { // from class: c1.g8
                public final Object invoke(Object obj) {
                    return h8.Companion.e(animationSpec, confirmStateChange, obj);
                }
            });
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/p0;", "", "<anonymous>", "(Ld0/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.SwipeableState$animateInternalToOffset$2", f = "Swipeable.kt", i = {}, l = {217}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f9094o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f9095p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ h8<T> f9096q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ float f9097r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ k<Float> f9098s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(h8<T> h8Var, float f6, k<Float> kVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f9096q = h8Var;
            this.f9097r = f6;
            this.f9098s = kVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(p0 p0Var, Ref.FloatRef floatRef, a0.b bVar) {
            p0Var.a(((Number) bVar.n()).floatValue() - floatRef.element);
            floatRef.element = ((Number) bVar.n()).floatValue();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f9096q, this.f9097r, this.f9098s, continuation);
            bVar.f9095p = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object objG;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f9094o;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    final p0 p0Var = (p0) this.f9095p;
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    floatRef.element = ((h8) this.f9096q).absoluteOffset.a();
                    ((h8) this.f9096q).animationTarget.setValue(Boxing.boxFloat(this.f9097r));
                    this.f9096q.C(true);
                    a0.b bVarB = a0.c.b(floatRef.element, 0.0f, 2, null);
                    Float fBoxFloat = Boxing.boxFloat(this.f9097r);
                    k<Float> kVar = this.f9098s;
                    Function1 function1 = new Function1() { // from class: c1.i8
                        public final Object invoke(Object obj2) {
                            return h8.b.d(p0Var, floatRef, (b) obj2);
                        }
                    };
                    this.f9094o = 1;
                    objG = a0.b.g(bVarB, fBoxFloat, kVar, null, function1, this, 4, null);
                    if (objG == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objG = obj;
                }
                ((h8) this.f9096q).animationTarget.setValue(null);
                this.f9096q.C(false);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                ((h8) this.f9096q).animationTarget.setValue(null);
                this.f9096q.C(false);
                throw th;
            }
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableState$animateTo$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,881:1\n1#2:882\n487#3,7:883\n*S KotlinDebug\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableState$animateTo$2\n*L\n334#1:883,7\n*E\n"})
    static final class c<T> implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ T f9099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h8<T> f9100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k<Float> f9101c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.SwipeableState$animateTo$2", f = "Swipeable.kt", i = {0}, l = {327}, m = "emit", n = {"anchors"}, s = {"L$0"})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f9102o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ Object f9103p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ c<T> f9104q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            int f9105r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(c<? super T> cVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f9104q = cVar;
            }

            public final Object invokeSuspend(Object obj) {
                this.f9103p = obj;
                this.f9105r |= androidx.customview.widget.a.INVALID_ID;
                return this.f9104q.emit(null, this);
            }
        }

        c(T t5, h8<T> h8Var, k<Float> kVar) {
            this.f9099a = t5;
            this.f9100b = h8Var;
            this.f9101c = kVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(Map<Float, ? extends T> map, Continuation<? super Unit> continuation) {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i6 = aVar.f9105r;
                if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                    aVar.f9105r = i6 - androidx.customview.widget.a.INVALID_ID;
                } else {
                    aVar = new a(this, continuation);
                }
            } else {
                aVar = new a(this, continuation);
            }
            Object obj = aVar.f9103p;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i7 = aVar.f9105r;
            try {
                if (i7 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Float fH = b8.h(map, this.f9099a);
                    if (fH == null) {
                        throw new IllegalArgumentException("The target value must have an associated anchor.");
                    }
                    h8<T> h8Var = this.f9100b;
                    float fFloatValue = fH.floatValue();
                    k<Float> kVar = this.f9101c;
                    aVar.f9102o = map;
                    aVar.f9105r = 1;
                    if (h8Var.i(fFloatValue, kVar, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    map = (Map) aVar.f9102o;
                    ResultKt.throwOnFailure(obj);
                }
                float fA = ((h8) this.f9100b).absoluteOffset.a();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<Float, ? extends T> entry : map.entrySet()) {
                    if (Math.abs(entry.getKey().floatValue() - fA) < 0.5f) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Object objFirstOrNull = CollectionsKt.firstOrNull(linkedHashMap.values());
                if (objFirstOrNull == null) {
                    objFirstOrNull = this.f9100b.q();
                }
                this.f9100b.D(objFirstOrNull);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                float fA2 = ((h8) this.f9100b).absoluteOffset.a();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<Float, ? extends T> entry2 : map.entrySet()) {
                    if (Math.abs(entry2.getKey().floatValue() - fA2) < 0.5f) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                Object objFirstOrNull2 = CollectionsKt.firstOrNull(linkedHashMap2.values());
                if (objFirstOrNull2 == null) {
                    objFirstOrNull2 = this.f9100b.q();
                }
                this.f9100b.D(objFirstOrNull2);
                throw th;
            }
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d<T> implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h8<T> f9106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f9107b;

        d(h8<T> h8Var, float f6) {
            this.f9106a = h8Var;
            this.f9107b = f6;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(Map<Float, ? extends T> map, Continuation<? super Unit> continuation) {
            Float fH = b8.h(map, this.f9106a.q());
            Intrinsics.checkNotNull(fH);
            float fFloatValue = fH.floatValue();
            T t5 = map.get(Boxing.boxFloat(b8.f(this.f9106a.s().getValue().floatValue(), fFloatValue, map.keySet(), this.f9106a.v(), this.f9107b, this.f9106a.w())));
            if (t5 != null && ((Boolean) this.f9106a.p().invoke(t5)).booleanValue()) {
                Object objK = h8.k(this.f9106a, t5, null, continuation, 2, null);
                return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
            }
            h8<T> h8Var = this.f9106a;
            Object objI = h8Var.i(fFloatValue, h8Var.o(), continuation);
            return objI == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objI : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.SwipeableState", f = "Swipeable.kt", i = {1, 1, 2, 2}, l = {154, 179, 182}, m = "processNewAnchors$material", n = {"newAnchors", "targetOffset", "newAnchors", "targetOffset"}, s = {"L$0", "F$0", "L$0", "F$0"})
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f9108o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f9109p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f9110q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ h8<T> f9111r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f9112s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(h8<T> h8Var, Continuation<? super e> continuation) {
            super(continuation);
            this.f9111r = h8Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9110q = obj;
            this.f9112s |= a.INVALID_ID;
            return this.f9111r.A(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/p0;", "", "<anonymous>", "(Ld0/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.SwipeableState$snapInternalToOffset$2", f = "Swipeable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f9113o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f9114p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f9115q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ h8<T> f9116r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(float f6, h8<T> h8Var, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f9115q = f6;
            this.f9116r = h8Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f9115q, this.f9116r, continuation);
            fVar.f9114p = obj;
            return fVar;
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f9113o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((p0) this.f9114p).a(this.f9115q - ((h8) this.f9116r).absoluteOffset.a());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,111:1\n47#2,5:112\n*E\n"})
    public static final class g implements i<Map<Float, ? extends T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f9117a;

        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Swipeable.kt\nandroidx/compose/material/SwipeableState\n*L\n1#1,218:1\n18#2:219\n19#2:221\n131#3:220\n*E\n"})
        public static final class a<T> implements j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j f9118a;

            /* JADX INFO: renamed from: c1.h8$g$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.material.SwipeableState$special$$inlined$filter$1$2", f = "Swipeable.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
            public static final class C0121a extends ContinuationImpl {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                /* synthetic */ Object f9119o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                int f9120p;

                public C0121a(Continuation continuation) {
                    super(continuation);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f9119o = obj;
                    this.f9120p |= androidx.customview.widget.a.INVALID_ID;
                    return a.this.emit(null, this);
                }
            }

            public a(j jVar) {
                this.f9118a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Nullable
            public final Object emit(Object obj, @NotNull Continuation continuation) {
                C0121a c0121a;
                if (continuation instanceof C0121a) {
                    c0121a = (C0121a) continuation;
                    int i6 = c0121a.f9120p;
                    if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                        c0121a.f9120p = i6 - androidx.customview.widget.a.INVALID_ID;
                    } else {
                        c0121a = new C0121a(continuation);
                    }
                } else {
                    c0121a = new C0121a(continuation);
                }
                Object obj2 = c0121a.f9119o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i7 = c0121a.f9120p;
                if (i7 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    j jVar = this.f9118a;
                    if (!((Map) obj).isEmpty()) {
                        c0121a.f9120p = 1;
                        if (jVar.emit(obj, c0121a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public g(i iVar) {
            this.f9117a = iVar;
        }

        @Nullable
        public Object collect(@NotNull j jVar, @NotNull Continuation continuation) {
            Object objCollect = this.f9117a.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h8(T t5, @NotNull k<Float> kVar, @NotNull Function1<? super T, Boolean> function1) {
        this.animationSpec = kVar;
        this.confirmStateChange = function1;
        this.currentValue = q4.d(t5, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(boolean z5) {
        this.isAnimationRunning.setValue(Boolean.valueOf(z5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(T t5) {
        this.currentValue.setValue(t5);
    }

    private final Object H(float f6, Continuation<? super Unit> continuation) {
        Object objA = v0.a(this.draggableState, null, new f(f6, this, null), continuation, 1, null);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float I(float f6, float f7) {
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object i(float f6, k<Float> kVar, Continuation<? super Unit> continuation) {
        Object objA = v0.a(this.draggableState, null, new b(this, f6, kVar, null), continuation, 1, null);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object k(h8 h8Var, Object obj, k kVar, Continuation continuation, int i6, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateTo");
        }
        if ((i6 & 2) != 0) {
            kVar = h8Var.animationSpec;
        }
        return h8Var.j(obj, kVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(h8 h8Var, float f6) {
        float fA = h8Var.absoluteOffset.a() + f6;
        float fCoerceIn = RangesKt.coerceIn(fA, h8Var.minBound, h8Var.maxBound);
        float f7 = fA - fCoerceIn;
        ResistanceConfig resistanceConfigT = h8Var.t();
        h8Var.offsetState.n(fCoerceIn + (resistanceConfigT != null ? resistanceConfigT.a(f7) : 0.0f));
        h8Var.overflowState.n(f7);
        h8Var.absoluteOffset.n(fA);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map y(h8 h8Var) {
        return h8Var.n();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0093, code lost:
    
        if (H(r10, r0) == r1) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01c0, code lost:
    
        if (r12 == r1) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01ff, code lost:
    
        if (H(r10, r0) == r1) goto L80;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v23, types: [float] */
    /* JADX WARN: Type inference failed for: r10v62 */
    /* JADX WARN: Type inference failed for: r10v65, types: [float] */
    /* JADX WARN: Type inference failed for: r10v69 */
    /* JADX WARN: Type inference failed for: r10v70 */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A(@NotNull Map<Float, ? extends T> map, @NotNull Map<Float, ? extends T> map2, @NotNull Continuation<? super Unit> continuation) {
        e eVar;
        float fFloatValue;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i6 = eVar.f9112s;
            if ((i6 & a.INVALID_ID) != 0) {
                eVar.f9112s = i6 - a.INVALID_ID;
            } else {
                eVar = new e(this, continuation);
            }
        } else {
            eVar = new e(this, continuation);
        }
        Object obj = eVar.f9110q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = eVar.f9112s;
        try {
            try {
                if (i7 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!map.isEmpty()) {
                        if (!Intrinsics.areEqual(map2, map)) {
                            this.minBound = Float.NEGATIVE_INFINITY;
                            this.maxBound = Float.POSITIVE_INFINITY;
                            Float value = this.animationTarget.getValue();
                            Object next = null;
                            if (value != null) {
                                Float fH = b8.h(map2, map.get(value));
                                if (fH != null) {
                                    fFloatValue = fH.floatValue();
                                } else {
                                    Iterator<T> it = map2.keySet().iterator();
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (it.hasNext()) {
                                            float fAbs = Math.abs(((Number) next).floatValue() - value.floatValue());
                                            do {
                                                Object next2 = it.next();
                                                float fAbs2 = Math.abs(((Number) next2).floatValue() - value.floatValue());
                                                if (Float.compare(fAbs, fAbs2) > 0) {
                                                    next = next2;
                                                    fAbs = fAbs2;
                                                }
                                            } while (it.hasNext());
                                        }
                                    }
                                    Intrinsics.checkNotNull(next);
                                    fFloatValue = ((Number) next).floatValue();
                                }
                            } else {
                                Object objQ = map.get(s().getValue());
                                if (Intrinsics.areEqual(objQ, q())) {
                                    objQ = q();
                                }
                                Float fH2 = b8.h(map2, objQ);
                                if (fH2 != null) {
                                    fFloatValue = fH2.floatValue();
                                } else {
                                    Iterator<T> it2 = map2.keySet().iterator();
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        if (it2.hasNext()) {
                                            float fAbs3 = Math.abs(((Number) next).floatValue() - s().getValue().floatValue());
                                            do {
                                                Object next3 = it2.next();
                                                float fAbs4 = Math.abs(((Number) next3).floatValue() - s().getValue().floatValue());
                                                if (Float.compare(fAbs3, fAbs4) > 0) {
                                                    next = next3;
                                                    fAbs3 = fAbs4;
                                                }
                                            } while (it2.hasNext());
                                        }
                                    }
                                    Intrinsics.checkNotNull(next);
                                    fFloatValue = ((Number) next).floatValue();
                                }
                            }
                            k<Float> kVar = this.animationSpec;
                            eVar.f9108o = map2;
                            eVar.f9109p = fFloatValue;
                            eVar.f9112s = 2;
                            Object objI = i(fFloatValue, kVar, eVar);
                            map = fFloatValue;
                        }
                        return Unit.INSTANCE;
                    }
                    Float fMinOrNull = CollectionsKt.minOrNull(map2.keySet());
                    Intrinsics.checkNotNull(fMinOrNull);
                    this.minBound = fMinOrNull.floatValue();
                    Float fMaxOrNull = CollectionsKt.maxOrNull(map2.keySet());
                    Intrinsics.checkNotNull(fMaxOrNull);
                    this.maxBound = fMaxOrNull.floatValue();
                    Float fH3 = b8.h(map2, q());
                    if (fH3 == null) {
                        throw new IllegalArgumentException("The initial value must have an associated anchor.");
                    }
                    float fFloatValue2 = fH3.floatValue();
                    eVar.f9112s = 1;
                    return coroutine_suspended;
                }
                if (i7 == 1) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i7 == 2) {
                    boolean z5 = (Map<Float, ? extends T>) eVar.f9109p;
                    map2 = (Map) eVar.f9108o;
                    ResultKt.throwOnFailure(obj);
                    map = z5;
                } else {
                    if (i7 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    map = (Map<Float, ? extends T>) eVar.f9109p;
                    map2 = (Map) eVar.f9108o;
                    ResultKt.throwOnFailure(obj);
                }
            } catch (CancellationException unused) {
                eVar.f9108o = map2;
                eVar.f9109p = map;
                eVar.f9112s = 3;
            }
            D(MapsKt.getValue(map2, Boxing.boxFloat(map)));
            Float fMinOrNull2 = CollectionsKt.minOrNull(map2.keySet());
            Intrinsics.checkNotNull(fMinOrNull2);
            this.minBound = fMinOrNull2.floatValue();
            Float fMaxOrNull2 = CollectionsKt.maxOrNull(map2.keySet());
            Intrinsics.checkNotNull(fMaxOrNull2);
            map = (Map<Float, ? extends T>) fMaxOrNull2.floatValue();
            this.maxBound = map;
            return Unit.INSTANCE;
        } catch (Throwable th) {
            D(MapsKt.getValue(map2, Boxing.boxFloat(map)));
            Float fMinOrNull3 = CollectionsKt.minOrNull(map2.keySet());
            Intrinsics.checkNotNull(fMinOrNull3);
            this.minBound = fMinOrNull3.floatValue();
            Float fMaxOrNull3 = CollectionsKt.maxOrNull(map2.keySet());
            Intrinsics.checkNotNull(fMaxOrNull3);
            this.maxBound = fMaxOrNull3.floatValue();
            throw th;
        }
    }

    public final void B(@NotNull Map<Float, ? extends T> map) {
        this.anchors.setValue(map);
    }

    public final void E(@Nullable ResistanceConfig resistanceConfig) {
        this.resistance.setValue(resistanceConfig);
    }

    public final void F(@NotNull Function2<? super Float, ? super Float, Float> function2) {
        this.thresholds.setValue(function2);
    }

    public final void G(float f6) {
        this.velocityThreshold.n(f6);
    }

    @Nullable
    public final Object j(T t5, @NotNull k<Float> kVar, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = this.latestNonEmptyAnchorsFlow.collect(new c(t5, this, kVar), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final void m(@NotNull Map<Float, ? extends T> newAnchors) {
        if (n().isEmpty()) {
            Float fH = b8.h(newAnchors, q());
            if (fH == null) {
                throw new IllegalArgumentException("The initial value must have an associated anchor.");
            }
            this.offsetState.n(fH.floatValue());
            this.absoluteOffset.n(fH.floatValue());
        }
    }

    @NotNull
    public final Map<Float, T> n() {
        return (Map) this.anchors.getValue();
    }

    @NotNull
    public final k<Float> o() {
        return this.animationSpec;
    }

    @NotNull
    public final Function1<T, Boolean> p() {
        return this.confirmStateChange;
    }

    public final T q() {
        return this.currentValue.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: r, reason: from getter */
    public final v0 getDraggableState() {
        return this.draggableState;
    }

    @NotNull
    public final v4<Float> s() {
        return this.offsetState;
    }

    @Nullable
    public final ResistanceConfig t() {
        return (ResistanceConfig) this.resistance.getValue();
    }

    public final T u() {
        float f6;
        Float value = this.animationTarget.getValue();
        if (value != null) {
            f6 = value.floatValue();
        } else {
            float fFloatValue = s().getValue().floatValue();
            Float fH = b8.h(n(), q());
            f6 = b8.f(fFloatValue, fH != null ? fH.floatValue() : s().getValue().floatValue(), n().keySet(), v(), 0.0f, Float.POSITIVE_INFINITY);
        }
        T t5 = n().get(Float.valueOf(f6));
        return t5 == null ? q() : t5;
    }

    @NotNull
    public final Function2<Float, Float, Float> v() {
        return (Function2) this.thresholds.getValue();
    }

    public final float w() {
        return this.velocityThreshold.a();
    }

    public final boolean x() {
        return ((Boolean) this.isAnimationRunning.getValue()).booleanValue();
    }

    @Nullable
    public final Object z(float f6, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = this.latestNonEmptyAnchorsFlow.collect(new d(this, f6), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
