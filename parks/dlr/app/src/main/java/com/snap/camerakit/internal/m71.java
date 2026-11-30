package com.snap.camerakit.internal;

import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m71 implements com.snap.camerakit.d, d03 {
    public final dk0.t a;
    public final bd4 b;
    public final et4 c = new et4(px0.b);

    public m71(dk0.t tVar, bd4 bd4Var) {
        this.a = tVar;
        this.b = bd4Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return this.b.v0(new ai(this)).i(oi4.d, oi4.e, oi4.c);
    }

    public final Closeable connectInput(com.snap.camerakit.d.a aVar) {
        vc0.j(aVar, "input");
        bd4 bd4Var = this.b;
        x53 x53Var = (x53) this.c.getValue();
        x53Var.getClass();
        return ki1.c(bd4.u(va1.a, new vj5(x53Var), bd4Var).v0(new kn0(aVar)).i(oi4.d, oi4.e, oi4.c));
    }
}
