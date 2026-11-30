package com.snap.camerakit.internal;

import android.content.Context;
import com.snap.camerakit.extension.Extension;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d0 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final mk3 c;
    public final qz2 d;
    public final jh4 e;
    public final kv5 f;
    public final yd1 g;
    public final z1 h;

    public d0(pm0 pm0Var, yd1 yd1Var, mk3 mk3Var, qz2 qz2Var, jh4 jh4Var, kv5 kv5Var, yd1 yd1Var2, z1 z1Var) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = mk3Var;
        this.d = qz2Var;
        this.e = jh4Var;
        this.f = kv5Var;
        this.g = yd1Var2;
        this.h = z1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        b56 b56Var = (b56) this.a.a;
        yd1 yd1Var = this.b;
        Context context = (Context) this.c.get();
        m53 m53Var = (m53) this.d.get();
        Extension.Registry registry = (Extension.Registry) this.e.get();
        gs5 gs5Var = (gs5) this.f.get();
        nj1 nj1Var = (nj1) this.g.get();
        yq5 yq5Var = (yq5) this.h.get();
        vc0.j(yd1Var, "lensesContentComponent");
        vc0.j(nj1Var, "disposeOnClose");
        if (b56Var != null) {
            return new ks5(b56Var);
        }
        return new a45((m42) ((i70) yd1Var.get()).y.get(), new j(context, new a5(new l2("DefaultLensesComponent.Module#groupLensRepositoryProvider"), yq5Var.a), registry, nj1Var, m53Var, gs5Var));
    }
}
