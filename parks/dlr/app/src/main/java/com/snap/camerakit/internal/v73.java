package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v73 implements mo2 {
    public final /* synthetic */ t34 a;
    public final /* synthetic */ gp0 b;
    public final /* synthetic */ Object c;

    public v73(t34 t34Var, gp0 gp0Var, Object obj) {
        this.a = t34Var;
        this.b = gp0Var;
        this.c = obj;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        vc0.j((gc0) obj, "it");
        this.a.c.b().accept(new a52(this.b.a, this.c));
    }
}
