package yj;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayViewModel$captureSnapshot$1", f = "OverlayViewModel.kt", i = {0}, l = {93}, m = "invokeSuspend", n = {"config"}, s = {"L$0"})
public final class zc extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public l6 j;
    public int k;
    public final /* synthetic */ xd l;
    public final /* synthetic */ p9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(xd xdVar, p9 p9Var, Continuation continuation) {
        super(2, continuation);
        this.l = xdVar;
        this.m = p9Var;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new zc(this.l, this.m, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new zc(this.l, this.m, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b9  */
    public final Object invokeSuspend(Object obj) {
        l6 bVar;
        l6 l6Var;
        androidx.lifecycle.e0 e0VarA;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.k;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            i8 i8Var = this.l.j;
            i8Var.getClass();
            try {
                rn0.a.a.c(i8Var.a, (Object) null, 1, (Object) null);
            } catch (IllegalStateException unused) {
            }
            xd xdVar = this.l;
            ViewGroup viewGroup = ((rm) xdVar.f).h.get();
            if (viewGroup != null) {
                z6 z6Var = xdVar.g;
                z6Var.getClass();
                Intrinsics.checkNotNullParameter(viewGroup, "rootView");
                List listMutableListOf = CollectionsKt.mutableListOf(new View[]{viewGroup});
                while (true) {
                    View view = (View) listMutableListOf.remove(0);
                    if (Intrinsics.areEqual(z6Var.d.invoke(view), "com.facebook.react.ReactRootView")) {
                        z6Var.e.f("Snapshot config: React Native Screen found, returning RegularSnapshot");
                        bVar = l6.a.a;
                        break;
                    }
                    if (view instanceof ViewGroup) {
                        CollectionsKt.addAll(listMutableListOf, androidx.core.view.w0.a((ViewGroup) view));
                    }
                    if (listMutableListOf.isEmpty()) {
                        l6 l6VarA = z6Var.a(viewGroup, true);
                        if (!(l6VarA instanceof l6.a) && !(l6VarA instanceof l6.b)) {
                            z6Var.e.f("Snapshot config: preferVerticalScroll == true, returning " + l6VarA);
                            bVar = l6VarA;
                            break;
                        }
                        l6 l6VarA2 = z6Var.a(viewGroup, false);
                        z6Var.e.f("Snapshot config: preferVerticalScroll == false, returning " + l6VarA2);
                        bVar = l6VarA2;
                        break;
                    }
                }
                if (bVar == null) {
                    bVar = new l6.b();
                }
            } else {
                bVar = new l6.b();
            }
            p9 p9Var = this.m;
            this.j = bVar;
            this.k = 1;
            Object objInvoke = p9Var.invoke(bVar, this);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            l6Var = bVar;
            obj = objInvoke;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l6Var = this.j;
            ResultKt.throwOnFailure(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            return Unit.INSTANCE;
        }
        xd xdVar2 = this.l;
        ViewGroup viewGroup2 = ((rm) xdVar2.f).h.get();
        androidx.lifecycle.u lifecycle = (viewGroup2 == null || (e0VarA = androidx.lifecycle.y1.a(viewGroup2)) == null) ? null : e0VarA.getLifecycle();
        if (lifecycle != null) {
            lifecycle.a(xdVar2.n);
        }
        xd xdVar3 = this.l;
        if (xdVar3.m < 26) {
            xdVar3.l.h("Minimum API level for snapshot is not met: " + this.l.m);
            xd xdVar4 = this.l;
            ln0.d0<t1> d0Var = xdVar4.i;
            t1.b.C0323b c0323b = t1.b.C0323b.a;
            String str = ((rm) xdVar4.f).e;
            d0Var.h(new t1.a(c0323b, str != null ? str : ""));
            return Unit.INSTANCE;
        }
        if (l6Var instanceof l6.a) {
            kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(xdVar3.k), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new vb(xdVar3, null), 3, (Object) null);
        } else if (l6Var instanceof zd.b) {
            zd.b bVar2 = (zd.b) l6Var;
            if (bVar2.a instanceof RecyclerView) {
                kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(xdVar3.k), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new kb(xdVar3, bVar2, null), 3, (Object) null);
            } else {
                kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(xdVar3.k), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new jc(xdVar3, bVar2, null), 3, (Object) null);
            }
        } else if (l6Var instanceof l6.b) {
            xdVar3.l.h("Unknown snapshot configuration: " + ((l6.b) l6Var).a);
            xd xdVar5 = this.l;
            ln0.d0<t1> d0Var2 = xdVar5.i;
            t1.b.e eVar = t1.b.e.a;
            String str2 = ((rm) xdVar5.f).e;
            d0Var2.h(new t1.a(eVar, str2 != null ? str2 : ""));
        } else if (l6Var instanceof g0.a) {
            si.d dVar = ((g0.a) l6Var).a;
            if (dVar instanceof si.b) {
                kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(xdVar3.k), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new la(xdVar3, (si.b) dVar, null), 3, (Object) null);
            } else if (dVar instanceof si.c) {
                kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(xdVar3.k), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new xa(xdVar3, (si.c) dVar, null), 3, (Object) null);
            }
        } else {
            kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(xdVar3.k), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new vb(xdVar3, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }
}
