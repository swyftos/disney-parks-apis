package com.snap.camerakit.internal;

import android.view.View;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: classes31.dex */
public final class ba implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final yd1 c;
    public final yd1 d;
    public final yd1 e;
    public final z1 f;

    public ba(pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3, yd1 yd1Var4, z1 z1Var) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = yd1Var2;
        this.d = yd1Var3;
        this.e = yd1Var4;
        this.f = z1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        u26 u26Var = (u26) this.a.a;
        bd4 bd4Var = (bd4) this.b.get();
        p05 p05Var = (p05) this.c.get();
        op3 op3Var = (op3) this.d.get();
        LensesComponent.LoadingOverlay.Configuration configuration = (LensesComponent.LoadingOverlay.Configuration) this.e.get();
        this.f.get();
        vc0.j(u26Var, "component");
        vc0.j(bd4Var, "viewGroupProvider");
        vc0.j(p05Var, "lensDownloadStatusProvider");
        vc0.j(op3Var, "cameraUseCase");
        vc0.j(configuration, "loadingOverlayConfiguration");
        if (!configuration.getEnabled()) {
            return wb5.a;
        }
        dh0 dh0Var = new dh0();
        dh0Var.a = u26Var;
        dh0Var.b = u26Var;
        lt5 lt5Var = lt5.a;
        dh0Var.c = lt5Var;
        dh0Var.d = uj3.a;
        dh0Var.e = lt5Var;
        dh0 dh0VarC = dh0Var.a(bd4Var.p(View.class).v0(new es(wl0.m.camerakit_lens_loading_overlay_view_stub)));
        dh0VarC.d = p05Var;
        dh0VarC.e = op3Var.e().q0(si1.a);
        return dh0VarC;
    }
}
