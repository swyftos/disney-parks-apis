package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ee extends nd0 {
    public static final bz1 o;
    public static final /* synthetic */ boolean p = true;
    public final ScheduledFuture a;
    public final Executor b;
    public final x42 c;
    public volatile boolean d;
    public p30 e;
    public nd0 f;
    public lg2 g;
    public List h;
    public io3 i;
    public final x42 j;
    public final rp3 k;
    public final v41 l;
    public final long m;
    public final /* synthetic */ lo n;

    static {
        Logger.getLogger(ee.class.getName());
        o = new bz1();
    }

    public ee(lo loVar, x42 x42Var, rp3 rp3Var, v41 v41Var) {
        ScheduledFuture<?> scheduledFutureSchedule;
        this.n = loVar;
        wn1 wn1Var = loVar.d;
        Logger logger = wn1.e0;
        wn1Var.getClass();
        Executor executor = v41Var.b;
        executor = executor == null ? wn1Var.j : executor;
        i90 i90Var = loVar.d.i;
        c66 c66Var = v41Var.a;
        this.h = new ArrayList();
        this.b = (Executor) gt0.a(executor, "callExecutor");
        gt0.a(i90Var, "scheduler");
        x42 x42VarC = x42.c();
        this.c = x42VarC;
        x42VarC.getClass();
        if (c66Var == null) {
            scheduledFutureSchedule = null;
        } else {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long jA = c66Var.a(timeUnit);
            long jAbs = Math.abs(jA);
            TimeUnit timeUnit2 = TimeUnit.SECONDS;
            long nanos = jAbs / timeUnit2.toNanos(1L);
            long jAbs2 = Math.abs(jA) % timeUnit2.toNanos(1L);
            StringBuilder sb = new StringBuilder();
            if (jA < 0) {
                sb.append("ClientCall started after CallOptions deadline was exceeded. Deadline has been exceeded for ");
            } else {
                sb.append("Deadline CallOptions will be exceeded in ");
            }
            sb.append(nanos);
            sb.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
            sb.append("s. ");
            scheduledFutureSchedule = i90Var.a.schedule(new l00(this, sb), jA, timeUnit);
        }
        this.a = scheduledFutureSchedule;
        this.j = x42Var;
        this.k = rp3Var;
        this.l = v41Var;
        loVar.d.a0.getClass();
        this.m = System.nanoTime();
    }

    @Override // com.snap.camerakit.internal.nd0
    public final void a() {
        g(new dp1(this));
    }

    @Override // com.snap.camerakit.internal.nd0
    public final void b(int i) {
        if (this.d) {
            this.f.b(i);
        } else {
            g(new xe1(this, i));
        }
    }

    @Override // com.snap.camerakit.internal.nd0
    public final void c(p30 p30Var, jg1 jg1Var) {
        lg2 lg2Var;
        boolean z;
        gt0.f("already started", this.e == null);
        synchronized (this) {
            try {
                this.e = p30Var;
                lg2Var = this.g;
                z = this.d;
                if (!z) {
                    io3 io3Var = new io3(p30Var);
                    this.i = io3Var;
                    p30Var = io3Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (lg2Var != null) {
            this.b.execute(new d92(this, p30Var, lg2Var));
        } else if (z) {
            this.f.c(p30Var, jg1Var);
        } else {
            g(new pk0(this, p30Var, jg1Var));
        }
    }

    @Override // com.snap.camerakit.internal.nd0
    public final void d(Object obj) {
        if (this.d) {
            this.f.d(obj);
        } else {
            g(new x41(this, obj));
        }
    }

    @Override // com.snap.camerakit.internal.nd0
    public final void e(String str, Throwable th) {
        lg2 lg2Var = lg2.f;
        lg2 lg2VarE = str != null ? lg2Var.e(str) : lg2Var.e("Call cancelled without message");
        if (th != null) {
            lg2VarE = lg2VarE.b(th);
        }
        f(lg2VarE, false);
    }

    public final void f(lg2 lg2Var, boolean z) {
        p30 p30Var;
        synchronized (this) {
            try {
                nd0 nd0Var = this.f;
                boolean z2 = true;
                if (nd0Var == null) {
                    bz1 bz1Var = o;
                    if (nd0Var != null) {
                        z2 = false;
                    }
                    gt0.h(nd0Var, "realCall already set to %s", z2);
                    ScheduledFuture scheduledFuture = this.a;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f = bz1Var;
                    p30Var = this.e;
                    this.g = lg2Var;
                    z2 = false;
                } else if (z) {
                    return;
                } else {
                    p30Var = null;
                }
                if (z2) {
                    g(new dv0(this, lg2Var));
                } else {
                    if (p30Var != null) {
                        this.b.execute(new d92(this, p30Var, lg2Var));
                    }
                    h();
                }
                hj4 hj4Var = this.n.d.o;
                hj4Var.b.add((Runnable) gt0.a(new f4(this), "runnable is null"));
                hj4Var.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.d) {
                    runnable.run();
                } else {
                    this.h.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0035  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004f, code lost:
    
        if (r0.hasNext() == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0051, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        io3 io3Var;
        List list;
        boolean z = p;
        if (!z && this.f == null) {
            throw new AssertionError();
        }
        if (!z && this.d) {
            throw new AssertionError();
        }
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                if (this.h.isEmpty()) {
                    break;
                }
                list = this.h;
                this.h = arrayList;
            }
            if (io3Var != null) {
                this.b.execute(new pa0(this, io3Var));
            }
            list.clear();
            arrayList = list;
        }
        this.h = null;
        this.d = true;
        io3Var = this.i;
        if (io3Var != null) {
            this.b.execute(new pa0(this, io3Var));
        }
    }

    public final void i() {
        wp wpVar;
        x42 x42VarA = this.j.a();
        try {
            v41 v41Var = this.l;
            bv0 bv0Var = d24.a;
            this.n.d.a0.getClass();
            nd0 nd0VarH = this.n.h(this.k, v41Var.b(bv0Var, Long.valueOf(System.nanoTime() - this.m)));
            this.j.b(x42VarA);
            synchronized (this) {
                try {
                    nd0 nd0Var = this.f;
                    if (nd0Var != null) {
                        wpVar = null;
                    } else {
                        gt0.h(nd0Var, "realCall already set to %s", nd0Var == null);
                        ScheduledFuture scheduledFuture = this.a;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        this.f = nd0VarH;
                        wpVar = new wp(this, this.c);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (wpVar == null) {
                hj4 hj4Var = this.n.d.o;
                hj4Var.b.add((Runnable) gt0.a(new f4(this), "runnable is null"));
                hj4Var.a();
                return;
            }
            wn1 wn1Var = this.n.d;
            v41 v41Var2 = this.l;
            wn1Var.getClass();
            Executor executor = v41Var2.b;
            if (executor == null) {
                executor = wn1Var.j;
            }
            executor.execute(new o76(this, wpVar));
        } catch (Throwable th2) {
            this.j.b(x42VarA);
            throw th2;
        }
    }

    public final String toString() {
        return new lx0(ee.class.getSimpleName()).a(this.f, "realCall").toString();
    }
}
