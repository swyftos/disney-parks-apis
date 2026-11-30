package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class st3 implements iu2 {
    public final gb2 a;
    public final Object b;

    public st3(gb2 gb2Var) {
        vc0.j(gb2Var, "lensCore");
        this.a = gb2Var;
        this.b = w24.a(zy4.PUBLICATION, new zj3(this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.iu2
    public final b03 a() {
        return (b03) this.b.getValue();
    }
}
