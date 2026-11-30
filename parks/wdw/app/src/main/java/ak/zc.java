package ak;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayViewModel$captureSnapshot$1", f = "OverlayViewModel.kt", i = {0}, l = {93}, m = "invokeSuspend", n = {"config"}, s = {"L$0"})
public final class zc extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public l6 o;
    public int p;
    public final /* synthetic */ xd q;
    public final /* synthetic */ p9 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(xd xdVar, p9 p9Var, Continuation continuation) {
        super(2, continuation);
        this.q = xdVar;
        this.r = p9Var;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new zc(this.q, this.r, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new zc(this.q, this.r, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ba  */
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        l6 bVar;
        l6 l6Var;
        androidx.view.e0 e0VarA;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.p;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            i8 i8Var = this.q.j;
            i8Var.getClass();
            try {
                wo0.a.a.c(i8Var.a, (Object) null, 1, (Object) null);
            } catch (IllegalStateException unused) {
            }
            xd xdVar = this.q;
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
                        CollectionsKt.addAll(listMutableListOf, androidx.core.view.x0.a((ViewGroup) view));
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
            p9 p9Var = this.r;
            this.o = bVar;
            this.p = 1;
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
            l6Var = this.o;
            ResultKt.throwOnFailure(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            return Unit.INSTANCE;
        }
        xd xdVar2 = this.q;
        ViewGroup viewGroup2 = ((rm) xdVar2.f).h.get();
        androidx.view.u lifecycle = (viewGroup2 == null || (e0VarA = androidx.view.View.a(viewGroup2)) == null) ? null : e0VarA.getLifecycle();
        if (lifecycle != null) {
            lifecycle.a(xdVar2.n);
        }
        xd xdVar3 = this.q;
        int i2 = xdVar3.m;
        String str = ResidentOffersDataFactory.EMPTY_STRING;
        if (i2 < 26) {
            xdVar3.l.h("Minimum API level for snapshot is not met: " + this.q.m);
            xd xdVar4 = this.q;
            po0.d0<t1> d0Var = xdVar4.i;
            t1.b.C0014b c0014b = t1.b.C0014b.a;
            String str2 = ((rm) xdVar4.f).e;
            if (str2 != null) {
                str = str2;
            }
            d0Var.h(new t1.a(c0014b, str));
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
            xd xdVar5 = this.q;
            po0.d0<t1> d0Var2 = xdVar5.i;
            t1.b.e eVar = t1.b.e.a;
            String str3 = ((rm) xdVar5.f).e;
            if (str3 != null) {
                str = str3;
            }
            d0Var2.h(new t1.a(eVar, str));
        } else if (l6Var instanceof g0.a) {
            ui.d dVar = ((g0.a) l6Var).a;
            if (dVar instanceof ui.b) {
                kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(xdVar3.k), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new la(xdVar3, (ui.b) dVar, null), 3, (Object) null);
            } else if (dVar instanceof ui.c) {
                kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(xdVar3.k), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new xa(xdVar3, (ui.c) dVar, null), 3, (Object) null);
            }
        } else {
            kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(xdVar3.k), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new vb(xdVar3, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }
}
