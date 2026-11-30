package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ro implements sr {
    public final bd4 a;
    public final bd4 b;
    public final lj1 c = l15.a();
    public final et4 d = new et4(new je(this));

    public ro(bd4 bd4Var, bd4 bd4Var2) {
        this.a = bd4Var;
        this.b = bd4Var2;
    }

    @Override // com.snap.camerakit.internal.sr
    public final mo2 b() {
        final lj1 lj1Var = this.c;
        return new mo2() { // from class: com.snap.camerakit.internal.qo
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                lj1Var.a((oe5) obj);
            }
        };
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        throw null;
    }
}
