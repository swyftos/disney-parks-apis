package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class la1 implements sr {
    public final qb4 a;
    public final lj1 b;
    public final mo2 c;
    public final et4 d;

    public la1(qb4 qb4Var) {
        this.a = qb4Var;
        final lj1 lj1VarA = l15.a();
        this.b = lj1VarA;
        this.c = new mo2() { // from class: com.snap.camerakit.internal.ka1
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                lj1VarA.a((xv0) obj);
            }
        };
        this.d = new et4(new m01(this));
    }

    @Override // com.snap.camerakit.internal.sr
    public final mo2 b() {
        throw null;
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        throw null;
    }
}
