package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gj0 implements pq2 {
    public final /* synthetic */ long a;
    public final /* synthetic */ TimeUnit b;
    public final /* synthetic */ st0 c;

    public gj0(long j, TimeUnit timeUnit, st0 st0Var) {
        this.a = j;
        this.b = timeUnit;
        this.c = st0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ai0 ai0Var = (ai0) obj;
        vc0.j(ai0Var, "accumulator");
        long j = this.a;
        return bd4.l(j, j, this.b, ((a5) this.c.c).g).q0(new g90(ai0Var));
    }
}
