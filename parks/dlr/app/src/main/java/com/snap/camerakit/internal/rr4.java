package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rr4 implements k9 {
    public final gb2 a;
    public final et4 b;

    public rr4(gb2 gb2Var) {
        vc0.j(gb2Var, "lensCore");
        this.a = gb2Var;
        this.b = new et4(new sh4(this));
    }

    @Override // com.snap.camerakit.internal.k9
    public final b03 a() {
        return (b03) this.b.getValue();
    }
}
