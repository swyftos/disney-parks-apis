package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k03 implements yd1 {
    public final bb5 a;
    public final pm0 b;

    public k03(bb5 bb5Var, pm0 pm0Var) {
        this.a = bb5Var;
        this.b = pm0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4Var = (bd4) this.a.get();
        bd4 bd4Var2 = (bd4) this.b.a;
        vc0.j(bd4Var2, "muteAudioWhen");
        return new zc(bd4Var, bd4Var2);
    }
}
