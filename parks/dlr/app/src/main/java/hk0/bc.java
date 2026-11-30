package hk0;

import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bc extends s9 {
    public static final ca c;
    public static final y1 d;
    public static final int e;
    public static final ab f;
    public final ThreadFactory a;
    public final AtomicReference b = new AtomicReference(c);

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx3.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        e = iAvailableProcessors;
        ab abVar = new ab(new y1("RxComputationShutdown"));
        f = abVar;
        abVar.b();
        y1 y1Var = new y1("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        d = y1Var;
        ca caVar = new ca(0, y1Var);
        c = caVar;
        for (ab abVar2 : caVar.b) {
            abVar2.b();
        }
    }

    public bc(y1 y1Var) {
        this.a = y1Var;
        e();
    }

    @Override // hk0.s9
    public final p4 b(Runnable runnable, long j, TimeUnit timeUnit) {
        ab abVar;
        Future future;
        ca caVar = (ca) this.b.get();
        int i = caVar.a;
        if (i == 0) {
            abVar = f;
        } else {
            ab[] abVarArr = caVar.b;
            long j2 = caVar.c;
            caVar.c = 1 + j2;
            abVar = abVarArr[(int) (j2 % ((long) i))];
        }
        abVar.getClass();
        c5 c5Var = new c5(w.c(runnable), true);
        try {
            Future futureSubmit = j <= 0 ? abVar.a.submit(c5Var) : abVar.a.schedule(c5Var, j, timeUnit);
            do {
                future = (Future) c5Var.get();
                if (future == k.d) {
                    break;
                }
                if (future == k.e) {
                    if (c5Var.c == Thread.currentThread()) {
                        futureSubmit.cancel(false);
                        return c5Var;
                    }
                    futureSubmit.cancel(c5Var.b);
                    return c5Var;
                }
            } while (!a0.d1.a(c5Var, future, futureSubmit));
            return c5Var;
        } catch (RejectedExecutionException e2) {
            w.f(e2);
            return ek.INSTANCE;
        }
    }

    @Override // hk0.s9
    public final s8 c() {
        ab abVar;
        ca caVar = (ca) this.b.get();
        int i = caVar.a;
        if (i == 0) {
            abVar = f;
        } else {
            ab[] abVarArr = caVar.b;
            long j = caVar.c;
            caVar.c = 1 + j;
            abVar = abVarArr[(int) (j % ((long) i))];
        }
        return new c9(abVar);
    }

    @Override // hk0.s9
    public final void d() {
        AtomicReference atomicReference = this.b;
        ca caVar = c;
        ca caVar2 = (ca) atomicReference.getAndSet(caVar);
        if (caVar2 != caVar) {
            for (ab abVar : caVar2.b) {
                abVar.b();
            }
        }
    }

    public final void e() {
        ca caVar = new ca(e, this.a);
        if (a0.d1.a(this.b, c, caVar)) {
            return;
        }
        for (ab abVar : caVar.b) {
            abVar.b();
        }
    }
}
