package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ng2 implements mx {
    public final gb2 a;
    public final Object b;

    public ng2(gb2 gb2Var) {
        vc0.j(gb2Var, "lensCore");
        this.a = gb2Var;
        this.b = w24.a(zy4.PUBLICATION, new s62(this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.mx
    public final b03 getVolume() {
        return (b03) this.b.getValue();
    }
}
