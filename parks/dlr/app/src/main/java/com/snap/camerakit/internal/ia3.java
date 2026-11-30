package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ia3 implements yd1 {
    public final bb5 a;
    public final pm0 b;
    public final yd1 c;
    public final pm0 d;

    public ia3(bb5 bb5Var, pm0 pm0Var, yd1 yd1Var, pm0 pm0Var2) {
        this.a = bb5Var;
        this.b = pm0Var;
        this.c = yd1Var;
        this.d = pm0Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.get();
        bd4 bd4Var2 = (bd4) this.b.a;
        sc3 sc3Var = (sc3) this.c.get();
        hx hxVar = (hx) this.d.a;
        vc0.j(bd4Var2, "modifyAudioWhen");
        vc0.j(sc3Var, "qualifiedSchedulers");
        vc0.j(hxVar, "audioProcessorAttachment");
        return new h15(bd4Var, bd4Var2, hxVar, sc3Var);
    }
}
