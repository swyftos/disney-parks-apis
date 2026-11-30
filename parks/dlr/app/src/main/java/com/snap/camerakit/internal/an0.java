package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class an0 implements d03 {
    public final /* synthetic */ ix0 a;

    public an0(ix0 ix0Var) {
        this.a = ix0Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        if (!d04.a((gc0) this.a.d.a.get())) {
            ix0 ix0Var = this.a;
            z40 z40Var = ix0Var.d;
            d04.b(z40Var.a, ix0Var.c.I(ix0Var.a.k).i(new sc0(this.a), oi4.e, oi4.c));
        }
        return this.a.d;
    }
}
