package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c32 implements pq2 {
    public final /* synthetic */ wq4 a;
    public final /* synthetic */ AtomicBoolean b;

    public c32(wq4 wq4Var, AtomicBoolean atomicBoolean) {
        this.a = wq4Var;
        this.b = atomicBoolean;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Throwable th = (Throwable) obj;
        vc0.j(th, "throwable");
        wq4 wq4Var = this.a;
        int i = wq4Var.b;
        if (i != 0 && wq4Var.d > i) {
            if (!this.b.get()) {
                return ae2.x(th);
            }
            int i2 = ae2.a;
            return ua5.b;
        }
        if (((Boolean) wq4Var.c.a.a(th)).booleanValue()) {
            long jPow = (long) Math.pow(2.0d, Math.min(this.a.d, 7));
            wq4 wq4Var2 = this.a;
            wq4Var2.d++;
            return ae2.l(jPow, TimeUnit.SECONDS, wq4Var2.a);
        }
        wq4 wq4Var3 = this.a;
        AtomicBoolean atomicBoolean = this.b;
        wq4Var3.getClass();
        if (!atomicBoolean.get()) {
            return ae2.x(th);
        }
        int i3 = ae2.a;
        return ua5.b;
    }
}
