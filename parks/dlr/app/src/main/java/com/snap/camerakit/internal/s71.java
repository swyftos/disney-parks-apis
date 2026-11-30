package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s71 implements pq2 {
    public final /* synthetic */ gp0 a;
    public final /* synthetic */ ao0 b;
    public final /* synthetic */ kw0 c;
    public final /* synthetic */ LensesComponent.Lens.LaunchData d;
    public final /* synthetic */ boolean e;

    public s71(ao0 ao0Var, kw0 kw0Var, gp0 gp0Var, LensesComponent.Lens.LaunchData launchData, boolean z) {
        this.a = gp0Var;
        this.b = ao0Var;
        this.c = kw0Var;
        this.d = launchData;
        this.e = z;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0043  */
    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        boolean z;
        ue3 ue3Var = (ue3) obj;
        vc0.j(ue3Var, "result");
        if ((ue3Var instanceof jk2) && vc0.f(((jk2) ue3Var).a, this.a.a)) {
            fr3 fr3Var = this.b.l;
            tb0 tb0Var = (tb0) this.c;
            jg5 jg5Var = (jg5) fr3Var;
            jg5Var.getClass();
            vc0.j(tb0Var, "lensId");
            if (!vc0.f((LensesComponent.Lens.LaunchData) jg5Var.b.get(tb0Var.a), this.d) || this.e) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
