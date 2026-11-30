package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pj1 implements b31 {
    public final /* synthetic */ t34 a;
    public final /* synthetic */ ek0.b.a b;

    public pj1(t34 t34Var, ek0.b.a aVar) {
        this.a = t34Var;
        this.b = aVar;
    }

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        vc0.j((g02) obj, "it");
        return !this.a.f.containsKey(this.b);
    }
}
