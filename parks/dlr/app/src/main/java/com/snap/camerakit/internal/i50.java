package com.snap.camerakit.internal;

import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i50 extends y22 {
    public static final ek d;
    public static final hy0 e;
    public static final int f;
    public static final uu g;
    public final AtomicReference c;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx3.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        f = iAvailableProcessors;
        uu uuVar = new uu(new hy0("RxComputationShutdown"));
        g = uuVar;
        uuVar.c();
        hy0 hy0Var = new hy0("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), 0);
        e = hy0Var;
        ek ekVar = new ek(0, hy0Var);
        d = ekVar;
        for (uu uuVar2 : ekVar.b) {
            uuVar2.c();
        }
    }

    public i50() {
        hy0 hy0Var = e;
        ek ekVar = d;
        AtomicReference atomicReference = new AtomicReference(ekVar);
        this.c = atomicReference;
        ek ekVar2 = new ek(f, hy0Var);
        if (a0.d1.a(atomicReference, ekVar, ekVar2)) {
            return;
        }
        for (uu uuVar : ekVar2.b) {
            uuVar.c();
        }
    }

    @Override // com.snap.camerakit.internal.y22
    public final gc0 a(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        uu uuVar;
        Future future;
        ek ekVar = (ek) this.c.get();
        int i = ekVar.a;
        if (i == 0) {
            uuVar = g;
        } else {
            uu[] uuVarArr = ekVar.b;
            long j3 = ekVar.c;
            ekVar.c = 1 + j3;
            uuVar = uuVarArr[(int) (j3 % ((long) i))];
        }
        uuVar.getClass();
        Runnable runnableC = ud0.c(runnable);
        boolean z = true;
        if (j2 > 0) {
            e40 e40Var = new e40(runnableC, true);
            try {
                e40Var.a(uuVar.a.scheduleAtFixedRate(e40Var, j, j2, timeUnit));
                return e40Var;
            } catch (RejectedExecutionException e2) {
                ud0.g(e2);
                return m16.INSTANCE;
            }
        }
        xw0 xw0Var = new xw0(runnableC, uuVar.a);
        try {
            Future futureSubmit = j <= 0 ? uuVar.a.submit(xw0Var) : uuVar.a.schedule(xw0Var, j, timeUnit);
            do {
                future = (Future) xw0Var.c.get();
                if (future == xw0.f) {
                    if (xw0Var.e == Thread.currentThread()) {
                        z = false;
                    }
                    futureSubmit.cancel(z);
                    return xw0Var;
                }
            } while (!a0.d1.a(xw0Var.c, future, futureSubmit));
            return xw0Var;
        } catch (RejectedExecutionException e3) {
            ud0.g(e3);
            return m16.INSTANCE;
        }
    }

    @Override // com.snap.camerakit.internal.y22
    public final gc0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        uu uuVar;
        ek ekVar = (ek) this.c.get();
        int i = ekVar.a;
        if (i == 0) {
            uuVar = g;
        } else {
            uu[] uuVarArr = ekVar.b;
            long j2 = ekVar.c;
            ekVar.c = 1 + j2;
            uuVar = uuVarArr[(int) (j2 % ((long) i))];
        }
        uuVar.getClass();
        be0 be0Var = new be0(ud0.c(runnable), true);
        try {
            be0Var.a(j <= 0 ? uuVar.a.submit(be0Var) : uuVar.a.schedule(be0Var, j, timeUnit));
            return be0Var;
        } catch (RejectedExecutionException e2) {
            ud0.g(e2);
            return m16.INSTANCE;
        }
    }

    @Override // com.snap.camerakit.internal.y22
    public final ms1 k() {
        uu uuVar;
        ek ekVar = (ek) this.c.get();
        int i = ekVar.a;
        if (i == 0) {
            uuVar = g;
        } else {
            uu[] uuVarArr = ekVar.b;
            long j = ekVar.c;
            ekVar.c = 1 + j;
            uuVar = uuVarArr[(int) (j % ((long) i))];
        }
        return new aa(uuVar);
    }
}
