package kotlin;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import u1.c0;
import u1.d0;
import u1.z;
import u3.d;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001\u0013B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\u001cR\u0011\u0010 \u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010#\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lb1/u1;", "", "Lb1/v1;", "initialValue", "Lkotlin/Function1;", "", "confirmStateChange", "<init>", "(Lb1/v1;Lkotlin/jvm/functions/Function1;)V", "Lu3/d;", "i", "()Lu3/d;", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "j", "()F", "Lb1/q;", "a", "Lb1/q;", "f", "()Lb1/q;", "anchoredDraggableState", "b", "Lu3/d;", "getDensity$material", "k", "(Lu3/d;)V", "density", "h", "()Z", "isOpen", "g", "()Lb1/v1;", "currentValue", "c", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,838:1\n1#2:839\n*E\n"})
public final class u1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final q<v1> anchoredDraggableState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private d density;

    /* JADX INFO: renamed from: b1.u1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lb1/u1$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Lb1/v1;", "", "confirmStateChange", "Lu1/z;", "Lb1/u1;", "c", "(Lkotlin/jvm/functions/Function1;)Lu1/z;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final v1 d(d0 d0Var, u1 u1Var) {
            return u1Var.g();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u1 e(Function1 function1, v1 v1Var) {
            return new u1(v1Var, function1);
        }

        public final z<u1, v1> c(final Function1<? super v1, Boolean> confirmStateChange) {
            return c0.e(new Function2() { // from class: b1.s1
                public final Object invoke(Object obj, Object obj2) {
                    return u1.Companion.d((d0) obj, (u1) obj2);
                }
            }, new Function1() { // from class: b1.t1
                public final Object invoke(Object obj) {
                    return u1.Companion.e(confirmStateChange, (v1) obj);
                }
            });
        }

        private Companion() {
        }
    }

    public u1(v1 v1Var, Function1<? super v1, Boolean> function1) {
        this.anchoredDraggableState = new q<>(v1Var, new Function1() { // from class: b1.q1
            public final Object invoke(Object obj) {
                return Float.valueOf(u1.c(this.f9614a, ((Float) obj).floatValue()));
            }
        }, new Function0() { // from class: b1.r1
            public final Object invoke() {
                return Float.valueOf(u1.d(this.f9632a));
            }
        }, o1.f9471d, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float c(u1 u1Var, float f6) {
        return u1Var.i().V1(o1.f9469b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(u1 u1Var) {
        return u1Var.i().V1(o1.f9470c);
    }

    private final d i() {
        d dVar = this.density;
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException(("The density on DrawerState (" + this + ") was not set. Did you use DrawerState with the Drawer composable?").toString());
    }

    public final Object e(Continuation<? super Unit> continuation) {
        Object objG = k.g(this.anchoredDraggableState, v1.Closed, 0.0f, continuation, 2, null);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    public final q<v1> f() {
        return this.anchoredDraggableState;
    }

    public final v1 g() {
        return this.anchoredDraggableState.s();
    }

    public final boolean h() {
        return g() == v1.Open;
    }

    public final float j() {
        return this.anchoredDraggableState.B();
    }

    public final void k(d dVar) {
        this.density = dVar;
    }
}
