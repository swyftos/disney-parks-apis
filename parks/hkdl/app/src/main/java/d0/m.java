package d0;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import p002c0.f2;
import p002c0.p1;
import z.AnimationState;
import z.a0;
import z.b2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\b\u0010\t\u001ag\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\u0016*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\r2!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u0010H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018\u001am\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\u0016*\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00032\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\u001a2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u0010H\u0082@¢\u0006\u0004\b\u001c\u0010\u001d\u001au\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\u0016*\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u0010H\u0082@¢\u0006\u0004\b \u0010!\u001a\u001b\u0010#\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\"\u001a\u00020\u0003H\u0002¢\u0006\u0004\b#\u0010$\u001a'\u0010)\u001a\u00020\u00032\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003H\u0000¢\u0006\u0004\b)\u0010*\"\u001a\u00100\u001a\u00020+8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Ld0/n;", "snapLayoutInfoProvider", "Lz/a0;", "", "decayAnimationSpec", "Lz/k;", "snapAnimationSpec", "Lc0/f2;", "p", "(Ld0/n;Lz/a0;Lz/k;)Lc0/f2;", "Lc0/p1;", "initialTargetOffset", "initialVelocity", "Ld0/b;", "Lz/o;", "animation", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "delta", "", "onAnimationStep", "Ld0/a;", "k", "(Lc0/p1;FFLd0/b;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetOffset", "Lz/m;", "animationState", "f", "(Lc0/p1;FLz/m;Lz/a0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelOffset", "animationSpec", "i", "(Lc0/p1;FFLz/m;Lz/k;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "target", "n", "(FF)F", "Ld0/d;", "snappingOffset", "lowerBound", "upperBound", "l", "(IFF)F", "Lu3/h;", "a", "F", "o", "()F", "MinFlingVelocityDp", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapFlingBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehaviorKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,476:1\n472#1,4:484\n472#1,4:488\n472#1,4:492\n75#2:477\n1282#3,6:478\n113#4:496\n*S KotlinDebug\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehaviorKt\n*L\n325#1:484,4\n370#1:488,4\n446#1:492,4\n232#1:477\n234#1:478,6\n432#1:496\n*E\n"})
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f11691a = u3.h.h(400);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", f = "SnapFlingBehavior.kt", i = {0, 0, 0}, l = {308}, m = "animateDecay", n = {"animationState", "previousValue", "targetOffset"}, s = {"L$0", "L$1", "F$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f11692j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f11693k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f11694l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f11695m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f11696n;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f11695m = obj;
            this.f11696n |= Integer.MIN_VALUE;
            return m.f(null, 0.0f, null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", f = "SnapFlingBehavior.kt", i = {0, 0, 0, 0}, l = {349}, m = "animateWithTarget", n = {"animationState", "consumedUpToNow", "targetOffset", "initialVelocity"}, s = {"L$0", "L$1", "F$0", "F$1"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f11697j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f11698k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f11699l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f11700m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f11701n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f11702o;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f11701n = obj;
            this.f11702o |= Integer.MIN_VALUE;
            return m.i(null, 0.0f, 0.0f, null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(final p1 p1Var, final float f6, AnimationState<Float, z.o> animationState, a0<Float> a0Var, final Function1<? super Float, Unit> function1, Continuation<? super d0.a<Float, z.o>> continuation) {
        a aVar;
        Ref.FloatRef floatRef;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f11696n;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aVar.f11696n = i6 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f11695m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f11696n;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            boolean z6 = animationState.t().floatValue() == 0.0f;
            Function1 function2 = new Function1() { // from class: d0.k
                public final Object invoke(Object obj2) {
                    return m.h(f6, floatRef2, p1Var, function1, (z.j) obj2);
                }
            };
            aVar.f11693k = animationState;
            aVar.f11694l = floatRef2;
            aVar.f11692j = f6;
            aVar.f11696n = 1;
            if (b2.u(animationState, a0Var, !z6, function2, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            floatRef = floatRef2;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f6 = aVar.f11692j;
            floatRef = (Ref.FloatRef) aVar.f11694l;
            animationState = (AnimationState) aVar.f11693k;
            ResultKt.throwOnFailure(obj);
        }
        return new d0.a(Boxing.boxFloat(f6 - floatRef.element), animationState);
    }

    private static final void g(z.j<Float, z.o> jVar, p1 p1Var, Function1<? super Float, Unit> function1, float f6) {
        float fE;
        try {
            fE = p1Var.e(f6);
        } catch (CancellationException unused) {
            jVar.a();
            fE = 0.0f;
        }
        function1.invoke(Float.valueOf(fE));
        if (Math.abs(f6 - fE) > 0.5f) {
            jVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(float f6, Ref.FloatRef floatRef, p1 p1Var, Function1 function1, z.j jVar) {
        if (Math.abs(((Number) jVar.e()).floatValue()) >= Math.abs(f6)) {
            float fN = n(((Number) jVar.e()).floatValue(), f6);
            g(jVar, p1Var, function1, fN - floatRef.element);
            jVar.a();
            floatRef.element = fN;
        } else {
            g(jVar, p1Var, function1, ((Number) jVar.e()).floatValue() - floatRef.element);
            floatRef.element = ((Number) jVar.e()).floatValue();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object i(final p1 p1Var, float f6, final float f7, AnimationState<Float, z.o> animationState, z.k<Float> kVar, final Function1<? super Float, Unit> function1, Continuation<? super d0.a<Float, z.o>> continuation) {
        b bVar;
        float f8;
        AnimationState<Float, z.o> animationState2;
        Ref.FloatRef floatRef;
        float f9;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f11702o;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                bVar.f11702o = i6 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        b bVar2 = bVar;
        Object obj = bVar2.f11701n;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar2.f11702o;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            float fFloatValue = animationState.t().floatValue();
            Float fBoxFloat = Boxing.boxFloat(f6);
            boolean z6 = animationState.t().floatValue() == 0.0f;
            Function1 function2 = new Function1() { // from class: d0.l
                public final Object invoke(Object obj2) {
                    return m.j(f7, floatRef2, p1Var, function1, (z.j) obj2);
                }
            };
            bVar2.f11699l = animationState;
            bVar2.f11700m = floatRef2;
            f8 = f6;
            bVar2.f11697j = f8;
            bVar2.f11698k = fFloatValue;
            bVar2.f11702o = 1;
            if (b2.x(animationState, fBoxFloat, kVar, !z6, function2, bVar2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            animationState2 = animationState;
            floatRef = floatRef2;
            f9 = fFloatValue;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f9 = bVar2.f11698k;
            float f10 = bVar2.f11697j;
            floatRef = (Ref.FloatRef) bVar2.f11700m;
            AnimationState<Float, z.o> animationState3 = (AnimationState) bVar2.f11699l;
            ResultKt.throwOnFailure(obj);
            f8 = f10;
            animationState2 = animationState3;
        }
        return new d0.a(Boxing.boxFloat(f8 - floatRef.element), z.n.g(animationState2, 0.0f, n(animationState2.t().floatValue(), f9), 0L, 0L, false, 29, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(float f6, Ref.FloatRef floatRef, p1 p1Var, Function1 function1, z.j jVar) {
        float fE;
        float fN = n(((Number) jVar.e()).floatValue(), f6);
        float f7 = fN - floatRef.element;
        try {
            fE = p1Var.e(f7);
        } catch (CancellationException unused) {
            jVar.a();
            fE = 0.0f;
        }
        function1.invoke(Float.valueOf(fE));
        if (Math.abs(f7 - fE) > 0.5f || fN != ((Number) jVar.e()).floatValue()) {
            jVar.a();
        }
        floatRef.element += fE;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object k(p1 p1Var, float f6, float f7, d0.b<Float, z.o> bVar, Function1<? super Float, Unit> function1, Continuation<? super d0.a<Float, z.o>> continuation) {
        return bVar.a(p1Var, Boxing.boxFloat(f6), Boxing.boxFloat(f7), function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    public static final float l(int i6, float f6, float f7) {
        d.Companion companion = d.INSTANCE;
        if (d.e(i6, companion.a())) {
            if (Math.abs(f7) <= Math.abs(f6)) {
                f6 = f7;
            }
        } else if (d.e(i6, companion.b())) {
            f6 = f7;
        } else if (!d.e(i6, companion.c())) {
            f6 = 0.0f;
        }
        if (m(f6)) {
            return f6;
        }
        return 0.0f;
    }

    private static final boolean m(float f6) {
        return (f6 == Float.POSITIVE_INFINITY || f6 == Float.NEGATIVE_INFINITY) ? false : true;
    }

    private static final float n(float f6, float f7) {
        if (f7 == 0.0f) {
            return 0.0f;
        }
        return f7 > 0.0f ? RangesKt.coerceAtMost(f6, f7) : RangesKt.coerceAtLeast(f6, f7);
    }

    public static final float o() {
        return f11691a;
    }

    public static final f2 p(n nVar, a0<Float> a0Var, z.k<Float> kVar) {
        return new h(nVar, a0Var, kVar);
    }
}
