package yj;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class r8 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ aa a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8(aa aaVar) {
        super(0);
        this.a = aaVar;
    }

    public final Object invoke() {
        xd xdVar = this.a.a.b;
        if (xdVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            xdVar = null;
        }
        i8 i8Var = xdVar.j;
        i8Var.getClass();
        try {
            rn0.a.a.c(i8Var.a, (Object) null, 1, (Object) null);
        } catch (IllegalStateException unused) {
        }
        kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(xdVar.k), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new ld(xdVar, null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
