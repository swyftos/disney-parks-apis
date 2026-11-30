package com.snap.camerakit.internal;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes31.dex */
public final class se0 implements yd1 {
    public final pm0 a;
    public final m52 b;
    public final z1 c;

    public se0(pm0 pm0Var, m52 m52Var, z1 z1Var) {
        this.a = pm0Var;
        this.b = m52Var;
        this.c = z1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.a;
        hx hxVar = (hx) this.b.get();
        yq5 yq5Var = (yq5) this.c.get();
        vc0.j(bd4Var, "viewStub");
        a5 a5Var = new a5(new l2("DefaultLensesComponent.Module#compositeView"), yq5Var.a);
        return bd4Var.D(new rh(wl0.n.camera_kit_lenses_composite_layout, ViewGroup.class, true, hxVar, null, true, false, false)).R(a5Var.k).W(a5Var.k).r0().B0().I(a5Var.k);
    }
}
