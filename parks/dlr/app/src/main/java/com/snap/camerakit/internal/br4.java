package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class br4 {
    public static bv5 a() throws InterruptedException {
        bv5 bv5Var = bv5.l;
        vc0.d(bv5Var);
        bv5 bv5Var2 = bv5Var.f;
        if (bv5Var2 == null) {
            long jNanoTime = System.nanoTime();
            bv5.i.await(bv5.j, TimeUnit.MILLISECONDS);
            bv5 bv5Var3 = bv5.l;
            vc0.d(bv5Var3);
            if (bv5Var3.f != null || System.nanoTime() - jNanoTime < bv5.k) {
                return null;
            }
            return bv5.l;
        }
        long jNanoTime2 = bv5Var2.g - System.nanoTime();
        if (jNanoTime2 > 0) {
            bv5.i.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        bv5 bv5Var4 = bv5.l;
        vc0.d(bv5Var4);
        bv5Var4.f = bv5Var2.f;
        bv5Var2.f = null;
        return bv5Var2;
    }
}
