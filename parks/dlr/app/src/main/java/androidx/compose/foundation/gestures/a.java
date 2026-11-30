package androidx.compose.foundation.gestures;

import a0.AnimationState;
import a0.a0;
import a0.c0;
import a0.c2;
import a0.j0;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.g2;
import p001d0.j1;
import p001d0.q0;
import p001d0.w0;
import p008n1.j4;
import t2.PointerInputChange;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001ac\u0010\u000f\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a[\u0010\u0011\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012\u001a<\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019\"\b\b\u0000\u0010\u0000*\u00020\u00132\u001d\u0010\u0018\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0002\b\u0017¢\u0006\u0004\b\u001a\u0010\u001b\u001aT\u0010$\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\u0006\u0010!\u001a\u00028\u00002\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\"H\u0082@¢\u0006\u0004\b$\u0010%\u001a8\u0010(\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010&\u001a\u00028\u00002\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001c0\"H\u0086@¢\u0006\u0004\b(\u0010)\u001aP\u0010,\u001a\u00020\u001c\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010&\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\"2\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001c0*H\u0086@¢\u0006\u0004\b,\u0010-\u001a`\u00105\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00192\u0006\u0010.\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2!\u00102\u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u001c0\u00142\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c03H\u0002¢\u0006\u0004\b5\u00106\u001a\u001b\u00108\u001a\u00020\u001c*\u00020\u001c2\u0006\u00107\u001a\u00020\u001cH\u0002¢\u0006\u0004\b8\u00109\u001aH\u0010?\u001a\u00020\u0016\"\u0004\b\u0000\u0010:2\f\u0010;\u001a\b\u0012\u0004\u0012\u00028\u0000032\"\u0010>\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160=\u0012\u0006\u0012\u0004\u0018\u00010\u00130<H\u0082@¢\u0006\u0004\b?\u0010@\u001a\u001b\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000A\"\u0004\b\u0000\u0010\u0000H\u0002¢\u0006\u0004\bB\u0010C\u001a\\\u0010G\u001a\u00020F\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010E\u001a\u00020D2!\u00102\u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u001c0\u00142\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\"H\u0000¢\u0006\u0004\bG\u0010H\u001aT\u0010J\u001a\u00020I\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022!\u00102\u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u001c0\u00142\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c03H\u0002¢\u0006\u0004\bJ\u0010K\" \u0010O\u001a\u000e\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020\u00040\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N\" \u0010R\u001a\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\u001c0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010N\"\u001a\u0010X\u001a\u00020S8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001c0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006\\"}, d2 = {"T", "Landroidx/compose/ui/e;", "Ld0/l;", "state", "", "reverseDirection", "Ld0/j1;", "orientation", "enabled", "Lf0/m;", "interactionSource", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "Ld0/w0;", "flingBehavior", "q", "(Landroidx/compose/ui/e;Ld0/l;ZLd0/j1;ZLf0/m;Landroidx/compose/foundation/OverscrollEffect;Ld0/w0;)Landroidx/compose/ui/e;", "p", "(Landroidx/compose/ui/e;Ld0/l;Ld0/j1;ZLf0/m;Landroidx/compose/foundation/OverscrollEffect;Ld0/w0;)Landroidx/compose/ui/e;", "", "Lkotlin/Function1;", "Ld0/r0;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Ld0/q0;", "g", "(Lkotlin/jvm/functions/Function1;)Ld0/q0;", "", "velocity", "Ld0/b;", "anchoredDragScope", "anchors", "latestTarget", "La0/k;", "snapAnimationSpec", "v", "(Ld0/l;FLd0/b;Ld0/q0;Ljava/lang/Object;La0/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetValue", "animationSpec", "w", "(Ld0/l;Ljava/lang/Object;La0/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "La0/a0;", "decayAnimationSpec", "y", "(Ld0/l;Ljava/lang/Object;FLa0/k;La0/a0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentOffset", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "Lkotlin/Function0;", "velocityThreshold", "B", "(Ld0/q0;FFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "target", "A", "(FF)F", "I", "inputs", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "D", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/f;", "C", "()Landroidx/compose/foundation/gestures/f;", "Lx3/d;", "density", "Ld0/g2;", "t", "(Ld0/l;Lx3/d;Lkotlin/jvm/functions/Function1;La0/k;)Ld0/g2;", "Le0/n;", "f", "(Ld0/l;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Le0/n;", "Lt2/a0;", "a", "Lkotlin/jvm/functions/Function1;", "AlwaysDrag", "", "b", "GetOrNan", "Lx3/h;", "c", "F", "getAnchoredDraggableMinFlingVelocity", "()F", "AnchoredDraggableMinFlingVelocity", "d", "La0/a0;", "NoOpDecayAnimationSpec", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1751:1\n1747#1,4:1753\n1#2:1752\n113#3:1757\n113#3:1758\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n*L\n1311#1:1753,4\n1695#1:1757\n1652#1:1758\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final Function1<PointerInputChange, Boolean> f3161a = new Function1() { // from class: d0.f
        public final Object invoke(Object obj) {
            return Boolean.valueOf(a.e((PointerInputChange) obj));
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final Function1<Integer, Float> f3162b = new Function1() { // from class: d0.g
        public final Object invoke(Object obj) {
            return Float.valueOf(a.h(((Integer) obj).intValue()));
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f3163c = x3.h.h(125);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final a0<Float> f3164d = c0.d(new b());

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/foundation/gestures/a$a", "Le0/n;", "", "velocity", "decayOffset", "b", "(FF)F", "a", "(F)F", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0030a implements e0.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p001d0.l<T> f3165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Float, Float> f3166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Float> f3167c;

        /* JADX WARN: Multi-variable type inference failed */
        C0030a(p001d0.l<T> lVar, Function1<? super Float, Float> function1, Function0<Float> function0) {
            this.f3165a = lVar;
            this.f3166b = function1;
            this.f3167c = function0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // e0.n
        public float a(float velocity) throws NoWhenBranchMatchedException {
            float fE = this.f3165a.E();
            return this.f3165a.o().c(a.B(this.f3165a.o(), fE, velocity, this.f3166b, this.f3167c)) - fE;
        }

        @Override // e0.n
        public float b(float velocity, float decayOffset) {
            return 0.0f;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"androidx/compose/foundation/gestures/a$b", "La0/j0;", "", "playTimeNanos", "", "initialValue", "initialVelocity", "e", "(JFF)F", "c", "(FF)J", "b", "d", "(FF)F", "a", "F", "()F", "absVelocityThreshold", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final float absVelocityThreshold;

        b() {
        }

        @Override // a0.j0
        /* JADX INFO: renamed from: a, reason: from getter */
        public float getAbsVelocityThreshold() {
            return this.absVelocityThreshold;
        }

        @Override // a0.j0
        public float b(long playTimeNanos, float initialValue, float initialVelocity) {
            return 0.0f;
        }

        @Override // a0.j0
        public long c(float initialValue, float initialVelocity) {
            return 0L;
        }

        @Override // a0.j0
        public float d(float initialValue, float initialVelocity) {
            return 0.0f;
        }

        @Override // a0.j0
        public float e(long playTimeNanos, float initialValue, float initialVelocity) {
            return 0.0f;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Ld0/b;", "Ld0/q0;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$4", f = "AnchoredDraggable.kt", i = {}, l = {1342}, m = "invokeSuspend", n = {}, s = {})
    static final class c<T> extends SuspendLambda implements Function4<p001d0.b, q0<T>, T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3169o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f3170p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f3171q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f3172r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ p001d0.l<T> f3173s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ a0.k<Float> f3174t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(p001d0.l<T> lVar, a0.k<Float> kVar, Continuation<? super c> continuation) {
            super(4, continuation);
            this.f3173s = lVar;
            this.f3174t = kVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p001d0.b bVar, q0<T> q0Var, T t5, Continuation<? super Unit> continuation) {
            c cVar = new c(this.f3173s, this.f3174t, continuation);
            cVar.f3170p = bVar;
            cVar.f3171q = q0Var;
            cVar.f3172r = t5;
            return cVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3169o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p001d0.b bVar = (p001d0.b) this.f3170p;
                q0 q0Var = (q0) this.f3171q;
                Object obj2 = this.f3172r;
                p001d0.l<T> lVar = this.f3173s;
                float fT = lVar.t();
                a0.k<Float> kVar = this.f3174t;
                this.f3170p = null;
                this.f3171q = null;
                this.f3169o = 1;
                if (a.v(lVar, fT, bVar, q0Var, obj2, kVar, this) == coroutine_suspended) {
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
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt", f = "AnchoredDraggable.kt", i = {0, 0}, l = {1378}, m = "animateToWithDecay", n = {"remainingVelocity", "velocity"}, s = {"L$0", "F$0"})
    static final class d<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float f3175o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f3176p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f3177q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f3178r;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f3177q = obj;
            this.f3178r |= androidx.customview.widget.a.INVALID_ID;
            return a.y(null, null, 0.0f, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Ld0/b;", "Ld0/q0;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2", f = "AnchoredDraggable.kt", i = {}, l = {1389, 1407, 1431}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt$animateToWithDecay$2\n+ 2 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n*L\n1#1,1751:1\n1747#2,4:1752\n1747#2,4:1756\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt$animateToWithDecay$2\n*L\n1394#1:1752,4\n1406#1:1756,4\n*E\n"})
    static final class e<T> extends SuspendLambda implements Function4<p001d0.b, q0<T>, T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3179o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f3180p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f3181q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f3182r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ p001d0.l<T> f3183s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ float f3184t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ a0.k<Float> f3185u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f3186v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ a0<Float> f3187w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(p001d0.l<T> lVar, float f6, a0.k<Float> kVar, Ref.FloatRef floatRef, a0<Float> a0Var, Continuation<? super e> continuation) {
            super(4, continuation);
            this.f3183s = lVar;
            this.f3184t = f6;
            this.f3185u = kVar;
            this.f3186v = floatRef;
            this.f3187w = a0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(float f6, Ref.FloatRef floatRef, p001d0.b bVar, Ref.FloatRef floatRef2, a0.j jVar) {
            if ((((Number) jVar.e()).floatValue() >= f6 || floatRef.element <= f6) && (((Number) jVar.e()).floatValue() <= f6 || floatRef.element >= f6)) {
                bVar.a(((Number) jVar.e()).floatValue(), ((Number) jVar.f()).floatValue());
                floatRef2.element = ((Number) jVar.f()).floatValue();
                floatRef.element = ((Number) jVar.e()).floatValue();
            } else {
                float fA = a.A(((Number) jVar.e()).floatValue(), f6);
                bVar.a(fA, ((Number) jVar.f()).floatValue());
                floatRef2.element = Float.isNaN(((Number) jVar.f()).floatValue()) ? 0.0f : ((Number) jVar.f()).floatValue();
                floatRef.element = fA;
                jVar.a();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p001d0.b bVar, q0<T> q0Var, T t5, Continuation<? super Unit> continuation) {
            e eVar = new e(this.f3183s, this.f3184t, this.f3185u, this.f3186v, this.f3187w, continuation);
            eVar.f3180p = bVar;
            eVar.f3181q = q0Var;
            eVar.f3182r = t5;
            return eVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x00bc, code lost:
        
            if (a0.c2.v(r1, r1, false, r3, r24, 2, null) == r7) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00d4, code lost:
        
            if (androidx.compose.foundation.gestures.a.v(r0, r11, r0, r4, r5, r5, r24) == r7) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00ec, code lost:
        
            if (androidx.compose.foundation.gestures.a.v(r0, r12, r0, r4, r5, r5, r24) == r7) goto L44;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3179o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final p001d0.b bVar = (p001d0.b) this.f3180p;
                q0 q0Var = (q0) this.f3181q;
                Object obj2 = this.f3182r;
                final float fC = q0Var.c(obj2);
                if (!Float.isNaN(fC)) {
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    float fU = Float.isNaN(this.f3183s.u()) ? 0.0f : this.f3183s.u();
                    floatRef.element = fU;
                    if (fU != fC) {
                        float f6 = this.f3184t;
                        if ((fC - fU) * f6 < 0.0f || f6 == 0.0f) {
                            p001d0.l<T> lVar = this.f3183s;
                            a0.k<Float> kVar = this.f3185u;
                            this.f3180p = null;
                            this.f3181q = null;
                            this.f3179o = 1;
                        } else {
                            float fA = c0.a(this.f3187w, fU, f6);
                            float f7 = this.f3184t;
                            if (f7 > 0.0f) {
                                if (fA < fC) {
                                    p001d0.l<T> lVar2 = this.f3183s;
                                    a0.k<Float> kVar2 = this.f3185u;
                                    this.f3180p = null;
                                    this.f3181q = null;
                                    this.f3179o = 3;
                                }
                                AnimationState animationStateC = a0.n.c(floatRef.element, f7, 0L, 0L, false, 28, null);
                                a0<Float> a0Var = this.f3187w;
                                final Ref.FloatRef floatRef2 = this.f3186v;
                                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.b
                                    public final Object invoke(Object obj3) {
                                        return a.e.d(fC, floatRef, bVar, floatRef2, (a0.j) obj3);
                                    }
                                };
                                this.f3180p = null;
                                this.f3181q = null;
                                this.f3179o = 2;
                            } else {
                                if (fA > fC) {
                                    p001d0.l<T> lVar3 = this.f3183s;
                                    a0.k<Float> kVar3 = this.f3185u;
                                    this.f3180p = null;
                                    this.f3181q = null;
                                    this.f3179o = 3;
                                }
                                AnimationState animationStateC2 = a0.n.c(floatRef.element, f7, 0L, 0L, false, 28, null);
                                a0<Float> a0Var2 = this.f3187w;
                                final Ref.FloatRef floatRef3 = this.f3186v;
                                Function1 function2 = new Function1() { // from class: androidx.compose.foundation.gestures.b
                                    public final Object invoke(Object obj3) {
                                        return a.e.d(fC, floatRef, bVar, floatRef3, (a0.j) obj3);
                                    }
                                };
                                this.f3180p = null;
                                this.f3181q = null;
                                this.f3179o = 2;
                            }
                        }
                        return coroutine_suspended;
                    }
                }
            } else if (i6 == 1) {
                ResultKt.throwOnFailure(obj);
                this.f3186v.element = 0.0f;
            } else if (i6 == 2) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i6 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.f3186v.element = 0.0f;
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt", f = "AnchoredDraggable.kt", i = {}, l = {1542}, m = "restartable", n = {}, s = {})
    static final class f<I> extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f3188o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f3189p;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f3188o = obj;
            this.f3189p |= androidx.customview.widget.a.INVALID_ID;
            return a.D(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", i = {}, l = {1544}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3190o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f3191p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function0<I> f3192q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f3193r;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a$g$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0031a<T> implements zm0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<f2> f3194a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p0 f3195b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f3196c;

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a$g$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", i = {}, l = {1551}, m = "invokeSuspend", n = {}, s = {})
            static final class C0032a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f3197o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f3198p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ I f3199q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ p0 f3200r;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0032a(Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, I i6, p0 p0Var, Continuation<? super C0032a> continuation) {
                    super(2, continuation);
                    this.f3198p = function2;
                    this.f3199q = i6;
                    this.f3200r = p0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0032a(this.f3198p, this.f3199q, this.f3200r, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f3197o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function2<I, Continuation<? super Unit>, Object> function2 = this.f3198p;
                        I i7 = this.f3199q;
                        this.f3197o = 1;
                        if (function2.invoke(i7, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    kotlinx.coroutines.q0.d(this.f3200r, new p001d0.a());
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.a$g$a$b */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", i = {0}, l = {1547}, m = "emit", n = {"latestInputs"}, s = {"L$0"})
            static final class b extends ContinuationImpl {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                Object f3201o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                Object f3202p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                /* synthetic */ Object f3203q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ C0031a<T> f3204r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                int f3205s;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(C0031a<? super T> c0031a, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f3204r = c0031a;
                }

                public final Object invokeSuspend(Object obj) {
                    this.f3203q = obj;
                    this.f3205s |= androidx.customview.widget.a.INVALID_ID;
                    return this.f3204r.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            C0031a(Ref.ObjectRef<f2> objectRef, p0 p0Var, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2) {
                this.f3194a = objectRef;
                this.f3195b = p0Var;
                this.f3196c = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(I i6, Continuation<? super Unit> continuation) {
                b bVar;
                Object obj;
                if (continuation instanceof b) {
                    bVar = (b) continuation;
                    int i7 = bVar.f3205s;
                    if ((i7 & androidx.customview.widget.a.INVALID_ID) != 0) {
                        bVar.f3205s = i7 - androidx.customview.widget.a.INVALID_ID;
                    } else {
                        bVar = new b(this, continuation);
                    }
                } else {
                    bVar = new b(this, continuation);
                }
                Object obj2 = bVar.f3203q;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i8 = bVar.f3205s;
                if (i8 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    f2 f2Var = (f2) this.f3194a.element;
                    if (f2Var != null) {
                        f2Var.cancel(new p001d0.a());
                        bVar.f3201o = i6;
                        bVar.f3202p = f2Var;
                        bVar.f3205s = 1;
                        if (f2Var.join(bVar) == coroutine_suspended) {
                            obj = i6;
                            obj = i6;
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj3 = bVar.f3201o;
                    ResultKt.throwOnFailure(obj2);
                    obj = obj3;
                }
                obj = i6;
                obj = i6;
                obj = i6;
                Ref.ObjectRef<f2> objectRef = this.f3194a;
                p0 p0Var = this.f3195b;
                objectRef.element = kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, r0.UNDISPATCHED, new C0032a(this.f3196c, obj, p0Var, null), 1, (Object) null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f3192q = function0;
            this.f3193r = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f3192q, this.f3193r, continuation);
            gVar.f3191p = obj;
            return gVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3190o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f3191p;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                zm0.i iVarP = j4.p(this.f3192q);
                C0031a c0031a = new C0031a(objectRef, p0Var, this.f3193r);
                this.f3190o = 1;
                if (iVarP.collect(c0031a, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final float A(float f6, float f7) {
        if (f7 == 0.0f) {
            return 0.0f;
        }
        return f7 > 0.0f ? RangesKt.coerceAtMost(f6, f7) : RangesKt.coerceAtLeast(f6, f7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:32:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[RETURN] */
    public static final <T> T B(q0<T> q0Var, float f6, float f7, Function1<? super Float, Float> function1, Function0<Float> function0) throws NoWhenBranchMatchedException {
        if (Float.isNaN(f6)) {
            throw new IllegalArgumentException("The offset provided to computeTarget must not be NaN.");
        }
        boolean z5 = Math.abs(f7) > 0.0f;
        boolean z6 = z5 && f7 > 0.0f;
        if (!z5) {
            T tB = q0Var.b(f6);
            Intrinsics.checkNotNull(tB);
            return tB;
        }
        if (Math.abs(f7) >= Math.abs(((Number) function0.invoke()).floatValue())) {
            T tA = q0Var.a(f6, z6);
            Intrinsics.checkNotNull(tA);
            return tA;
        }
        T tA2 = q0Var.a(f6, false);
        Intrinsics.checkNotNull(tA2);
        float fC = q0Var.c(tA2);
        T tA3 = q0Var.a(f6, true);
        Intrinsics.checkNotNull(tA3);
        float fC2 = q0Var.c(tA3);
        float fAbs = Math.abs(((Number) function1.invoke(Float.valueOf(Math.abs(fC - fC2)))).floatValue());
        if (!z6) {
            fC = fC2;
        }
        boolean z7 = Math.abs(fC - f6) >= fAbs;
        if (z7) {
            if (z6) {
                return tA3;
            }
            return tA2;
        }
        if (z7) {
            throw new NoWhenBranchMatchedException();
        }
        if (z6) {
            return tA2;
        }
        return tA3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> androidx.compose.foundation.gestures.f<T> C() {
        return new androidx.compose.foundation.gestures.f<>(CollectionsKt.emptyList(), new float[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <I> Object D(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i6 = fVar.f3189p;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                fVar.f3189p = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object obj = fVar.f3188o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = fVar.f3189p;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                g gVar = new g(function0, function2, null);
                fVar.f3189p = 1;
                if (kotlinx.coroutines.q0.g(gVar, fVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (p001d0.a unused) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(PointerInputChange pointerInputChange) {
        return true;
    }

    private static final <T> e0.n f(p001d0.l<T> lVar, Function1<? super Float, Float> function1, Function0<Float> function0) {
        return new C0030a(lVar, function1, function0);
    }

    @NotNull
    public static final <T> q0<T> g(@NotNull Function1<? super p001d0.r0<T>, Unit> function1) {
        p001d0.r0 r0Var = new p001d0.r0();
        function1.invoke(r0Var);
        return new androidx.compose.foundation.gestures.f(r0Var.b(), r0Var.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float h(int i6) {
        return Float.NaN;
    }

    @NotNull
    public static final <T> androidx.compose.ui.e p(@NotNull androidx.compose.ui.e eVar, @NotNull p001d0.l<T> lVar, @NotNull j1 j1Var, boolean z5, @Nullable f0.m mVar, @Nullable OverscrollEffect overscrollEffect, @Nullable w0 w0Var) {
        return eVar.then(new AnchoredDraggableElement(lVar, j1Var, z5, null, mVar, null, overscrollEffect, w0Var, 32, null));
    }

    @NotNull
    public static final <T> androidx.compose.ui.e q(@NotNull androidx.compose.ui.e eVar, @NotNull p001d0.l<T> lVar, boolean z5, @NotNull j1 j1Var, boolean z6, @Nullable f0.m mVar, @Nullable OverscrollEffect overscrollEffect, @Nullable w0 w0Var) {
        return eVar.then(new AnchoredDraggableElement(lVar, j1Var, z6, Boolean.valueOf(z5), mVar, null, overscrollEffect, w0Var, 32, null));
    }

    public static /* synthetic */ androidx.compose.ui.e r(androidx.compose.ui.e eVar, p001d0.l lVar, j1 j1Var, boolean z5, f0.m mVar, OverscrollEffect overscrollEffect, w0 w0Var, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z5 = true;
        }
        return p(eVar, lVar, j1Var, z5, (i6 & 8) != 0 ? null : mVar, (i6 & 16) != 0 ? null : overscrollEffect, (i6 & 32) != 0 ? null : w0Var);
    }

    public static /* synthetic */ androidx.compose.ui.e s(androidx.compose.ui.e eVar, p001d0.l lVar, boolean z5, j1 j1Var, boolean z6, f0.m mVar, OverscrollEffect overscrollEffect, w0 w0Var, int i6, Object obj) {
        if ((i6 & 8) != 0) {
            z6 = true;
        }
        return q(eVar, lVar, z5, j1Var, z6, (i6 & 16) != 0 ? null : mVar, (i6 & 32) != 0 ? null : overscrollEffect, (i6 & 64) != 0 ? null : w0Var);
    }

    @NotNull
    public static final <T> g2 t(@NotNull p001d0.l<T> lVar, @NotNull final x3.d dVar, @NotNull Function1<? super Float, Float> function1, @NotNull a0.k<Float> kVar) {
        return e0.m.p(f(lVar, function1, new Function0() { // from class: d0.h
            public final Object invoke() {
                return Float.valueOf(a.u(dVar));
            }
        }), f3164d, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float u(x3.d dVar) {
        return dVar.T1(x3.h.h(125));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Object v(p001d0.l<T> lVar, float f6, final p001d0.b bVar, q0<T> q0Var, T t5, a0.k<Float> kVar, Continuation<? super Unit> continuation) {
        Object objJ;
        float fC = q0Var.c(t5);
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = Float.isNaN(lVar.u()) ? 0.0f : lVar.u();
        if (!Float.isNaN(fC)) {
            float f7 = floatRef.element;
            if (f7 != fC && (objJ = c2.j(f7, fC, f6, kVar, new Function2() { // from class: d0.e
                public final Object invoke(Object obj, Object obj2) {
                    return a.x(bVar, floatRef, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                }
            }, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objJ;
            }
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public static final <T> Object w(@NotNull p001d0.l<T> lVar, T t5, @NotNull a0.k<Float> kVar, @NotNull Continuation<? super Unit> continuation) {
        Object objM = p001d0.l.m(lVar, t5, null, new c(lVar, kVar, null), continuation, 2, null);
        return objM == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(p001d0.b bVar, Ref.FloatRef floatRef, float f6, float f7) {
        bVar.a(f6, f7);
        floatRef.element = f6;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public static final <T> Object y(@NotNull p001d0.l<T> lVar, T t5, float f6, @NotNull a0.k<Float> kVar, @NotNull a0<Float> a0Var, @NotNull Continuation<? super Float> continuation) {
        d dVar;
        float f7;
        Ref.FloatRef floatRef;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i6 = dVar.f3178r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar.f3178r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        d dVar2 = dVar;
        Object obj = dVar2.f3177q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = dVar2.f3178r;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            floatRef2.element = f6;
            e eVar = new e(lVar, f6, kVar, floatRef2, a0Var, null);
            dVar2.f3176p = floatRef2;
            dVar2.f3175o = f6;
            dVar2.f3178r = 1;
            if (p001d0.l.m(lVar, t5, null, eVar, dVar2, 2, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            f7 = f6;
            floatRef = floatRef2;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f7 = dVar2.f3175o;
            floatRef = (Ref.FloatRef) dVar2.f3176p;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxFloat(f7 - floatRef.element);
    }

    public static /* synthetic */ Object z(p001d0.l lVar, Object obj, float f6, a0.k kVar, a0 a0Var, Continuation continuation, int i6, Object obj2) {
        if ((i6 & 4) != 0) {
            kVar = lVar.z() ? lVar.x() : p001d0.d.f10561a.f();
        }
        a0.k kVar2 = kVar;
        if ((i6 & 8) != 0) {
            a0Var = lVar.z() ? lVar.r() : p001d0.d.f10561a.d();
        }
        return y(lVar, obj, f6, kVar2, a0Var, continuation);
    }
}
