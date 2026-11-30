package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e10 implements ze5 {
    public final lj1 a;
    public final et4 b;

    public e10(gb2 gb2Var) {
        vc0.j(gb2Var, "lensCore");
        this.a = l15.a();
        gb2Var.d.a(gb2Var.b(new hg(this)));
        this.b = new et4(new vq(this));
    }

    @Override // com.snap.camerakit.internal.ze5
    public final bd4 a() {
        return (bd4) this.b.getValue();
    }
}
