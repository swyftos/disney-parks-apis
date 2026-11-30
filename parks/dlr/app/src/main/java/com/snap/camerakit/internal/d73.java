package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d73 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final yd1 c;
    public final yd1 d;
    public final yd1 e;
    public final z1 f;

    public d73(pm0 pm0Var, yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3, yd1 yd1Var4, z1 z1Var) {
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
        qq5 qq5Var = (qq5) this.c.get();
        bd4 bd4Var2 = (bd4) this.d.get();
        hx hxVar = (hx) this.e.get();
        yq5 yq5Var = (yq5) this.f.get();
        vc0.j(u26Var, "defaultLensesComponent");
        vc0.j(bd4Var, "cameraLifecycle");
        vc0.j(qq5Var, "defaultLensAudioProcessor");
        vc0.j(bd4Var2, "muteAudioWhen");
        vc0.j(hxVar, "muteAudioConsumer");
        return new ye5(new is1(u26Var, qq5Var, bd4Var, new a5(new l2("AudioBuilder"), yq5Var.a), bd4Var2, hxVar));
    }
}
