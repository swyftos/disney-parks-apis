package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class au3 implements b80 {
    public final gb2 a;
    public final x53 b;
    public final e93 c;
    public final et4 d;

    public au3(gb2 gb2Var) {
        vc0.j(gb2Var, "lensCore");
        this.a = gb2Var;
        x53 x53VarJ = x53.J();
        x53VarJ.L();
        this.b = x53VarJ;
        this.c = new e93(this);
        gb2Var.d.a(gb2Var.b(new bp2(this)));
        this.d = new et4(new jz2(this));
    }

    public final void a(rx rxVar) {
        gb2 gb2Var = this.a;
        fk3 fk3Var = new fk3(rxVar);
        gb2Var.getClass();
        gb2Var.d.a(gb2Var.b(fk3Var));
    }

    @Override // com.snap.camerakit.internal.sr
    public final mo2 b() {
        return new mo2() { // from class: com.snap.camerakit.internal.zt3
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                this.a.a((rx) obj);
            }
        };
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        return (bd4) this.d.getValue();
    }
}
