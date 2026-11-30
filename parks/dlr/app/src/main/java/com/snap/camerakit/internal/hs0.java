package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hs0 implements pq2 {
    public final mw4 a;

    public hs0(mw4 mw4Var) {
        this.a = mw4Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object[] objArr = (Object[]) obj;
        if (objArr.length != 5) {
            throw new IllegalArgumentException("Array of size 5 expected but got " + objArr.length);
        }
        mw4 mw4Var = this.a;
        Object obj2 = objArr[0];
        Object obj3 = objArr[1];
        Object obj4 = objArr[2];
        Object obj5 = objArr[3];
        Object obj6 = objArr[4];
        vc0.k(obj2, "t1");
        vc0.k(obj3, "t2");
        vc0.k(obj4, "t3");
        vc0.k(obj5, "t4");
        vc0.k(obj6, "t5");
        gp0 gp0Var = (gp0) obj6;
        u46 u46Var = (u46) obj5;
        y56 y56Var = (y56) obj4;
        Long l = (Long) obj3;
        Long l2 = (Long) obj2;
        ks0 ks0Var = (ks0) y56Var.a;
        long jLongValue = ((Number) y56Var.b).longValue();
        long j = ks0Var.e;
        return new eo2(mw4Var.a, gp0Var.i.a(), u46Var.b, l2.longValue(), l.longValue(), ks0Var, (j <= 0 || jLongValue <= 0) ? 0.0d : j / (jLongValue / 1000.0d));
    }
}
