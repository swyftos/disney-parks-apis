package yj;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c9 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ aa a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9(aa aaVar) {
        super(0);
        this.a = aaVar;
    }

    public final Object invoke() {
        aa aaVar = this.a;
        xd xdVar = aaVar.a.b;
        s7 s7Var = null;
        if (xdVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            xdVar = null;
        }
        xdVar.a();
        s7 s7Var2 = aaVar.a.c;
        if (s7Var2 != null) {
            s7Var = s7Var2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("overlayLayoutManager");
        }
        View viewA = s7Var.a();
        if (viewA != null) {
            viewA.setVisibility(0);
        }
        return Unit.INSTANCE;
    }
}
