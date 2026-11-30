package com.snap.camerakit.internal;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l31 implements pq2 {
    public final /* synthetic */ tn1 a;
    public final /* synthetic */ bq5 b;

    public l31(tn1 tn1Var, bq5 bq5Var) {
        this.a = tn1Var;
        this.b = bq5Var;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc] */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc] */
    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        jh5 jh5Var;
        jh5 jh5Var2 = (jh5) obj;
        vc0.j(jh5Var2, "response");
        tn1 tn1Var = this.a;
        ConcurrentHashMap concurrentHashMap = tn1Var.c;
        bq5 bq5Var = this.b;
        synchronized (concurrentHashMap) {
            try {
                jh5Var = (jh5) tn1Var.c.get(bq5Var);
                if (jh5Var == null) {
                    fu0.a.a("DefaultCoreResourceManager", "createResolver, new for " + bq5Var, new Object[0]);
                    jh5Var2.d.a();
                    f90 f90Var = new f90(bq5Var, new zy(tn1Var, jh5Var2.a, bq5Var, tn1Var.b));
                    gr grVar = jh5Var2.b;
                    xm0 xm0Var = jh5Var2.c;
                    vc0.j(grVar, "uri");
                    vc0.j(xm0Var, "payload");
                    jh5Var = new jh5(f90Var, grVar, xm0Var, k75.b);
                    tn1Var.c.put(bq5Var, jh5Var);
                } else {
                    fu0.a.a("DefaultCoreResourceManager", "createResolver, re-use for " + bq5Var, new Object[0]);
                    jh5Var2.a.c();
                    jh5Var.d.a();
                    gh ghVar = jh5Var.a;
                    fj0 fj0Var = ghVar instanceof fj0 ? (fj0) ghVar : null;
                    if (fj0Var != null) {
                        fj0Var.b();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jh5Var;
    }
}
