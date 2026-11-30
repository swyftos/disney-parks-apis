package com.snap.camerakit.internal;

import java.nio.charset.Charset;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class em2 extends nd0 {
    public static final Logger q = Logger.getLogger(em2.class.getName());
    public static final double r;
    public final rp3 a;
    public final yn b;
    public final Executor c;
    public final boolean d;
    public final bp1 e;
    public final x42 f;
    public cy0 g;
    public final boolean h;
    public v41 i;
    public n63 j;
    public boolean k;
    public boolean l;
    public final h31 m;
    public final ScheduledExecutorService n;
    public hw1 o = hw1.d;
    public j0 p = j0.b;

    static {
        "gzip".getBytes(Charset.forName("US-ASCII"));
        r = TimeUnit.SECONDS.toNanos(1L) * 1.0d;
    }

    public em2(rp3 rp3Var, Executor executor, v41 v41Var, h31 h31Var, ScheduledExecutorService scheduledExecutorService, bp1 bp1Var) {
        this.a = rp3Var;
        String str = rp3Var.b;
        System.identityHashCode(this);
        l25.a.getClass();
        this.b = oa4.a;
        if (executor == wc0.INSTANCE) {
            this.c = new we0();
            this.d = true;
        } else {
            this.c = new vx2(executor);
            this.d = false;
        }
        this.e = bp1Var;
        this.f = x42.c();
        xe3 xe3Var = rp3Var.a;
        this.h = xe3Var == xe3.UNARY || xe3Var == xe3.SERVER_STREAMING;
        this.i = v41Var;
        this.m = h31Var;
        this.n = scheduledExecutorService;
    }

    @Override // com.snap.camerakit.internal.nd0
    public final void a() {
        l25.a.getClass();
        try {
            gt0.f("Not started", this.j != null);
            gt0.f("call was cancelled", !this.k);
            gt0.f("call already half-closed", !this.l);
            this.l = true;
            this.j.b();
        } catch (Throwable th) {
            try {
                l25.a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.nd0
    public final void b(int i) {
        l25.a.getClass();
        try {
            gt0.f("Not started", this.j != null);
            if (!(i >= 0)) {
                throw new IllegalArgumentException("Number requested must be non-negative");
            }
            this.j.c(i);
        } catch (Throwable th) {
            try {
                l25.a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.nd0
    public final void c(p30 p30Var, jg1 jg1Var) {
        l25.a.getClass();
        try {
            f(p30Var, jg1Var);
        } catch (Throwable th) {
            try {
                l25.a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.nd0
    public final void d(Object obj) {
        l25.a.getClass();
        try {
            g(obj);
        } catch (Throwable th) {
            try {
                l25.a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // com.snap.camerakit.internal.nd0
    public final void e(String str, Throwable th) {
        l25.a.getClass();
        try {
            h(str, th);
        } catch (Throwable th2) {
            try {
                l25.a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0081  */
    /* JADX WARN: Code duplicated, block: B:94:0x0211  */
    public final void f(p30 p30Var, jg1 jg1Var) {
        ic2 ic2Var;
        boolean z;
        n63 mt0Var;
        ScheduledExecutorService scheduledExecutorService;
        v41 v41Var;
        gt0.f("Already started", this.j == null);
        gt0.f("call was cancelled", !this.k);
        this.f.getClass();
        v41 v41Var2 = this.i;
        bv0 bv0Var = dx3.g;
        dx3 dx3Var = (dx3) v41Var2.c(bv0Var);
        if (dx3Var != null) {
            Long l = dx3Var.a;
            if (l != null) {
                long jLongValue = l.longValue();
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                if (timeUnit == null) {
                    iw5 iw5Var = c66.d;
                    throw new NullPointerException("units");
                }
                c66 c66Var = new c66(timeUnit.toNanos(jLongValue));
                v41 v41Var3 = this.i;
                c66 c66Var2 = v41Var3.a;
                if (c66Var2 == null) {
                    nk0 nk0VarA = v41.a(v41Var3);
                    nk0VarA.a = c66Var;
                    this.i = new v41(nk0VarA);
                } else {
                    if (c66Var.a != c66Var2.a) {
                        throw new AssertionError("Tickers (" + c66Var.a + " and " + c66Var2.a + ") don't match. Custom Ticker should only be used in tests!");
                    }
                    if (c66Var.b - c66Var2.b < 0) {
                        nk0 nk0VarA2 = v41.a(v41Var3);
                        nk0VarA2.a = c66Var;
                        this.i = new v41(nk0VarA2);
                    }
                }
            }
            Boolean bool = dx3Var.b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    v41 v41Var4 = this.i;
                    v41Var4.getClass();
                    nk0 nk0VarA3 = v41.a(v41Var4);
                    nk0VarA3.g = Boolean.TRUE;
                    v41Var = new v41(nk0VarA3);
                } else {
                    v41 v41Var5 = this.i;
                    v41Var5.getClass();
                    nk0 nk0VarA4 = v41.a(v41Var5);
                    nk0VarA4.g = Boolean.FALSE;
                    v41Var = new v41(nk0VarA4);
                }
                this.i = v41Var;
            }
            Integer num = dx3Var.c;
            if (num != null) {
                v41 v41Var6 = this.i;
                Integer num2 = v41Var6.h;
                if (num2 != null) {
                    int iMin = Math.min(num2.intValue(), dx3Var.c.intValue());
                    if (!(iMin >= 0)) {
                        throw new IllegalArgumentException(yv3.a("invalid maxsize %s", Integer.valueOf(iMin)));
                    }
                    nk0 nk0VarA5 = v41.a(v41Var6);
                    nk0VarA5.h = Integer.valueOf(iMin);
                    this.i = new v41(nk0VarA5);
                } else {
                    if (!(num.intValue() >= 0)) {
                        throw new IllegalArgumentException(yv3.a("invalid maxsize %s", num));
                    }
                    nk0 nk0VarA6 = v41.a(v41Var6);
                    nk0VarA6.h = num;
                    this.i = new v41(nk0VarA6);
                }
            }
            Integer num3 = dx3Var.d;
            if (num3 != null) {
                v41 v41Var7 = this.i;
                Integer num4 = v41Var7.i;
                if (num4 != null) {
                    int iMin2 = Math.min(num4.intValue(), dx3Var.d.intValue());
                    if (!(iMin2 >= 0)) {
                        throw new IllegalArgumentException(yv3.a("invalid maxsize %s", Integer.valueOf(iMin2)));
                    }
                    nk0 nk0VarA7 = v41.a(v41Var7);
                    nk0VarA7.i = Integer.valueOf(iMin2);
                    this.i = new v41(nk0VarA7);
                } else {
                    if (!(num3.intValue() >= 0)) {
                        throw new IllegalArgumentException(yv3.a("invalid maxsize %s", num3));
                    }
                    nk0 nk0VarA8 = v41.a(v41Var7);
                    nk0VarA8.i = num3;
                    this.i = new v41(nk0VarA8);
                }
            }
        }
        String str = this.i.d;
        if (str != null) {
            ic2Var = (ic2) this.p.a.get(str);
            if (ic2Var == null) {
                this.j = nr3.a;
                this.c.execute(new yn0(this, p30Var, str));
                return;
            }
        } else {
            ic2Var = k22.a;
        }
        ic2 ic2Var2 = ic2Var;
        hw1 hw1Var = this.o;
        jg1Var.a(hi2.h);
        hm0 hm0Var = hi2.d;
        jg1Var.a(hm0Var);
        if (ic2Var2 != k22.a) {
            jg1Var.b(hm0Var, ic2Var2.a());
        }
        hm0 hm0Var2 = hi2.e;
        jg1Var.a(hm0Var2);
        byte[] bArr = hw1Var.b;
        if (bArr.length != 0) {
            jg1Var.b(hm0Var2, bArr);
        }
        jg1Var.a(hi2.f);
        jg1Var.a(hi2.g);
        c66 c66Var3 = this.i.a;
        this.f.getClass();
        c66 c66Var4 = c66Var3 == null ? null : c66Var3;
        if (c66Var4 != null) {
            this.f.getClass();
            z = c66Var4.equals(null);
        }
        cy0 cy0Var = new cy0(this, c66Var4, z);
        this.g = cy0Var;
        if (c66Var4 == null || cy0Var.c > 0) {
            h31 h31Var = this.m;
            rp3 rp3Var = this.a;
            v41 v41Var8 = this.i;
            jk0 jk0Var = null;
            x42 x42Var = this.f;
            if (h31Var.b.Z) {
                dx3 dx3Var2 = (dx3) v41Var8.c(bv0Var);
                li liVar = dx3Var2 == null ? null : dx3Var2.e;
                if (dx3Var2 != null) {
                    jk0Var = dx3Var2.f;
                }
                mt0Var = new mt0(h31Var, rp3Var, jg1Var, v41Var8, liVar, jk0Var, x42Var);
            } else {
                d24[] d24VarArrG = hi2.g(v41Var8, 0, false);
                x42 x42VarA = x42Var.a();
                try {
                    mt0Var = h31Var.b.G.c(rp3Var, jg1Var, v41Var8, d24VarArrG);
                    x42Var.b(x42VarA);
                } catch (Throwable th) {
                    x42Var.b(x42VarA);
                    throw th;
                }
            }
            this.j = mt0Var;
        } else {
            d24[] d24VarArrG2 = hi2.g(this.i, 0, false);
            String str2 = z ? "Context" : "CallOptions";
            Long l2 = (Long) this.i.c(d24.a);
            double d = this.g.c;
            double d2 = r;
            this.j = new d91(lg2.h.e(String.format("ClientCall started after %s deadline was exceeded %.9f seconds ago. Name resolution delay %.9f seconds.", str2, Double.valueOf(d / d2), Double.valueOf(l2 == null ? 0.0d : l2.longValue() / d2))), ug3.PROCESSED, d24VarArrG2);
        }
        if (this.d) {
            this.j.a();
        }
        this.i.getClass();
        Integer num5 = this.i.h;
        if (num5 != null) {
            this.j.b(num5.intValue());
        }
        Integer num6 = this.i.i;
        if (num6 != null) {
            this.j.a(num6.intValue());
        }
        if (c66Var4 != null) {
            this.j.j(c66Var4);
        }
        this.j.f(ic2Var2);
        this.j.i(this.o);
        bp1 bp1Var = this.e;
        bp1Var.b.a();
        bp1Var.a.getClass();
        TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        this.j.g(new bc2(this, p30Var));
        cy0 cy0Var2 = this.g;
        if (cy0Var2.e) {
            return;
        }
        if (cy0Var2.b && !cy0Var2.a && (scheduledExecutorService = cy0Var2.f.n) != null) {
            cy0Var2.d = scheduledExecutorService.schedule(new gx5(cy0Var2), cy0Var2.c, TimeUnit.NANOSECONDS);
        }
        x42 x42Var2 = cy0Var2.f.f;
        wc0 wc0Var = wc0.INSTANCE;
        x42Var2.getClass();
        Logger logger = x42.a;
        if (wc0Var == null) {
            throw new NullPointerException("executor");
        }
        if (cy0Var2.e) {
            cy0Var2.b();
        }
    }

    public final void g(Object obj) {
        gt0.f("Not started", this.j != null);
        gt0.f("call was cancelled", !this.k);
        gt0.f("call was half-closed", !this.l);
        try {
            n63 n63Var = this.j;
            if (n63Var instanceof mt0) {
                ((mt0) n63Var).o(obj);
            } else {
                n63Var.e(this.a.d.a(obj));
            }
            if (this.h) {
                return;
            }
            this.j.flush();
        } catch (Error e) {
            this.j.d(lg2.f.e("Client sendMessage() failed with Error"));
            throw e;
        } catch (RuntimeException e2) {
            this.j.d(lg2.f.b(e2).e("Failed to stream message"));
        }
    }

    public final void h(String str, Throwable th) {
        if (str == null && th == null) {
            th = new CancellationException("Cancelled without a message or cause");
            q.log(Level.WARNING, "Cancelling without a message or cause is suboptimal", th);
        }
        if (this.k) {
            return;
        }
        this.k = true;
        try {
            if (this.j != null) {
                lg2 lg2Var = lg2.f;
                lg2 lg2VarE = str != null ? lg2Var.e(str) : lg2Var.e("Call cancelled without message");
                if (th != null) {
                    lg2VarE = lg2VarE.b(th);
                }
                this.j.d(lg2VarE);
            }
        } finally {
            cy0 cy0Var = this.g;
            if (cy0Var != null) {
                cy0Var.b();
            }
        }
    }

    public final String toString() {
        return new lx0(em2.class.getSimpleName()).a(this.a, "method").toString();
    }
}
