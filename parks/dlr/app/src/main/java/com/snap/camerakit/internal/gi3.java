package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gi3 implements yd1 {
    public final yd1 a;

    public gi3(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        qq5 qq5Var = (qq5) this.a.get();
        vc0.j(qq5Var, "defaultLensAudioProcessor");
        return bd4.j0(qq5Var);
    }
}
