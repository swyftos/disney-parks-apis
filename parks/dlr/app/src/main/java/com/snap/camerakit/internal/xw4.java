package com.snap.camerakit.internal;

import android.view.View;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xw4 implements pq2 {
    public final /* synthetic */ gy a;

    public xw4(gy gyVar) {
        this.a = gyVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object obj2 = (LensesComponent.Carousel.View) obj;
        vc0.j(obj2, "view");
        bd4 bd4VarW = null;
        View view = obj2 instanceof View ? (View) obj2 : null;
        if (view != null) {
            final gy gyVar = this.a;
            bd4VarW = bd4.j0(obj2).w(new pv2((View) obj2).e0(new e75(view, false)).u0(new b04(view)).q0(new sa4(view)).f0().O(new mo2() { // from class: com.snap.camerakit.internal.an4
                @Override // com.snap.camerakit.internal.mo2
                public final void accept(Object obj3) {
                    o00 o00Var = (o00) obj3;
                    vc0.j(o00Var, "p0");
                    gyVar.a(o00Var);
                }
            }).v0(ep2.a));
        }
        return bd4VarW == null ? bd4.j0(obj2) : bd4VarW;
    }
}
