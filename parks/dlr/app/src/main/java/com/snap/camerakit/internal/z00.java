package com.snap.camerakit.internal;

import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z00 extends bv5 {
    public final /* synthetic */ gb0 m;

    public z00(gb0 gb0Var) {
        this.m = gb0Var;
    }

    @Override // com.snap.camerakit.internal.bv5
    public final void k() {
        gb0 gb0Var = this.m;
        ql2 ql2Var = ql2.CANCEL;
        gb0Var.getClass();
        vc0.j(ql2Var, "errorCode");
        if (gb0Var.f(ql2Var, null)) {
            gb0Var.b.b(gb0Var.a, ql2Var);
        }
        tl4 tl4Var = this.m.b;
        synchronized (tl4Var) {
            long j = tl4Var.n;
            long j2 = tl4Var.m;
            if (j < j2) {
                return;
            }
            tl4Var.m = j2 + 1;
            tl4Var.o = System.nanoTime() + ((long) 1000000000);
            tl4Var.h.b(new qo3(ej1.a(new StringBuilder(), tl4Var.c, " ping"), tl4Var), 0L);
        }
    }

    public final void l() {
        if (j()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
