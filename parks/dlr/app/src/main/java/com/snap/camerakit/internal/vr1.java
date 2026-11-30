package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vr1 implements mo2 {
    public final /* synthetic */ ao0 a;
    public final /* synthetic */ gp0 b;
    public final /* synthetic */ kw0 c;
    public final /* synthetic */ LensesComponent.Lens.LaunchData d;
    public final /* synthetic */ boolean e;

    public vr1(ao0 ao0Var, kw0 kw0Var, gp0 gp0Var, LensesComponent.Lens.LaunchData launchData, boolean z) {
        this.a = ao0Var;
        this.b = gp0Var;
        this.c = kw0Var;
        this.d = launchData;
        this.e = z;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        vc0.j((ue3) obj, "it");
        this.a.n.a(this.b);
        fr3 fr3Var = this.a.l;
        tb0 tb0Var = (tb0) this.c;
        LensesComponent.Lens.LaunchData launchData = this.d;
        jg5 jg5Var = (jg5) fr3Var;
        jg5Var.getClass();
        vc0.j(launchData, "launchData");
        this.a.k.b().accept(new v10(this.b.a, !vc0.f((LensesComponent.Lens.LaunchData) jg5Var.b.put(tb0Var.a, launchData), this.d) || this.e, "DefaultLensProcessor", 12));
    }
}
