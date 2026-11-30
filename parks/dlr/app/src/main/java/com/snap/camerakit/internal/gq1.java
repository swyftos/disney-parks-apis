package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gq1 implements pq2 {
    public final /* synthetic */ qy2 a;
    public final /* synthetic */ fk1 b;
    public final /* synthetic */ fk1 c;
    public final /* synthetic */ boolean d;

    public gq1(qy2 qy2Var, String str, fk1 fk1Var, fk1 fk1Var2, boolean z) {
        this.a = qy2Var;
        this.b = fk1Var;
        this.c = fk1Var2;
        this.d = z;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ((Boolean) obj).getClass();
        return new co2(this.a.q().a().a(1L, TimeUnit.SECONDS).e0(bd4.x(this.b.e(mw0.a), this.c.e(new d61(this.d))))).m(new dg1(this.d));
    }
}
