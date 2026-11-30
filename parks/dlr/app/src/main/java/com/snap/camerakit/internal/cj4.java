package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cj4 implements pq2 {
    public final /* synthetic */ fn1 a;
    public final /* synthetic */ String b;

    public cj4(fn1 fn1Var, String str) {
        this.a = fn1Var;
        this.b = str;
    }

    public static final Boolean b(Throwable th) {
        vc0.j(th, "it");
        return Boolean.FALSE;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final qo2 a(qy2 qy2Var) {
        vc0.j(qy2Var, "lensCore");
        return tu3.a(qy2Var.h().e()).l(10L, TimeUnit.SECONDS, this.a.e.g).D(new pq2() { // from class: com.snap.camerakit.internal.bj4
            @Override // com.snap.camerakit.internal.pq2
            public final Object a(Object obj) {
                return cj4.b((Throwable) obj);
            }
        }).z(new y64(this.b));
    }
}
