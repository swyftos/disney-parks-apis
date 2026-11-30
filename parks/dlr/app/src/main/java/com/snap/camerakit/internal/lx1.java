package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lx1 implements sr {
    public final b56 a;
    public final lj1 b = l15.a();
    public final et4 c = new et4(new ln1(this));

    public lx1(b56 b56Var) {
        this.a = b56Var;
    }

    @Override // com.snap.camerakit.internal.sr
    public final mo2 b() {
        final lj1 lj1Var = this.b;
        return new mo2() { // from class: com.snap.camerakit.internal.kx1
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                lj1Var.a((zk2) obj);
            }
        };
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        throw null;
    }
}
