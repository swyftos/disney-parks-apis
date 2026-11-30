package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t14 implements Runnable {
    public final /* synthetic */ e85 a;

    public t14(e85 e85Var) {
        this.a = e85Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        synchronized (this.a) {
            try {
                e85 e85Var = this.a;
                e85Var.f = null;
                fy4 fy4Var = e85Var.d;
                fy4 fy4Var2 = fy4.PING_SCHEDULED;
                if (fy4Var == fy4Var2) {
                    e85Var.d = fy4.PING_SENT;
                    e85Var.e = e85Var.a.schedule(e85Var.g, e85Var.j, TimeUnit.NANOSECONDS);
                    z = true;
                } else {
                    if (fy4Var == fy4.PING_DELAYED) {
                        ScheduledExecutorService scheduledExecutorService = e85Var.a;
                        gx5 gx5Var = e85Var.h;
                        long j = e85Var.i;
                        si4 si4Var = e85Var.b;
                        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                        e85Var.f = scheduledExecutorService.schedule(gx5Var, j - timeUnit.convert(si4Var.a(), timeUnit), timeUnit);
                        this.a.d = fy4Var2;
                    }
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            go4 go4Var = this.a.c;
            go4Var.a.l(new zb4(go4Var), wc0.INSTANCE);
        }
    }
}
