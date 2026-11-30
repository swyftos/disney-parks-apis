package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cv5 implements d03 {
    public final bb5 a;
    public final yd1 b;
    public final pm0 c;
    public final yd1 d;

    public cv5(cq2 cq2Var, bd4 bd4Var, bd4 bd4Var2, hx hxVar) {
        bb5 bb5Var = new bb5(cq2Var);
        this.a = bb5Var;
        this.b = new z02(new k03(bb5Var, new pm0(bd4Var2)));
        pm0 pm0Var = new pm0(bd4Var);
        this.c = pm0Var;
        this.d = new z02(new ia3(bb5Var, pm0Var, new z02(new hl3(new al5(cq2Var))), new pm0(hxVar)));
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return bd4.x((bd4) ((zc) this.b.get()).c.getValue(), ((d03) this.d.get()).a());
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return a().i(oi4.d, oi4.e, oi4.c);
    }
}
