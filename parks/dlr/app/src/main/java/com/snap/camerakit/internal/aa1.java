package com.snap.camerakit.internal;

import java.util.IdentityHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class aa1 {
    public static final aa1 d = new aa1(new u50());
    public final IdentityHashMap a = new IdentityHashMap();
    public final u50 b;
    public ScheduledExecutorService c;

    public aa1(u50 u50Var) {
        this.b = u50Var;
    }

    public static Object a(c01 c01Var) {
        Object obj;
        aa1 aa1Var = d;
        synchronized (aa1Var) {
            try {
                eq0 eq0Var = (eq0) aa1Var.a.get(c01Var);
                if (eq0Var == null) {
                    eq0Var = new eq0(c01Var.a());
                    aa1Var.a.put(c01Var, eq0Var);
                }
                ScheduledFuture scheduledFuture = eq0Var.c;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    eq0Var.c = null;
                }
                eq0Var.b++;
                obj = eq0Var.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public static void b(c01 c01Var, Object obj) {
        aa1 aa1Var = d;
        synchronized (aa1Var) {
            try {
                eq0 eq0Var = (eq0) aa1Var.a.get(c01Var);
                if (eq0Var == null) {
                    throw new IllegalArgumentException("No cached instance found for " + c01Var);
                }
                if (!(obj == eq0Var.a)) {
                    throw new IllegalArgumentException("Releasing the wrong instance");
                }
                gt0.f("Refcount has already reached zero", eq0Var.b > 0);
                int i = eq0Var.b - 1;
                eq0Var.b = i;
                if (i == 0) {
                    gt0.f("Destroy task already scheduled", eq0Var.c == null);
                    if (aa1Var.c == null) {
                        aa1Var.b.getClass();
                        aa1Var.c = Executors.newSingleThreadScheduledExecutor(hi2.h("grpc-shared-destroyer-%d"));
                    }
                    eq0Var.c = aa1Var.c.schedule(new gx5(new rf0(aa1Var, eq0Var, c01Var, obj)), 1L, TimeUnit.SECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
