package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.p;
import androidx.compose.ui.Modifier;
import com.baidu.location.LocationConst;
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
import p002c0.c2;
import p002c0.h1;
import p002c0.j1;
import p002c0.p1;
import p002c0.r1;
import p002c0.w0;
import p002c0.y1;
import q2.PointerInputChange;
import q2.o0;
import z.b2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001aO\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001ae\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001c\u0010\u0017\u001a\u00020\u0015*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018\"&\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\"\u001a\u0010)\u001a\u00020$8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u001a\u0010/\u001a\u00020*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0018\u00102\u001a\u00020\u0005*\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lc0/y1;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lc0/j1;", "orientation", "", "enabled", "reverseDirection", "Lc0/w0;", "flingBehavior", "Le0/m;", "interactionSource", "k", "(Landroidx/compose/ui/Modifier;Lc0/y1;Lc0/j1;ZZLc0/w0;Le0/m;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "Lc0/s;", "bringIntoViewSpec", "j", "(Landroidx/compose/ui/Modifier;Lc0/y1;Lc0/j1;Landroidx/compose/foundation/OverscrollEffect;ZZLc0/w0;Le0/m;Lc0/s;)Landroidx/compose/ui/Modifier;", "Lc0/c2;", "Le2/e;", "offset", "n", "(Lc0/c2;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lq2/a0;", "a", "Lkotlin/jvm/functions/Function1;", "f", "()Lkotlin/jvm/functions/Function1;", "CanDragCalculation", "Lc0/p1;", "b", "Lc0/p1;", "NoOpScrollScope", "Ly1/k;", "c", "Ly1/k;", "g", "()Ly1/k;", "DefaultScrollMotionDurationScale", "Lu3/d;", "d", "Lu3/d;", "i", "()Lu3/d;", "UnityDensity", "h", "(Lc0/w0;)Z", "shouldBeTriggeredByMouseWheel", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Function1<PointerInputChange, Boolean> f3140a = new Function1() { // from class: c0.t1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(p.b((PointerInputChange) obj));
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p1 f3141b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y1.k f3142c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final u3.d f3143d = new c();

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"androidx/compose/foundation/gestures/p$a", "Ly1/k;", "", "T", "()F", "scaleFactor", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements y1.k {
        a() {
        }

        @Override // y1.k
        public float T() {
            return 1.0f;
        }

        public <R> R fold(R r6, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) y1.k.a.a(this, r6, function2);
        }

        public <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
            return (E) y1.k.a.b(this, key);
        }

        public CoroutineContext minusKey(CoroutineContext.Key<?> key) {
            return y1.k.a.c(this, key);
        }

        public CoroutineContext plus(CoroutineContext coroutineContext) {
            return y1.k.a.d(this, coroutineContext);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"androidx/compose/foundation/gestures/p$b", "Lc0/p1;", "", "pixels", "e", "(F)F", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements p1 {
        b() {
        }

        @Override // p002c0.p1
        public float e(float pixels) {
            return pixels;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\b"}, d2 = {"androidx/compose/foundation/gestures/p$c", "Lu3/d;", "", "getDensity", "()F", "density", "R1", "fontScale", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements u3.d {
        c() {
        }

        @Override // u3.l
        /* JADX INFO: renamed from: R1 */
        public float getFontScale() {
            return 1.0f;
        }

        @Override // u3.d
        public float getDensity() {
            return 1.0f;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableKt", f = "Scrollable.kt", i = {0, 0}, l = {1051}, m = "semanticsScrollBy-d-4ec7I", n = {"$this$semanticsScrollBy_u2dd_u2d4ec7I", "previousValue"}, s = {"L$0", "L$1"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f3144j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f3145k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f3146l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f3147m;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f3146l = obj;
            this.f3147m |= Integer.MIN_VALUE;
            return p.n(null, 0L, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lc0/h1;", "", "<anonymous>", "(Lc0/h1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2", f = "Scrollable.kt", i = {}, l = {1052}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<h1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f3148j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f3149k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ c2 f3150l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ long f3151m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f3152n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(c2 c2Var, long j6, Ref.FloatRef floatRef, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f3150l = c2Var;
            this.f3151m = j6;
            this.f3152n = floatRef;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(Ref.FloatRef floatRef, c2 c2Var, h1 h1Var, float f6, float f7) {
            floatRef.element += c2Var.A(c2Var.I(h1Var.b(c2Var.J(c2Var.A(f6 - floatRef.element)), p2.e.INSTANCE.b())));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h1 h1Var, Continuation<? super Unit> continuation) {
            return create(h1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f3150l, this.f3151m, this.f3152n, continuation);
            eVar.f3149k = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3148j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final h1 h1Var = (h1) this.f3149k;
                float fI = this.f3150l.I(this.f3151m);
                final Ref.FloatRef floatRef = this.f3152n;
                final c2 c2Var = this.f3150l;
                Function2 function2 = new Function2() { // from class: androidx.compose.foundation.gestures.q
                    public final Object invoke(Object obj2, Object obj3) {
                        return p.e.d(floatRef, c2Var, h1Var, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                    }
                };
                this.f3148j = 1;
                if (b2.m(0.0f, fI, 0.0f, null, function2, this, 12, null) == coroutine_suspended) {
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

    public static final Function1<PointerInputChange, Boolean> f() {
        return f3140a;
    }

    public static final y1.k g() {
        return f3142c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(w0 w0Var) {
        return !(w0Var instanceof r1);
    }

    public static final u3.d i() {
        return f3143d;
    }

    public static final Modifier j(Modifier modifier, y1 y1Var, j1 j1Var, OverscrollEffect overscrollEffect, boolean z6, boolean z7, w0 w0Var, e0.m mVar, p002c0.s sVar) {
        return modifier.then(new ScrollableElement(y1Var, j1Var, overscrollEffect, z6, z7, w0Var, mVar, sVar));
    }

    public static final Modifier k(Modifier modifier, y1 y1Var, j1 j1Var, boolean z6, boolean z7, w0 w0Var, e0.m mVar) {
        return l(modifier, y1Var, j1Var, null, z6, z7, w0Var, mVar, null, 128, null);
    }

    public static /* synthetic */ Modifier l(Modifier modifier, y1 y1Var, j1 j1Var, OverscrollEffect overscrollEffect, boolean z6, boolean z7, w0 w0Var, e0.m mVar, p002c0.s sVar, int i6, Object obj) {
        if ((i6 & 8) != 0) {
            z6 = true;
        }
        return j(modifier, y1Var, j1Var, overscrollEffect, z6, (i6 & 16) != 0 ? false : z7, (i6 & 32) != 0 ? null : w0Var, (i6 & 64) != 0 ? null : mVar, (i6 & 128) != 0 ? null : sVar);
    }

    public static /* synthetic */ Modifier m(Modifier modifier, y1 y1Var, j1 j1Var, boolean z6, boolean z7, w0 w0Var, e0.m mVar, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z6 = true;
        }
        boolean z8 = z6;
        if ((i6 & 8) != 0) {
            z7 = false;
        }
        return k(modifier, y1Var, j1Var, z8, z7, (i6 & 16) != 0 ? null : w0Var, (i6 & 32) != 0 ? null : mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object n(c2 c2Var, long j6, Continuation<? super e2.e> continuation) {
        d dVar;
        Ref.FloatRef floatRef;
        c2 c2Var2;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i6 = dVar.f3147m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                dVar.f3147m = i6 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.f3146l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = dVar.f3147m;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            floatRef = new Ref.FloatRef();
            androidx.compose.foundation.r1 r1Var = androidx.compose.foundation.r1.Default;
            e eVar = new e(c2Var, j6, floatRef, null);
            dVar.f3144j = c2Var;
            dVar.f3145k = floatRef;
            dVar.f3147m = 1;
            if (c2Var.C(r1Var, eVar, dVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            c2Var2 = c2Var;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref.FloatRef floatRef2 = (Ref.FloatRef) dVar.f3145k;
            c2 c2Var3 = (c2) dVar.f3144j;
            ResultKt.throwOnFailure(obj);
            floatRef = floatRef2;
            c2Var2 = c2Var3;
        }
        return e2.e.d(c2Var2.J(floatRef.element));
    }
}
