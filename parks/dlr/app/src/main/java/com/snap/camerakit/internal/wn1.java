package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wn1 extends m35 implements dx0 {
    public static final Logger e0 = Logger.getLogger(wn1.class.getName());
    public static final lg2 f0;
    public static final lg2 g0;
    public static final dk4 h0;
    public static final in5 i0;
    public static final eo j0;
    public static final bj0 k0;
    public tm3 A;
    public boolean B;
    public final HashSet C;
    public LinkedHashSet D;
    public final Object E;
    public final HashSet F;
    public final cp5 G;
    public final qd1 H;
    public final AtomicBoolean I;
    public boolean J;
    public volatile boolean K;
    public final CountDownLatch L;
    public final h76 M;
    public final bp1 N;
    public final kh5 O;
    public final fb4 P;
    public final lh Q;
    public final lo R;
    public cz S;
    public dk4 T;
    public boolean U;
    public final boolean V;
    public final tx0 W;
    public final long X;
    public final long Y;
    public final boolean Z;
    public final w61 a;
    public final iw5 a0;
    public final String b;
    public final lh2 b0;
    public final String c;
    public final h31 c0;
    public final URI d;
    public final uq5 d0;
    public final td0 e;
    public final wb6 f;
    public final pm1 g;
    public final na0 h;
    public final i90 i;
    public final Executor j;
    public final vi1 k;
    public final r72 l;
    public final r72 m;
    public final y31 n;
    public final hj4 o;
    public final hw1 p;
    public final j0 q;
    public final zg2 r;
    public final long s;
    public final gg4 t;
    public final rc2 u;
    public final m53 v;
    public final ArrayList w;
    public final String x;
    public q11 y;
    public boolean z;

    static {
        lg2 lg2Var = lg2.o;
        lg2Var.e("Channel shutdownNow invoked");
        f0 = lg2Var.e("Channel shutdown invoked");
        g0 = lg2Var.e("Subchannel shutdown invoked");
        h0 = new dk4(null, new HashMap(), new HashMap(), null, null, null);
        i0 = new in5();
        j0 = new eo();
        k0 = new bj0();
    }

    public wn1(ux1 ux1Var, ow owVar, URI uri, td0 td0Var, rc2 rc2Var, gk1 gk1Var, de1 de1Var, ArrayList arrayList) {
        int i;
        y31 y31Var = y31.a;
        hj4 hj4Var = new hj4(new uy(this));
        this.o = hj4Var;
        this.t = new gg4();
        this.C = new HashSet(16, 0.75f);
        this.E = new Object();
        this.F = new HashSet(1, 0.75f);
        this.H = new qd1(this);
        this.I = new AtomicBoolean(false);
        this.L = new CountDownLatch(1);
        this.S = cz.NO_RESOLUTION;
        this.T = h0;
        this.U = false;
        this.W = new tx0();
        this.a0 = c66.d;
        ox1 ox1Var = new ox1(this);
        this.b0 = new lh2(this);
        this.c0 = new h31(this);
        String str = (String) gt0.a(ux1Var.f, "target");
        this.b = str;
        w61 w61Var = new w61("Channel", str, w61.d.incrementAndGet());
        this.a = w61Var;
        this.n = y31Var;
        vi1 vi1Var = (vi1) gt0.a(ux1Var.a, "executorPool");
        this.k = vi1Var;
        Executor executor = (Executor) gt0.a((Executor) vi1Var.a(), "executor");
        this.j = executor;
        r72 r72Var = new r72((vi1) gt0.a(ux1Var.b, "offloadExecutorPool"));
        this.m = r72Var;
        this.h = new na0(owVar, r72Var);
        i90 i90Var = new i90(owVar.e());
        this.i = i90Var;
        kh5 kh5Var = new kh5(w61Var, TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis()), t74.a("Channel for '", str, "'"));
        this.O = kh5Var;
        fb4 fb4Var = new fb4(kh5Var, y31Var);
        this.P = fb4Var;
        ci2 ci2Var = hi2.m;
        boolean z = ux1Var.q;
        this.Z = z;
        pm1 pm1Var = new pm1(ux1Var.i);
        this.g = pm1Var;
        this.d = uri;
        this.e = td0Var;
        hr3 hr3Var = new hr3(z, ux1Var.m, ux1Var.n, pm1Var);
        String str2 = ux1Var.h;
        this.c = str2;
        w60 w60Var = ux1Var.z.a;
        w60Var.getClass();
        int i2 = gv5.b[w60Var.g.ordinal()];
        if (i2 == 1) {
            i = 80;
        } else {
            if (i2 != 2) {
                throw new AssertionError(w60Var.g + " not handled");
            }
            i = n36.KIT_APP_APPLICATION_CLOSE_FIELD_NUMBER;
        }
        Integer numValueOf = Integer.valueOf(i);
        ci2Var.getClass();
        wb6 wb6Var = new wb6(numValueOf, ci2Var, hj4Var, hr3Var, i90Var, fb4Var, r72Var, str2);
        this.f = wb6Var;
        this.y = h(uri, str2, td0Var, wb6Var);
        this.l = new r72(gk1Var);
        cp5 cp5Var = new cp5(executor, hj4Var);
        this.G = cp5Var;
        cp5Var.a(ox1Var);
        this.u = rc2Var;
        boolean z2 = ux1Var.s;
        this.V = z2;
        lo loVar = new lo(this, this.y.a());
        this.R = loVar;
        this.v = iy4.a(loVar, arrayList);
        this.w = new ArrayList(ux1Var.e);
        this.r = (zg2) gt0.a(de1Var, "stopwatchSupplier");
        long j = ux1Var.l;
        if (j == -1) {
            this.s = j;
        } else {
            if (!(j >= ux1.C)) {
                throw new IllegalArgumentException(yv3.a("invalid idleTimeoutMillis %s", Long.valueOf(j)));
            }
            this.s = j;
        }
        this.d0 = new uq5(new xr2(this), hj4Var, owVar.e(), new si4());
        this.p = (hw1) gt0.a(ux1Var.j, "decompressorRegistry");
        this.q = (j0) gt0.a(ux1Var.k, "compressorRegistry");
        this.x = ux1Var.g;
        this.Y = ux1Var.o;
        this.X = ux1Var.p;
        this.M = new h76();
        this.N = new bp1();
        lh lhVar = ux1Var.r;
        lhVar.getClass();
        this.Q = lhVar;
        dx0 dx0Var = (dx0) lhVar.a.put(Long.valueOf(a().c), this);
        if (!lh.f && dx0Var != null) {
            throw new AssertionError();
        }
        if (!z2) {
            this.U = true;
        }
        synchronized (pa4.class) {
            if (pa4.a == null) {
                pa4.a = new pa4();
            }
        }
    }

    public static q11 h(URI uri, String str, td0 td0Var, wb6 wb6Var) {
        wb6 wb6Var2;
        cx0 cx0Var;
        ((v61) td0Var).getClass();
        if ("dns".equals(uri.getScheme())) {
            String str2 = (String) gt0.a(uri.getPath(), "targetPath");
            if (!str2.startsWith(Constants.SEPARATOR)) {
                throw new IllegalArgumentException(yv3.a("the path component (%s) of the target (%s) must start with '/'", str2, uri));
            }
            String strSubstring = str2.substring(1);
            uri.getAuthority();
            wb6Var2 = wb6Var;
            cx0Var = new cx0(strSubstring, wb6Var2, hi2.p, new si4(), v61.a);
        } else {
            wb6Var2 = wb6Var;
            cx0Var = null;
        }
        if (cx0Var == null) {
            throw new IllegalArgumentException("cannot create a NameResolver for " + uri);
        }
        rc2 rc2Var = new rc2();
        i90 i90Var = wb6Var2.e;
        if (i90Var == null) {
            throw new IllegalStateException("ScheduledExecutorService not set in Builder");
        }
        hj4 hj4Var = wb6Var2.c;
        ay0 ay0Var = new ay0(cx0Var, new va3(rc2Var, i90Var, hj4Var), hj4Var);
        return str == null ? ay0Var : new b90(ay0Var, str);
    }

    public static void i(wn1 wn1Var) throws IOException {
        if (!wn1Var.K && wn1Var.I.get() && wn1Var.C.isEmpty() && wn1Var.F.isEmpty()) {
            wn1Var.P.a(uf3.INFO, "Terminated");
            lh.a(wn1Var.Q.a, wn1Var);
            wn1Var.k.a(wn1Var.j);
            r72 r72Var = wn1Var.l;
            synchronized (r72Var) {
                Executor executor = r72Var.b;
                if (executor != null) {
                    r72Var.a.a(executor);
                    r72Var.b = null;
                }
            }
            wn1Var.m.a();
            wn1Var.h.a.close();
            wn1Var.K = true;
            wn1Var.L.countDown();
        }
    }

    @Override // com.snap.camerakit.internal.dx0
    public final w61 a() {
        return this.a;
    }

    @Override // com.snap.camerakit.internal.m53
    public final nd0 e(rp3 rp3Var, v41 v41Var) {
        return this.v.e(rp3Var, v41Var);
    }

    @Override // com.snap.camerakit.internal.m53
    public final String f() {
        return this.v.f();
    }

    @Override // com.snap.camerakit.internal.m35
    public final m35 g() {
        this.P.a(uf3.DEBUG, "shutdown() called");
        if (!this.I.compareAndSet(false, true)) {
            return this;
        }
        hj4 hj4Var = this.o;
        hj4Var.b.add((Runnable) gt0.a(new xd(this), "runnable is null"));
        hj4Var.a();
        lo loVar = this.R;
        hj4 hj4Var2 = loVar.d.o;
        hj4Var2.b.add((Runnable) gt0.a(new u35(loVar), "runnable is null"));
        hj4Var2.a();
        hj4 hj4Var3 = this.o;
        hj4Var3.b.add((Runnable) gt0.a(new nx5(this), "runnable is null"));
        hj4Var3.a();
        return this;
    }

    public final void j(boolean z) {
        this.o.c();
        if (z) {
            gt0.f("nameResolver is not started", this.z);
            gt0.f("lbHelper is null", this.A != null);
        }
        q11 q11Var = this.y;
        if (q11Var != null) {
            q11Var.d();
            this.z = false;
            if (z) {
                this.y = h(this.d, this.c, this.e, this.f);
            } else {
                this.y = null;
            }
        }
        tm3 tm3Var = this.A;
        if (tm3Var != null) {
            d80 d80Var = tm3Var.a;
            d80Var.b.d();
            d80Var.b = null;
            this.A = null;
        }
    }

    public final void k() {
        this.o.c();
        if (this.I.get() || this.B) {
            return;
        }
        if (this.b0.a.isEmpty()) {
            l();
        } else {
            this.d0.f = false;
        }
        if (this.A != null) {
            return;
        }
        this.P.a(uf3.INFO, "Exiting idle mode");
        tm3 tm3Var = new tm3(this);
        pm1 pm1Var = this.g;
        pm1Var.getClass();
        tm3Var.a = new d80(pm1Var, tm3Var);
        this.A = tm3Var;
        this.t.a(bt3.CONNECTING);
        this.y.b(new wj4(this, tm3Var, this.y));
        this.z = true;
    }

    public final void l() {
        long j = this.s;
        if (j == -1) {
            return;
        }
        uq5 uq5Var = this.d0;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        uq5Var.getClass();
        long nanos = timeUnit.toNanos(j);
        si4 si4Var = uq5Var.d;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long jConvert = timeUnit2.convert(si4Var.a(), timeUnit2) + nanos;
        uq5Var.f = true;
        if (jConvert - uq5Var.e < 0 || uq5Var.g == null) {
            ScheduledFuture scheduledFuture = uq5Var.g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            uq5Var.g = uq5Var.a.schedule(new wg5(uq5Var), nanos, timeUnit2);
        }
        uq5Var.e = jConvert;
    }

    public final String toString() {
        return new lx0(wn1.class.getSimpleName()).a(String.valueOf(this.a.c), "logId").a(this.b, "target").toString();
    }
}
