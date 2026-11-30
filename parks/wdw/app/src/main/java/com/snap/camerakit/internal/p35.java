package com.snap.camerakit.internal;

import android.view.View;

/* JADX INFO: loaded from: classes31.dex */
public abstract class p35 extends yl2 {
    public hx b;

    public static final qo2 c(bd4 bd4Var, hx hxVar, bd4 bd4Var2) {
        vc0.j(bd4Var, "$keyboardOverlapBottom");
        vc0.j(hxVar, "$onPreviewLocationChanged");
        vc0.j(bd4Var2, "upstream");
        return bd4Var2.v0(new mt4(bd4Var, hxVar));
    }

    public final p35 d(bd4 bd4Var, final pr4 pr4Var) {
        fu0.a.a("TextInputComponent", "Builder#attachToviewGroup", new Object[0]);
        a5 a5Var = new a5(new l2("TextInputComponent.Builder#attachToviewGroup"), ((wg0) ((md5) b())).F().a);
        final fk1 fk1VarB0 = bd4Var.v0(j76.a).R(a5Var.k).W(a5Var.k).f0().r0().B0();
        bd4 bd4VarV0 = bd4Var.v0(new pb3(fk1VarB0));
        zq4 zq4Var = new zq4() { // from class: com.snap.camerakit.internal.o35
            @Override // com.snap.camerakit.internal.zq4
            public final qo2 a(bd4 bd4Var2) {
                return p35.c(fk1VarB0, pr4Var, bd4Var2);
            }
        };
        int i = wl0.n.camera_kit_lenses_text_input_view;
        hx hxVar = this.b;
        if (hxVar == null) {
            vc0.h("asyncLayoutInflaterFactory");
            throw null;
        }
        fk1 fk1VarB1 = bd4Var.D(new va6(i, View.generateViewId(), hxVar)).D(zq4Var).R(a5Var.k).W(a5Var.k).r0().B0();
        m2 m2Var = (m2) this;
        m2Var.d = fk1VarB1;
        m2Var.e = bd4VarV0;
        return this;
    }
}
