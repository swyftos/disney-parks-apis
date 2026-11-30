package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k8 implements d03 {
    public final zh0 a;
    public final lk b;

    public k8(zh0 zh0Var, lk lkVar) {
        this.a = zh0Var;
        this.b = lkVar;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        g0 g0VarE = this.b.a(yj5.a).e(ev1.LENSES_PERSISTENT_STORE_EXPIRATION_TIME_IN_MINUTES).e(y16.a);
        final TimeUnit timeUnit = TimeUnit.MINUTES;
        rq0 rq0Var = new rq0(g0VarE.q0(new pq2() { // from class: com.snap.camerakit.internal.sb6
            @Override // com.snap.camerakit.internal.pq2
            public final Object a(Object obj) {
                return Long.valueOf(timeUnit.toMillis(((Number) obj).longValue()));
            }
        }));
        final wr5 wr5Var = new wr5(this);
        es3 es3VarN = rq0Var.w0(new pq2() { // from class: com.snap.camerakit.internal.at
            @Override // com.snap.camerakit.internal.pq2
            public final /* synthetic */ Object a(Object obj) {
                return wr5Var.a(obj);
            }
        }).n();
        kr5 kr5Var = new kr5();
        es3VarN.m(kr5Var);
        return kr5Var;
    }
}
