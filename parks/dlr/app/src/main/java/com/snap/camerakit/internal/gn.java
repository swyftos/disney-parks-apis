package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gn implements yd1 {
    public final pm0 a;
    public final po3 b;

    public gn(pm0 pm0Var, po3 po3Var) {
        this.a = pm0Var;
        this.b = po3Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        i42 i42Var = (i42) this.a.a;
        jv1 jv1Var = (jv1) this.b.get();
        vc0.j(i42Var, "applicationInfo");
        vc0.j(jv1Var, "eventAggregator");
        return i42Var.l ? jv1Var.a(sb0.class) : bi1.a;
    }
}
