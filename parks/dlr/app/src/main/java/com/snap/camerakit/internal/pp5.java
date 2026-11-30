package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pp5 implements d03 {
    public final bd4 a;
    public final gm4 b;
    public final sc3 c;
    public final zq4 d;

    public pp5(bd4 bd4Var, gm4 gm4Var, sc3 sc3Var, zq4 zq4Var) {
        this.a = bd4Var;
        this.b = gm4Var;
        this.c = sc3Var;
        this.d = zq4Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        fk1 fk1VarT0 = ((bd4) this.b.f.getValue()).q0(new pq2() { // from class: com.snap.camerakit.internal.n96
            @Override // com.snap.camerakit.internal.pq2
            public final /* synthetic */ Object a(Object obj) {
                return vz5.b.a(obj);
            }
        }).D(this.d).m(sf5.a).t0();
        return k93.b(this.a.M(fk1VarT0.e(v55.a)), fk1VarT0).I(((a5) this.c).k).i(uv4.a, oi4.e, oi4.c);
    }
}
