package androidx.compose.foundation.gestures;

import a0.c2;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.p;
import androidx.compose.foundation.r1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.d2;
import p001d0.h1;
import p001d0.j1;
import p001d0.q1;
import p001d0.s1;
import p001d0.w0;
import p001d0.z1;
import t2.PointerInputChange;
import t2.o0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001aO\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001ae\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001c\u0010\u0017\u001a\u00020\u0015*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018\"&\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\"\u001a\u0010)\u001a\u00020$8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u001a\u0010/\u001a\u00020*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0018\u00102\u001a\u00020\u0005*\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Landroidx/compose/ui/e;", "Ld0/z1;", "state", "Ld0/j1;", "orientation", "", "enabled", "reverseDirection", "Ld0/w0;", "flingBehavior", "Lf0/m;", "interactionSource", "k", "(Landroidx/compose/ui/e;Ld0/z1;Ld0/j1;ZZLd0/w0;Lf0/m;)Landroidx/compose/ui/e;", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "Ld0/s;", "bringIntoViewSpec", "j", "(Landroidx/compose/ui/e;Ld0/z1;Ld0/j1;Landroidx/compose/foundation/OverscrollEffect;ZZLd0/w0;Lf0/m;Ld0/s;)Landroidx/compose/ui/e;", "Ld0/d2;", "Lh2/e;", "offset", "n", "(Ld0/d2;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lt2/a0;", "a", "Lkotlin/jvm/functions/Function1;", "f", "()Lkotlin/jvm/functions/Function1;", "CanDragCalculation", "Ld0/q1;", "b", "Ld0/q1;", "NoOpScrollScope", "Lb2/k;", "c", "Lb2/k;", "g", "()Lb2/k;", "DefaultScrollMotionDurationScale", "Lx3/d;", "d", "Lx3/d;", "i", "()Lx3/d;", "UnityDensity", "h", "(Ld0/w0;)Z", "shouldBeTriggeredByMouseWheel", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final Function1<PointerInputChange, Boolean> f3322a = new Function1() { // from class: d0.u1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(p.b((PointerInputChange) obj));
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final q1 f3323b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final b2.k f3324c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final x3.d f3325d = new c();

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"androidx/compose/foundation/gestures/p$a", "Lb2/k;", "", "O", "()F", "scaleFactor", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements b2.k {
        a() {
        }

        @Override // b2.k
        public float O() {
            return 1.0f;
        }

        public <R> R fold(R r6, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) b2.k.a.a(this, r6, function2);
        }

        public <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
            return (E) b2.k.a.b(this, key);
        }

        public CoroutineContext minusKey(CoroutineContext.Key<?> key) {
            return b2.k.a.c(this, key);
        }

        public CoroutineContext plus(CoroutineContext coroutineContext) {
            return b2.k.a.d(this, coroutineContext);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"androidx/compose/foundation/gestures/p$b", "Ld0/q1;", "", "pixels", "e", "(F)F", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements q1 {
        b() {
        }

        @Override // p001d0.q1
        public float e(float pixels) {
            return pixels;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\b"}, d2 = {"androidx/compose/foundation/gestures/p$c", "Lx3/d;", "", "getDensity", "()F", "density", "Q1", "fontScale", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements x3.d {
        c() {
        }

        @Override // x3.l
        /* JADX INFO: renamed from: Q1 */
        public float getFontScale() {
            return 1.0f;
        }

        @Override // x3.d
        public float getDensity() {
            return 1.0f;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableKt", f = "Scrollable.kt", i = {0, 0}, l = {1051}, m = "semanticsScrollBy-d-4ec7I", n = {"$this$semanticsScrollBy_u2dd_u2d4ec7I", "previousValue"}, s = {"L$0", "L$1"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f3326o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f3327p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f3328q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f3329r;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f3328q = obj;
            this.f3329r |= androidx.customview.widget.a.INVALID_ID;
            return p.n(null, 0L, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld0/h1;", "", "<anonymous>", "(Ld0/h1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2", f = "Scrollable.kt", i = {}, l = {1052}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<h1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3330o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f3331p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ d2 f3332q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ long f3333r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f3334s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(d2 d2Var, long j6, Ref.FloatRef floatRef, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f3332q = d2Var;
            this.f3333r = j6;
            this.f3334s = floatRef;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(Ref.FloatRef floatRef, d2 d2Var, h1 h1Var, float f6, float f7) {
            floatRef.element += d2Var.A(d2Var.I(h1Var.b(d2Var.J(d2Var.A(f6 - floatRef.element)), s2.e.INSTANCE.c())));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h1 h1Var, Continuation<? super Unit> continuation) {
            return create(h1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f3332q, this.f3333r, this.f3334s, continuation);
            eVar.f3331p = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3330o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final h1 h1Var = (h1) this.f3331p;
                float fI = this.f3332q.I(this.f3333r);
                final Ref.FloatRef floatRef = this.f3334s;
                final d2 d2Var = this.f3332q;
                Function2 function2 = new Function2() { // from class: androidx.compose.foundation.gestures.q
                    public final Object invoke(Object obj2, Object obj3) {
                        return p.e.d(floatRef, d2Var, h1Var, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                    }
                };
                this.f3330o = 1;
                if (c2.m(0.0f, fI, 0.0f, null, function2, this, 12, null) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(PointerInputChange pointerInputChange) {
        return !o0.g(pointerInputChange.getType(), o0.INSTANCE.b());
    }

    @NotNull
    public static final Function1<PointerInputChange, Boolean> f() {
        return f3322a;
    }

    @NotNull
    public static final b2.k g() {
        return f3324c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(w0 w0Var) {
        return !(w0Var instanceof s1);
    }

    @NotNull
    public static final x3.d i() {
        return f3325d;
    }

    @NotNull
    public static final androidx.compose.ui.e j(@NotNull androidx.compose.ui.e eVar, @NotNull z1 z1Var, @NotNull j1 j1Var, @Nullable OverscrollEffect overscrollEffect, boolean z5, boolean z6, @Nullable w0 w0Var, @Nullable f0.m mVar, @Nullable p001d0.s sVar) {
        return eVar.then(new ScrollableElement(z1Var, j1Var, overscrollEffect, z5, z6, w0Var, mVar, sVar));
    }

    @NotNull
    public static final androidx.compose.ui.e k(@NotNull androidx.compose.ui.e eVar, @NotNull z1 z1Var, @NotNull j1 j1Var, boolean z5, boolean z6, @Nullable w0 w0Var, @Nullable f0.m mVar) {
        return l(eVar, z1Var, j1Var, null, z5, z6, w0Var, mVar, null, 128, null);
    }

    public static /* synthetic */ androidx.compose.ui.e l(androidx.compose.ui.e eVar, z1 z1Var, j1 j1Var, OverscrollEffect overscrollEffect, boolean z5, boolean z6, w0 w0Var, f0.m mVar, p001d0.s sVar, int i6, Object obj) {
        if ((i6 & 8) != 0) {
            z5 = true;
        }
        return j(eVar, z1Var, j1Var, overscrollEffect, z5, (i6 & 16) != 0 ? false : z6, (i6 & 32) != 0 ? null : w0Var, (i6 & 64) != 0 ? null : mVar, (i6 & 128) != 0 ? null : sVar);
    }

    public static /* synthetic */ androidx.compose.ui.e m(androidx.compose.ui.e eVar, z1 z1Var, j1 j1Var, boolean z5, boolean z6, w0 w0Var, f0.m mVar, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z5 = true;
        }
        boolean z7 = z5;
        if ((i6 & 8) != 0) {
            z6 = false;
        }
        return k(eVar, z1Var, j1Var, z7, z6, (i6 & 16) != 0 ? null : w0Var, (i6 & 32) != 0 ? null : mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object n(d2 d2Var, long j6, Continuation<? super h2.e> continuation) {
        d dVar;
        Ref.FloatRef floatRef;
        d2 d2Var2;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i6 = dVar.f3329r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar.f3329r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.f3328q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = dVar.f3329r;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            floatRef = new Ref.FloatRef();
            r1 r1Var = r1.Default;
            e eVar = new e(d2Var, j6, floatRef, null);
            dVar.f3326o = d2Var;
            dVar.f3327p = floatRef;
            dVar.f3329r = 1;
            if (d2Var.C(r1Var, eVar, dVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            d2Var2 = d2Var;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref.FloatRef floatRef2 = (Ref.FloatRef) dVar.f3327p;
            d2 d2Var3 = (d2) dVar.f3326o;
            ResultKt.throwOnFailure(obj);
            floatRef = floatRef2;
            d2Var2 = d2Var3;
        }
        return h2.e.d(d2Var2.J(floatRef.element));
    }
}
