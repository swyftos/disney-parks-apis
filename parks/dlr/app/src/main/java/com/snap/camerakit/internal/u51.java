package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u51 implements pq2 {
    public final /* synthetic */ wz1 a;
    public final /* synthetic */ be3 b;
    public final /* synthetic */ xm0 c;

    public u51(wz1 wz1Var, be3 be3Var, xm0 xm0Var) {
        this.a = wz1Var;
        this.b = be3Var;
        this.c = xm0Var;
    }

    public static final void b(sk0 sk0Var, u73 u73Var) {
        vc0.j(sk0Var, "$consumed");
        vc0.j(u73Var, "$opener");
        if (sk0Var.a || u73Var.c) {
            return;
        }
        fu0.a.a("HttpResourceResolver", "Disposing unused " + u73Var, new Object[0]);
        u73Var.c();
    }

    public static final void c(wz1 wz1Var, dz3 dz3Var, xm0 xm0Var, oj5 oj5Var) throws IllegalAccessException, IOException, InvocationTargetException {
        vc0.j(wz1Var, "this$0");
        vc0.j(dz3Var, "$httpResource");
        vc0.j(xm0Var, "$payload");
        vc0.j(oj5Var, "emitter");
        vm4 vm4VarA = wz1Var.b.a(((be3) dz3Var).d);
        if (vm4VarA != null) {
            try {
                final sk0 sk0Var = new sk0();
                final u73 u73Var = new u73(vm4VarA.e, dz3Var.a());
                j95 j95VarI = gc0.i(new jz4() { // from class: com.snap.camerakit.internal.t51
                    @Override // com.snap.camerakit.internal.jz4
                    public final void run() {
                        u51.b(sk0Var, u73Var);
                    }
                });
                long j = wz1Var.j;
                TimeUnit timeUnit = wz1Var.k;
                y22 y22Var = wz1Var.d.g;
                Closeable closeable = ki1.a;
                vc0.j(timeUnit, "timeUnit");
                vc0.j(y22Var, "scheduler");
                d04.b((bs3) oj5Var, new ho0(j95VarI, y22Var, j, timeUnit));
                ((bs3) oj5Var).a(new jh5(u73Var, dz3Var.a(), xm0Var, new dw0(sk0Var)));
                wd0.a(vm4VarA, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    wd0.a(vm4VarA, th);
                    throw th2;
                }
            }
        }
    }

    @Override // com.snap.camerakit.internal.pq2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final qo2 a(Object obj) {
        vc0.j(obj, "it");
        final wz1 wz1Var = this.a;
        final be3 be3Var = this.b;
        final xm0 xm0Var = this.c;
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.s51
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) throws IllegalAccessException, IOException, InvocationTargetException {
                u51.c(wz1Var, be3Var, xm0Var, oj5Var);
            }
        });
    }
}
