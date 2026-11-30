package com.snap.camerakit.internal;

import android.content.Context;
import android.view.View;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: classes31.dex */
public final class u9 implements yd1 {
    public final mk3 a;
    public final pm0 b;
    public final yd1 c;
    public final yd1 d;

    public u9(mk3 mk3Var, pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2) {
        this.a = mk3Var;
        this.b = pm0Var;
        this.c = yd1Var;
        this.d = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Context context = (Context) this.a.get();
        u26 u26Var = (u26) this.b.a;
        bd4 bd4Var = (bd4) this.c.get();
        LensesComponent.Hints.Configuration configuration = (LensesComponent.Hints.Configuration) this.d.get();
        vc0.j(u26Var, "component");
        vc0.j(bd4Var, "viewGroupProvider");
        vc0.j(configuration, "hintsConfiguration");
        if (!configuration.getEnabled()) {
            return wb5.a;
        }
        t52 t52Var = new t52();
        t52Var.a = u26Var;
        t52Var.c = u26Var;
        t52Var.b = new zo2(new et4(new te2(Integer.valueOf(wl0.q.ThemeOverlay_CameraKit_Lenses_Input), ((wg0) u26Var).n())));
        LensesComponent.Hints.View view = configuration.getView();
        if (view != null) {
            t52Var.d = bd4.j0(new l16(context, view));
            return t52Var;
        }
        bd4 bd4VarV0 = bd4Var.p(View.class).v0(new es(wl0.m.camerakit_hint_view_stub));
        a5 a5Var = new a5(new l2("HintComponent#attachToViewStub"), ((wg0) ((gt2) t52Var.b())).F().a);
        int i = wl0.n.camera_kit_lens_hint_view;
        zo2 zo2Var = t52Var.b;
        if (zo2Var != null) {
            t52Var.d = bd4VarV0.D(new rh(i, qk0.class, true, zo2Var, null, false, true, false)).r0().B0().R(a5Var.k).W(a5Var.k);
            return t52Var;
        }
        vc0.h("asyncLayoutInflaterFactory");
        throw null;
    }
}
