package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ak implements mo2 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ t34 b;
    public final /* synthetic */ gp0 c;

    public ak(boolean z, t34 t34Var, gp0 gp0Var) {
        this.a = z;
        this.b = t34Var;
        this.c = gp0Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        vc0.j((gc0) obj, "it");
        this.b.c.b().accept(new ou1(this.c.a, this.a ? new wo2() : new ez2()));
    }
}
