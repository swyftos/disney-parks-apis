package com.snap.camerakit.internal;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ng1 implements au1 {
    public final z04 a;
    public final ou4 b;
    public final a5 c;
    public final long d;
    public final TimeUnit e;
    public final ConcurrentHashMap f;

    public ng1(z04 z04Var, ou4 ou4Var, a5 a5Var) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        vc0.j(timeUnit, "keepAliveTimeUnit");
        this.a = z04Var;
        this.b = ou4Var;
        this.c = a5Var;
        this.d = 5L;
        this.e = timeUnit;
        this.f = new ConcurrentHashMap();
    }

    public static final void d(ng1 ng1Var, gr grVar) {
        vc0.j(ng1Var, "this$0");
        vc0.j(grVar, "$contentUri");
        ng1Var.f.remove(((bq5) grVar).a());
    }

    @Override // com.snap.camerakit.internal.hx
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final bd4 a(gp0 gp0Var) {
        Object objPutIfAbsent;
        vc0.j(gp0Var, "lens");
        final gr grVarA = gp0Var.a();
        if (!(grVarA instanceof bq5)) {
            return bd4.j0(y91.d);
        }
        ConcurrentHashMap concurrentHashMap = this.f;
        bq5 bq5Var = (bq5) grVarA;
        String strA = bq5Var.a();
        Object objZ0 = concurrentHashMap.get(strA);
        if (objZ0 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(strA, (objZ0 = this.a.c(new fl2(new cx4(bq5Var), y61.c, true)).k(new o61(gp0Var, this)).R(this.c.g).m0().o(new jz4() { // from class: com.snap.camerakit.internal.mg1
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                ng1.d(this.a, grVarA);
            }
        }).r0().z0(this.d, this.e, this.c.g)))) != null) {
            objZ0 = objPutIfAbsent;
        }
        return (bd4) objZ0;
    }
}
