package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sy implements sr {
    public final bd4 a;
    public final bd4 b;
    public final lj1 c = l15.a();
    public final f36 d = bd4.K(new f72() { // from class: com.snap.camerakit.internal.qy
        @Override // com.snap.camerakit.internal.f72
        public final Object get() {
            return sy.a(this.a);
        }
    });

    public sy(bd4 bd4Var, bd4 bd4Var2) {
        this.a = bd4Var;
        this.b = bd4Var2;
    }

    public static final qo2 a(sy syVar) {
        vc0.j(syVar, "this$0");
        fk1 fk1VarT0 = bd4.B(syVar.a.v0(new gn5(syVar)).q0(lx5.a).t0(), syVar.a.v0(f76.a).P(wu.class).q0(w3.a), syVar.c.P(as2.class).e(vd.a).q0(bo.a)).t0();
        return bd4.x(syVar.b.M(fk1VarT0.e(g74.a)).v0(ep2.a), fk1VarT0).v0(new k35(syVar)).f0();
    }

    @Override // com.snap.camerakit.internal.sr
    public final mo2 b() {
        final lj1 lj1Var = this.c;
        return new mo2() { // from class: com.snap.camerakit.internal.ry
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                lj1Var.a((wb3) obj);
            }
        };
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        throw null;
    }
}
