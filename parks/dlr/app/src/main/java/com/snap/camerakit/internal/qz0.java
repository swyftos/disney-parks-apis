package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qz0 extends y22 {
    public final y22 c;
    public final ec2 d;

    /* JADX WARN: Multi-variable type inference failed */
    public qz0(y22 y22Var, hc hcVar) {
        vc0.j(y22Var, "scheduler");
        this.c = y22Var;
        this.d = (ec2) hcVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc] */
    @Override // com.snap.camerakit.internal.y22
    public final ms1 k() {
        ?? r1 = this.d;
        ms1 ms1VarK = this.c.k();
        vc0.i(ms1VarK, "scheduler.createWorker()");
        l40.b.getClass();
        return new sp0(r1, ms1VarK, new hd3());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc] */
    @Override // com.snap.camerakit.internal.y22
    public final gc0 l(Runnable runnable) {
        vc0.j(runnable, "run");
        if (((Boolean) this.d.a()).booleanValue()) {
            return b(runnable, 0L, TimeUnit.NANOSECONDS);
        }
        l40.b.getClass();
        ud0.c(runnable).run();
        m16 m16Var = m16.INSTANCE;
        vc0.i(m16Var, "{\n            Schedulers…duleDirect(run)\n        }");
        return m16Var;
    }
}
