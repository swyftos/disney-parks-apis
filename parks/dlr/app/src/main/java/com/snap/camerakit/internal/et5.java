package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class et5 extends dz0 {
    public final long b;
    public final TimeUnit c;
    public final y22 d;

    public et5(bd4 bd4Var, long j, TimeUnit timeUnit, y22 y22Var) {
        super(bd4Var);
        this.b = j;
        this.c = timeUnit;
        this.d = y22Var;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        this.a.d(new hj5(new jz0(ik3Var), this.b, this.c, this.d.k()));
    }
}
