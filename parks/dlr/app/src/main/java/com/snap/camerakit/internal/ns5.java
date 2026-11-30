package com.snap.camerakit.internal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.WebViewLifecycleInfoProvider;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.CancelType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class ns5 implements Handler.Callback, mp1, g35 {
    public boolean A;
    public boolean B;
    public boolean C;
    public int D;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public ri5 J;
    public long K;
    public int L;
    public boolean M;
    public mi1 N;
    public final k80[] a;
    public final Set b;
    public final k80[] c;
    public final ve5 d;
    public final so5 e;
    public final x0 f;
    public final rs4 g;
    public final c76 h;
    public final HandlerThread i;
    public final Looper j;
    public final di2 k;
    public final dy1 l;
    public final long m;
    public final o83 n;
    public final ArrayList o;
    public final dn5 p;
    public final ry4 q;
    public final t33 r;
    public final aa2 s;
    public final c46 t;
    public final long u;
    public in2 v;
    public j13 w;
    public so4 x;
    public boolean y;
    public boolean E = false;
    public boolean z = false;

    public ns5(k80[] k80VarArr, ve5 ve5Var, so5 so5Var, x0 x0Var, rs4 rs4Var, int i, rf4 rf4Var, in2 in2Var, c46 c46Var, long j, Looper looper, dn5 dn5Var, ry4 ry4Var) {
        this.q = ry4Var;
        this.a = k80VarArr;
        this.d = ve5Var;
        this.e = so5Var;
        this.f = x0Var;
        this.g = rs4Var;
        this.D = i;
        this.v = in2Var;
        this.t = c46Var;
        this.u = j;
        this.p = dn5Var;
        this.m = x0Var.h;
        fo1 fo1Var = ps2.a;
        i6 i6Var = j13.t;
        ct2 ct2Var = ct2.d;
        mk2 mk2Var = u43.b;
        j13 j13Var = new j13(fo1Var, i6Var, -9223372036854775807L, 0L, 1, null, false, ct2Var, so5Var, if5.e, i6Var, false, 0, hb3.d, 0L, 0L, 0L, false, false);
        this.w = j13Var;
        this.x = new so4(j13Var);
        this.c = new k80[k80VarArr.length];
        for (int i2 = 0; i2 < k80VarArr.length; i2++) {
            k80 k80Var = k80VarArr[i2];
            k80Var.d = i2;
            this.c[i2] = k80Var;
        }
        this.n = new o83(this, dn5Var);
        this.o = new ArrayList();
        this.b = ek5.b();
        this.k = new di2();
        this.l = new dy1();
        ve5Var.a = rs4Var;
        this.M = true;
        Handler handler = new Handler(looper);
        this.r = new t33(handler, rf4Var);
        this.s = new aa2(this, rf4Var, handler);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.i = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.j = looper2;
        this.h = dn5Var.a(looper2, this);
    }

    public static boolean N(k80 k80Var) {
        return k80Var.e != 0;
    }

    public static Pair g(ps2 ps2Var, ri5 ri5Var, boolean z, int i, boolean z2, di2 di2Var, dy1 dy1Var) {
        ps2 ps2Var2;
        Object objI;
        ps2 ps2Var3 = ri5Var.a;
        if (ps2Var.o()) {
            return null;
        }
        if (ps2Var3.o()) {
            ps2Var2 = ps2Var3;
            ps2Var2 = ps2Var;
        }
        try {
            ps2Var2 = ps2Var3;
            Pair pairF = ps2Var2.f(di2Var, dy1Var, ri5Var.b, ri5Var.c);
            ps2 ps2Var4 = ps2Var2;
            if (ps2Var.equals(ps2Var4)) {
                return pairF;
            }
            if (ps2Var.d(pairF.first) != -1) {
                return (ps2Var4.i(pairF.first, dy1Var).f && ps2Var4.j(dy1Var.c, di2Var, 0L).m == ps2Var4.d(pairF.first)) ? ps2Var.f(di2Var, dy1Var, ps2Var.i(pairF.first, dy1Var).c, ri5Var.c) : pairF;
            }
            if (z && (objI = i(di2Var, dy1Var, i, z2, pairF.first, ps2Var4, ps2Var)) != null) {
                return ps2Var.f(di2Var, dy1Var, ps2Var.i(objI, dy1Var).c, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    public static Object i(di2 di2Var, dy1 dy1Var, int i, boolean z, Object obj, ps2 ps2Var, ps2 ps2Var2) {
        int iD = ps2Var.d(obj);
        int iA = ps2Var.a();
        int i2 = 0;
        int iC = iD;
        int iD2 = -1;
        while (i2 < iA && iD2 == -1) {
            di2 di2Var2 = di2Var;
            dy1 dy1Var2 = dy1Var;
            int i3 = i;
            boolean z2 = z;
            ps2 ps2Var3 = ps2Var;
            iC = ps2Var3.c(iC, dy1Var2, di2Var2, i3, z2);
            if (iC == -1) {
                break;
            }
            iD2 = ps2Var2.d(ps2Var3.k(iC));
            i2++;
            ps2Var = ps2Var3;
            dy1Var = dy1Var2;
            di2Var = di2Var2;
            i = i3;
            z = z2;
        }
        if (iD2 == -1) {
            return null;
        }
        return ps2Var2.k(iD2);
    }

    public static void y(cn5 cn5Var) {
        synchronized (cn5Var) {
        }
        try {
            cn5Var.a.a(cn5Var.d, cn5Var.e);
        } finally {
            cn5Var.c(true);
        }
    }

    public final void A(IOException iOException, int i) {
        mi1 mi1Var = new mi1(0, iOException, i);
        m92 m92Var = this.r.h;
        if (m92Var != null) {
            i6 i6Var = m92Var.f.a;
            String message = mi1Var.getMessage();
            int i2 = up3.a;
            mi1Var = new mi1(message, mi1Var.getCause(), mi1Var.a, mi1Var.c, mi1Var.d, mi1Var.e, mi1Var.f, mi1Var.g, i6Var, mi1Var.b, mi1Var.i);
        }
        LogInstrumentation.e("ExoPlayerImplInternal", bn5.a("Playback error", mi1Var));
        E(false, false);
        this.w = this.w.d(mi1Var);
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    public final void B(boolean z) {
        long j;
        m92 m92Var = this.r.j;
        i6 i6Var = m92Var == null ? this.w.b : m92Var.f.a;
        boolean zEquals = this.w.k.equals(i6Var);
        if (!zEquals) {
            this.w = this.w.b(i6Var);
        }
        j13 j13Var = this.w;
        if (m92Var == null) {
            j = j13Var.s;
        } else if (m92Var.d) {
            long jC = m92Var.e ? m92Var.a.c() : Long.MIN_VALUE;
            j = jC == Long.MIN_VALUE ? m92Var.f.e : jC;
        } else {
            j = m92Var.f.b;
        }
        j13Var.q = j;
        j13 j13Var2 = this.w;
        j13Var2.r = b(j13Var2.q);
        if ((!zEquals || z) && m92Var != null && m92Var.d) {
            z(m92Var.n);
        }
    }

    public final void C(boolean z, int i, boolean z2, int i2) {
        this.x.a(z2 ? 1 : 0);
        so4 so4Var = this.x;
        so4Var.a = true;
        so4Var.f = true;
        so4Var.g = i2;
        j13 j13Var = this.w;
        this.w = new j13(j13Var.a, j13Var.b, j13Var.c, j13Var.d, j13Var.e, j13Var.f, j13Var.g, j13Var.h, j13Var.i, j13Var.j, j13Var.k, z, i, j13Var.n, j13Var.q, j13Var.r, j13Var.s, j13Var.o, j13Var.p);
        this.B = false;
        for (m92 m92Var = this.r.h; m92Var != null; m92Var = m92Var.l) {
            for (ji0 ji0Var : m92Var.n.c) {
            }
        }
        if (!e0()) {
            f0();
            h0();
            return;
        }
        int i3 = this.w.e;
        if (i3 != 3) {
            if (i3 == 2) {
                this.h.a.sendEmptyMessage(2);
                return;
            }
            return;
        }
        this.B = false;
        o83 o83Var = this.n;
        o83Var.f = true;
        xc xcVar = o83Var.a;
        if (!xcVar.b) {
            xcVar.a.getClass();
            xcVar.d = SystemClock.elapsedRealtime();
            xcVar.b = true;
        }
        for (k80 k80Var : this.a) {
            if (N(k80Var)) {
                if (k80Var.e != 1) {
                    throw new IllegalStateException();
                }
                k80Var.e = 2;
                k80Var.r();
            }
        }
        this.h.a.sendEmptyMessage(2);
    }

    public final void D(boolean z, AtomicBoolean atomicBoolean) {
        if (this.F != z) {
            this.F = z;
            if (!z) {
                for (k80 k80Var : this.a) {
                    if (!N(k80Var) && this.b.remove(k80Var)) {
                        if (k80Var.e != 0) {
                            throw new IllegalStateException();
                        }
                        sr4 sr4Var = k80Var.b;
                        sr4Var.a = null;
                        sr4Var.b = null;
                        k80Var.q();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void E(boolean z, boolean z2) {
        F(z || !this.F, false, true, false);
        this.x.a(z2 ? 1 : 0);
        this.f.b(true);
        J(1);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d8 A[PHI: r4 r5 r7
  0x00d8: PHI (r4v4 com.snap.camerakit.internal.i6) = (r4v3 com.snap.camerakit.internal.i6), (r4v13 com.snap.camerakit.internal.i6) binds: [B:37:0x00ad, B:39:0x00d2] A[DONT_GENERATE, DONT_INLINE]
  0x00d8: PHI (r5v2 long) = (r5v1 long), (r5v7 long) binds: [B:37:0x00ad, B:39:0x00d2] A[DONT_GENERATE, DONT_INLINE]
  0x00d8: PHI (r7v3 long) = (r7v2 long), (r7v5 long) binds: [B:37:0x00ad, B:39:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    public final void F(boolean z, boolean z2, boolean z3, boolean z4) {
        long j;
        boolean z5;
        List list;
        this.h.a.removeMessages(2);
        this.N = null;
        this.B = false;
        o83 o83Var = this.n;
        o83Var.f = false;
        xc xcVar = o83Var.a;
        if (xcVar.b) {
            xcVar.b(xcVar.b());
            xcVar.b = false;
        }
        this.K = 1000000000000L;
        for (k80 k80Var : this.a) {
            try {
                n(k80Var);
            } catch (mi1 | RuntimeException e) {
                LogInstrumentation.e("ExoPlayerImplInternal", bn5.a("Disable failed.", e));
            }
        }
        if (z) {
            for (k80 k80Var2 : this.a) {
                if (this.b.remove(k80Var2)) {
                    try {
                        if (k80Var2.e != 0) {
                            throw new IllegalStateException();
                        }
                        sr4 sr4Var = k80Var2.b;
                        sr4Var.a = null;
                        sr4Var.b = null;
                        k80Var2.q();
                    } catch (RuntimeException e2) {
                        LogInstrumentation.e("ExoPlayerImplInternal", bn5.a("Reset failed.", e2));
                    }
                }
            }
        }
        this.I = 0;
        j13 j13Var = this.w;
        i6 i6Var = j13Var.b;
        long jLongValue = j13Var.s;
        if (this.w.b.a()) {
            j = this.w.c;
        } else {
            j13 j13Var2 = this.w;
            dy1 dy1Var = this.l;
            i6 i6Var2 = j13Var2.b;
            ps2 ps2Var = j13Var2.a;
            if (ps2Var.o() || ps2Var.i(i6Var2.a, dy1Var).f) {
                j = this.w.c;
            } else {
                j = this.w.s;
            }
        }
        if (z2) {
            this.J = null;
            Pair pairF = f(this.w.a);
            i6Var = (i6) pairF.first;
            jLongValue = ((Long) pairF.second).longValue();
            j = -9223372036854775807L;
            if (i6Var.equals(this.w.b)) {
                z5 = false;
            } else {
                z5 = true;
            }
        } else {
            z5 = false;
        }
        long j2 = jLongValue;
        i6 i6Var3 = i6Var;
        this.r.m();
        this.C = false;
        j13 j13Var3 = this.w;
        ps2 ps2Var2 = j13Var3.a;
        int i = j13Var3.e;
        mi1 mi1Var = z4 ? null : j13Var3.f;
        ct2 ct2Var = z5 ? ct2.d : j13Var3.h;
        so5 so5Var = z5 ? this.e : j13Var3.i;
        if (z5) {
            mk2 mk2Var = u43.b;
            list = if5.e;
        } else {
            list = j13Var3.j;
        }
        this.w = new j13(ps2Var2, i6Var3, j, j2, i, mi1Var, false, ct2Var, so5Var, list, i6Var3, j13Var3.l, j13Var3.m, j13Var3.n, j2, 0L, j2, this.H, false);
        if (z3) {
            aa2 aa2Var = this.s;
            for (yp1 yp1Var : aa2Var.g.values()) {
                try {
                    yp1Var.a.k(yp1Var.b);
                } catch (RuntimeException e3) {
                    LogInstrumentation.e("MediaSourceList", bn5.a("Failed to release child source.", e3));
                }
                yp1Var.a.d(yp1Var.c);
                yp1Var.a.g(yp1Var.c);
            }
            aa2Var.g.clear();
            aa2Var.h.clear();
            aa2Var.j = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    public final void G(boolean[] zArr) throws mi1 {
        int i;
        se1 se1Var;
        m92 m92Var = this.r.i;
        so5 so5Var = m92Var.n;
        for (int i2 = 0; i2 < this.a.length; i2++) {
            if (!so5Var.a(i2) && this.b.remove(this.a[i2])) {
                k80 k80Var = this.a[i2];
                if (k80Var.e != 0) {
                    throw new IllegalStateException();
                }
                sr4 sr4Var = k80Var.b;
                sr4Var.a = null;
                sr4Var.b = null;
                k80Var.q();
            }
        }
        int i3 = 0;
        while (i3 < this.a.length) {
            if (so5Var.a(i3)) {
                boolean z = zArr[i3];
                k80 k80Var2 = this.a[i3];
                if (N(k80Var2)) {
                    i = i3;
                } else {
                    t33 t33Var = this.r;
                    m92 m92Var2 = t33Var.i;
                    boolean z2 = m92Var2 == t33Var.h;
                    so5 so5Var2 = m92Var2.n;
                    km4 km4Var = so5Var2.b[i3];
                    ji0 ji0Var = so5Var2.c[i3];
                    int length = ji0Var != null ? ji0Var.c.length : 0;
                    th4[] th4VarArr = new th4[length];
                    for (int i4 = 0; i4 < length; i4++) {
                        th4VarArr[i4] = ji0Var.d[i4];
                    }
                    boolean z3 = e0() && this.w.e == 3;
                    boolean z4 = !z && z3;
                    this.I++;
                    this.b.add(k80Var2);
                    tg3 tg3Var = m92Var2.c[i3];
                    i = i3;
                    long j = this.K;
                    boolean z5 = z2;
                    long j2 = m92Var2.f.b;
                    long j3 = m92Var2.o;
                    long j4 = j2 + j3;
                    if (k80Var2.e != 0) {
                        throw new IllegalStateException();
                    }
                    k80Var2.c = km4Var;
                    k80Var2.e = 1;
                    k80Var2.h(z5);
                    k80Var2.i(th4VarArr, tg3Var, j4, j3);
                    k80Var2.g(j, z4);
                    k80Var2.a(11, new g24(this));
                    o83 o83Var = this.n;
                    o83Var.getClass();
                    se1 se1VarJ = k80Var2.j();
                    if (se1VarJ != null && se1VarJ != (se1Var = o83Var.d)) {
                        if (se1Var != null) {
                            throw new mi1(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
                        }
                        o83Var.d = se1VarJ;
                        o83Var.c = k80Var2;
                        ((e33) se1VarJ).m(o83Var.a.e);
                    }
                    if (!z3) {
                        continue;
                    } else {
                        if (k80Var2.e != 1) {
                            throw new IllegalStateException();
                        }
                        k80Var2.e = 2;
                        k80Var2.r();
                    }
                }
            } else {
                i = i3;
            }
            i3 = i + 1;
        }
        m92Var.g = true;
    }

    public final boolean H(ps2 ps2Var, i6 i6Var) {
        if (!i6Var.a() && !ps2Var.o()) {
            ps2Var.j(ps2Var.i(i6Var.a, this.l).c, this.k, 0L);
            if (this.k.b()) {
                di2 di2Var = this.k;
                if (di2Var.g && di2Var.d != -9223372036854775807L) {
                    return true;
                }
            }
        }
        return false;
    }

    public final long I() {
        m92 m92Var = this.r.i;
        if (m92Var == null) {
            return 0L;
        }
        long jMax = m92Var.o;
        if (!m92Var.d) {
            return jMax;
        }
        int i = 0;
        while (true) {
            k80[] k80VarArr = this.a;
            if (i >= k80VarArr.length) {
                return jMax;
            }
            if (N(k80VarArr[i])) {
                k80 k80Var = this.a[i];
                if (k80Var.f != m92Var.c[i]) {
                    continue;
                } else {
                    long j = k80Var.i;
                    if (j == Long.MIN_VALUE) {
                        return Long.MIN_VALUE;
                    }
                    jMax = Math.max(j, jMax);
                }
            }
            i++;
        }
    }

    public final void J(int i) {
        j13 j13Var = this.w;
        if (j13Var.e != i) {
            this.w = j13Var.a(i);
        }
    }

    public final void K(long j) {
        m92 m92Var = this.r.h;
        long j2 = j + (m92Var == null ? 1000000000000L : m92Var.o);
        this.K = j2;
        this.n.a.b(j2);
        for (k80 k80Var : this.a) {
            if (N(k80Var)) {
                long j3 = this.K;
                k80Var.j = false;
                k80Var.i = j3;
                k80Var.g(j3, false);
            }
        }
        for (m92 m92Var2 = this.r.h; m92Var2 != null; m92Var2 = m92Var2.l) {
            for (ji0 ji0Var : m92Var2.n.c) {
            }
        }
    }

    public final void L(cn5 cn5Var) {
        try {
            y(cn5Var);
        } catch (mi1 e) {
            LogInstrumentation.e("ExoPlayerImplInternal", bn5.a("Unexpected error delivering message on external thread.", e));
            throw new RuntimeException(e);
        }
    }

    public final void M(boolean z) throws mi1 {
        i6 i6Var = this.r.h.f.a;
        long jC = c(i6Var, this.w.s, true, false);
        if (jC != this.w.s) {
            j13 j13Var = this.w;
            this.w = h(i6Var, jC, j13Var.c, j13Var.d, z, 5);
        }
    }

    public final /* synthetic */ Boolean O() {
        return Boolean.valueOf(this.y);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    public final void P(kz1 kz1Var) {
        ?? r1;
        m92 m92Var = this.r.j;
        if (m92Var == null || (r1 = m92Var.a) != kz1Var) {
            return;
        }
        long j = this.K;
        if (m92Var.l != null) {
            throw new IllegalStateException();
        }
        if (m92Var.d) {
            r1.f(j - m92Var.o);
        }
        S();
    }

    public final void Q(cn5 cn5Var) {
        if (cn5Var.f != this.j) {
            this.h.b(15, cn5Var).b();
            return;
        }
        y(cn5Var);
        int i = this.w.e;
        if (i == 3 || i == 2) {
            this.h.a.sendEmptyMessage(2);
        }
    }

    public final void R(boolean z) {
        if (z == this.H) {
            return;
        }
        this.H = z;
        j13 j13Var = this.w;
        int i = j13Var.e;
        if (z || i == 4 || i == 1) {
            this.w = new j13(j13Var.a, j13Var.b, j13Var.c, j13Var.d, i, j13Var.f, j13Var.g, j13Var.h, j13Var.i, j13Var.j, j13Var.k, j13Var.l, j13Var.m, j13Var.n, j13Var.q, j13Var.r, j13Var.s, z, j13Var.p);
        } else {
            this.h.a.sendEmptyMessage(2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    public final void S() {
        int i;
        m92 m92Var = this.r.j;
        boolean z = false;
        if (m92Var != null) {
            if ((!m92Var.d ? 0L : m92Var.a.e()) != Long.MIN_VALUE) {
                m92 m92Var2 = this.r.j;
                long jB = b(m92Var2.d ? m92Var2.a.e() : 0L);
                m92 m92Var3 = this.r.h;
                x0 x0Var = this.f;
                float f = this.n.a().a;
                pa3 pa3Var = x0Var.a;
                synchronized (pa3Var) {
                    i = pa3Var.c * 65536;
                }
                boolean z2 = i >= x0Var.i;
                long jMin = x0Var.b;
                if (f > 1.0f) {
                    int i2 = up3.a;
                    if (f != 1.0f) {
                        jMin = Math.round(jMin * ((double) f));
                    }
                    jMin = Math.min(jMin, x0Var.c);
                }
                if (jB < Math.max(jMin, 500000L)) {
                    z = x0Var.g || !z2;
                    x0Var.j = z;
                    if (!z && jB < 500000) {
                        LogInstrumentation.w("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                    }
                } else if (jB >= x0Var.c || z2) {
                    x0Var.j = false;
                }
                z = x0Var.j;
            }
        }
        this.C = z;
        if (z) {
            m92 m92Var4 = this.r.j;
            long j = this.K;
            if (m92Var4.l != null) {
                throw new IllegalStateException();
            }
            m92Var4.a.c(j - m92Var4.o);
        }
        g0();
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    public final void T(kz1 kz1Var) throws mi1 {
        m92 m92Var = this.r.j;
        if (m92Var == null || m92Var.a != kz1Var) {
            return;
        }
        float f = this.n.a().a;
        ps2 ps2Var = this.w.a;
        m92Var.d = true;
        ct2 ct2VarB = m92Var.a.b();
        m92Var.m = ct2VarB;
        so5 so5VarA = m92Var.j.a(m92Var.i, ct2VarB, m92Var.f.a, ps2Var);
        for (ji0 ji0Var : so5VarA.c) {
        }
        vt2 vt2Var = m92Var.f;
        long jMax = vt2Var.b;
        long j = vt2Var.e;
        if (j != -9223372036854775807L && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jA = m92Var.a(so5VarA, jMax, false, new boolean[m92Var.i.length]);
        long j2 = m92Var.o;
        vt2 vt2Var2 = m92Var.f;
        long j3 = vt2Var2.b;
        m92Var.o = (j3 - jA) + j2;
        if (jA != j3) {
            vt2Var2 = new vt2(vt2Var2.a, jA, vt2Var2.c, vt2Var2.d, vt2Var2.e, vt2Var2.f, vt2Var2.g, vt2Var2.h, vt2Var2.i);
        }
        m92Var.f = vt2Var2;
        z(m92Var.n);
        if (m92Var == this.r.h) {
            K(m92Var.f.b);
            G(new boolean[this.a.length]);
            j13 j13Var = this.w;
            i6 i6Var = j13Var.b;
            long j4 = m92Var.f.b;
            this.w = h(i6Var, j4, j13Var.c, j4, false, 5);
        }
        S();
    }

    public final void U(final cn5 cn5Var) {
        Looper looper = cn5Var.f;
        if (looper.getThread().isAlive()) {
            this.p.getClass();
            new Handler(looper, null).post(new Runnable() { // from class: com.snap.camerakit.internal.ls5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.L(cn5Var);
                }
            });
        } else {
            LogInstrumentation.w("TAG", "Trying to send message on a dead thread.");
            cn5Var.c(false);
        }
    }

    public final void V(boolean z) throws mi1 {
        this.z = z;
        d0();
        if (this.A) {
            t33 t33Var = this.r;
            if (t33Var.i != t33Var.h) {
                M(true);
                B(false);
            }
        }
    }

    public final void W() throws Throwable {
        r(this.s.a(), true);
    }

    public final void X(boolean z) throws mi1 {
        this.E = z;
        t33 t33Var = this.r;
        ps2 ps2Var = this.w.a;
        t33Var.g = z;
        if (!t33Var.j(ps2Var)) {
            M(true);
        }
        B(false);
    }

    public final void Y() {
        this.x.a(1);
        throw null;
    }

    public final void Z() {
        this.x.a(1);
        F(false, false, false, true);
        this.f.b(false);
        J(this.w.a.o() ? 4 : 2);
        aa2 aa2Var = this.s;
        vs0 vs0Var = (vs0) this.g;
        vs0Var.getClass();
        if (aa2Var.j) {
            throw new IllegalStateException();
        }
        aa2Var.k = vs0Var;
        for (int i = 0; i < aa2Var.a.size(); i++) {
            xz1 xz1Var = (xz1) aa2Var.a.get(i);
            aa2Var.e(xz1Var);
            aa2Var.h.add(xz1Var);
        }
        aa2Var.j = true;
        this.h.a.sendEmptyMessage(2);
    }

    @Override // com.snap.camerakit.internal.mp1
    public final void a(kz1 kz1Var) {
        this.h.b(9, kz1Var).b();
    }

    public final synchronized boolean a0() {
        if (!this.y && this.i.isAlive()) {
            this.h.a.sendEmptyMessage(7);
            o(new zg2() { // from class: com.snap.camerakit.internal.ms5
                @Override // com.snap.camerakit.internal.zg2
                public final Object get() {
                    return this.a.O();
                }
            }, this.u);
            return this.y;
        }
        return true;
    }

    public final long b(long j) {
        m92 m92Var = this.r.j;
        if (m92Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.K - m92Var.o));
    }

    public final void b0() {
        F(true, false, true, false);
        this.f.b(true);
        J(1);
        this.i.quit();
        synchronized (this) {
            this.y = true;
            notifyAll();
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    public final long c(i6 i6Var, long j, boolean z, boolean z2) throws mi1 {
        t33 t33Var;
        long jA;
        long j2;
        f0();
        this.B = false;
        if (z2 || this.w.e == 3) {
            J(2);
        }
        m92 m92Var = this.r.h;
        m92 m92Var2 = m92Var;
        while (m92Var2 != null && !i6Var.equals(m92Var2.f.a)) {
            m92Var2 = m92Var2.l;
        }
        if (z || m92Var != m92Var2 || (m92Var2 != null && j + m92Var2.o < 0)) {
            for (k80 k80Var : this.a) {
                n(k80Var);
            }
            if (m92Var2 != null) {
                while (true) {
                    t33Var = this.r;
                    if (t33Var.h == m92Var2) {
                        break;
                    }
                    t33Var.c();
                }
                t33Var.i(m92Var2);
                m92Var2.o = 1000000000000L;
                G(new boolean[this.a.length]);
            }
        }
        if (m92Var2 != null) {
            this.r.i(m92Var2);
            if (m92Var2.d) {
                m92 m92Var3 = m92Var2;
                j2 = j;
                if (m92Var3.e) {
                    jA = m92Var3.a.a(j2);
                    m92Var3.a.b(jA - this.m);
                }
                K(jA);
                S();
            } else {
                vt2 vt2Var = m92Var2.f;
                if (j == vt2Var.b) {
                    j2 = j;
                } else {
                    j2 = j;
                    vt2Var = new vt2(vt2Var.a, j2, vt2Var.c, vt2Var.d, vt2Var.e, vt2Var.f, vt2Var.g, vt2Var.h, vt2Var.i);
                }
                m92Var2.f = vt2Var;
            }
            jA = j2;
            K(jA);
            S();
        } else {
            this.r.m();
            K(j);
            jA = j;
        }
        B(false);
        this.h.a.sendEmptyMessage(2);
        return jA;
    }

    public final void c0() throws mi1 {
        int i;
        float f = this.n.a().a;
        t33 t33Var = this.r;
        m92 m92Var = t33Var.h;
        m92 m92Var2 = t33Var.i;
        boolean z = true;
        for (m92 m92Var3 = m92Var; m92Var3 != null && m92Var3.d; m92Var3 = m92Var3.l) {
            so5 so5VarA = m92Var3.j.a(m92Var3.i, m92Var3.m, m92Var3.f.a, this.w.a);
            for (ji0 ji0Var : so5VarA.c) {
            }
            so5 so5Var = m92Var3.n;
            if (so5Var != null && so5Var.c.length == so5VarA.c.length) {
                int i2 = 0;
                while (true) {
                    if (i2 >= so5VarA.c.length) {
                        if (m92Var3 == m92Var2) {
                            z = false;
                        }
                    } else if (up3.p(so5VarA.b[i2], so5Var.b[i2]) && up3.p(so5VarA.c[i2], so5Var.c[i2])) {
                        i2++;
                    }
                }
            }
            if (z) {
                t33 t33Var2 = this.r;
                m92 m92Var4 = t33Var2.h;
                boolean zI = t33Var2.i(m92Var4);
                boolean[] zArr = new boolean[this.a.length];
                long jA = m92Var4.a(so5VarA, this.w.s, zI, zArr);
                j13 j13Var = this.w;
                boolean z2 = (j13Var.e == 4 || jA == j13Var.s) ? false : true;
                j13 j13Var2 = this.w;
                i = 4;
                this.w = h(j13Var2.b, jA, j13Var2.c, j13Var2.d, z2, 5);
                if (z2) {
                    K(jA);
                }
                boolean[] zArr2 = new boolean[this.a.length];
                int i3 = 0;
                while (true) {
                    k80[] k80VarArr = this.a;
                    if (i3 >= k80VarArr.length) {
                        break;
                    }
                    k80 k80Var = k80VarArr[i3];
                    boolean zN = N(k80Var);
                    zArr2[i3] = zN;
                    tg3 tg3Var = m92Var4.c[i3];
                    if (zN) {
                        if (tg3Var != k80Var.f) {
                            n(k80Var);
                        } else if (zArr[i3]) {
                            long j = this.K;
                            k80Var.j = false;
                            k80Var.i = j;
                            k80Var.g(j, false);
                        }
                    }
                    i3++;
                }
                G(zArr2);
            } else {
                i = 4;
                this.r.i(m92Var3);
                if (m92Var3.d) {
                    m92Var3.a(so5VarA, Math.max(m92Var3.f.b, this.K - m92Var3.o), false, new boolean[m92Var3.i.length]);
                }
            }
            B(true);
            if (this.w.e != i) {
                S();
                h0();
                this.h.a.sendEmptyMessage(2);
                return;
            }
            return;
        }
    }

    public final long d(ps2 ps2Var, Object obj, long j) {
        ps2Var.j(ps2Var.i(obj, this.l).c, this.k, 0L);
        di2 di2Var = this.k;
        if (di2Var.d != -9223372036854775807L && di2Var.b()) {
            di2 di2Var2 = this.k;
            if (di2Var2.g) {
                long j2 = di2Var2.e;
                int i = up3.a;
                return up3.e((j2 == -9223372036854775807L ? System.currentTimeMillis() : j2 + SystemClock.elapsedRealtime()) - this.k.d) - (j + this.l.e);
            }
        }
        return -9223372036854775807L;
    }

    public final void d0() {
        m92 m92Var = this.r.h;
        this.A = m92Var != null && m92Var.f.h && this.z;
    }

    @Override // com.snap.camerakit.internal.mp1
    public final void e(kz1 kz1Var) {
        this.h.b(8, kz1Var).b();
    }

    public final boolean e0() {
        j13 j13Var = this.w;
        return j13Var.l && j13Var.m == 0;
    }

    public final Pair f(ps2 ps2Var) {
        long j = 0;
        if (ps2Var.o()) {
            return Pair.create(j13.t, 0L);
        }
        Pair pairF = ps2Var.f(this.k, this.l, ps2Var.e(this.E), -9223372036854775807L);
        i6 i6VarA = this.r.a(ps2Var, pairF.first, 0L);
        long jLongValue = ((Long) pairF.second).longValue();
        if (i6VarA.a()) {
            ps2Var.i(i6VarA.a, this.l);
            if (i6VarA.c == this.l.a(i6VarA.b)) {
                j = this.l.g.b;
            }
        } else {
            j = jLongValue;
        }
        return Pair.create(i6VarA, Long.valueOf(j));
    }

    public final void f0() {
        int i;
        o83 o83Var = this.n;
        o83Var.f = false;
        xc xcVar = o83Var.a;
        if (xcVar.b) {
            xcVar.b(xcVar.b());
            xcVar.b = false;
        }
        for (k80 k80Var : this.a) {
            if (N(k80Var) && (i = k80Var.e) == 2) {
                if (i != 2) {
                    throw new IllegalStateException();
                }
                k80Var.e = 1;
                k80Var.s();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    public final void g0() {
        m92 m92Var = this.r.j;
        boolean z = this.C || (m92Var != null && m92Var.a.a());
        j13 j13Var = this.w;
        if (z != j13Var.g) {
            this.w = new j13(j13Var.a, j13Var.b, j13Var.c, j13Var.d, j13Var.e, j13Var.f, z, j13Var.h, j13Var.i, j13Var.j, j13Var.k, j13Var.l, j13Var.m, j13Var.n, j13Var.q, j13Var.r, j13Var.s, j13Var.o, j13Var.p);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b9  */
    public final j13 h(i6 i6Var, long j, long j2, long j3, boolean z, int i) {
        ct2 ct2Var;
        so5 so5Var;
        List list;
        if5 if5VarF;
        this.M = (!this.M && j == this.w.s && i6Var.equals(this.w.b)) ? false : true;
        d0();
        j13 j13Var = this.w;
        ct2 ct2Var2 = j13Var.h;
        so5 so5Var2 = j13Var.i;
        List list2 = j13Var.j;
        if (this.s.j) {
            m92 m92Var = this.r.h;
            ct2 ct2Var3 = m92Var == null ? ct2.d : m92Var.m;
            so5 so5Var3 = m92Var == null ? this.e : m92Var.n;
            ji0[] ji0VarArr = so5Var3.c;
            na2 na2Var = new na2();
            boolean z2 = false;
            for (ji0 ji0Var : ji0VarArr) {
                if (ji0Var != null) {
                    jt3 jt3Var = ji0Var.d[0].j;
                    if (jt3Var == null) {
                        na2Var.d(new jt3(new et3[0]));
                    } else {
                        na2Var.d(jt3Var);
                        z2 = true;
                    }
                }
            }
            if (z2) {
                if5VarF = na2Var.f();
            } else {
                mk2 mk2Var = u43.b;
                if5VarF = if5.e;
            }
            if5 if5Var = if5VarF;
            if (m92Var != null) {
                vt2 vt2Var = m92Var.f;
                long j4 = vt2Var.c;
                if (j4 != j2) {
                    if (j2 != j4) {
                        vt2Var = new vt2(vt2Var.a, vt2Var.b, j2, vt2Var.d, vt2Var.e, vt2Var.f, vt2Var.g, vt2Var.h, vt2Var.i);
                    }
                    m92Var.f = vt2Var;
                } else {
                    ct2Var3 = ct2Var3;
                    so5Var3 = so5Var3;
                }
            } else {
                ct2Var3 = ct2Var3;
                so5Var3 = so5Var3;
            }
            list = if5Var;
            ct2Var = ct2Var3;
            so5Var = so5Var3;
        } else {
            if (!i6Var.equals(j13Var.b)) {
                ct2Var2 = ct2.d;
                so5Var2 = this.e;
                mk2 mk2Var2 = u43.b;
                list2 = if5.e;
            }
            ct2Var = ct2Var2;
            so5Var = so5Var2;
            list = list2;
        }
        if (z) {
            so4 so4Var = this.x;
            if (!so4Var.d || so4Var.e == 5) {
                so4Var.a = true;
                so4Var.d = true;
                so4Var.e = i;
            } else if (i != 5) {
                throw new IllegalArgumentException();
            }
        }
        j13 j13Var2 = this.w;
        return j13Var2.c(i6Var, j, j2, j3, b(j13Var2.q), ct2Var, so5Var, list);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ba  */
    /* JADX WARN: Type inference failed for: r2v22, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v18, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    public final void h0() {
        hb3 hb3VarA;
        long j;
        float f;
        m92 m92Var = this.r.h;
        if (m92Var == null) {
            return;
        }
        long jF = m92Var.d ? m92Var.a.f() : -9223372036854775807L;
        if (jF != -9223372036854775807L) {
            K(jF);
            if (jF != this.w.s) {
                j13 j13Var = this.w;
                this.w = h(j13Var.b, jF, j13Var.c, jF, true, 5);
            }
        } else {
            o83 o83Var = this.n;
            boolean z = m92Var != this.r.i;
            k80 k80Var = o83Var.c;
            if (k80Var == null || k80Var.n() || (!o83Var.c.o() && (z || o83Var.c.l()))) {
                o83Var.e = true;
                if (o83Var.f) {
                    xc xcVar = o83Var.a;
                    if (!xcVar.b) {
                        xcVar.a.getClass();
                        xcVar.d = SystemClock.elapsedRealtime();
                        xcVar.b = true;
                    }
                }
            } else {
                se1 se1Var = o83Var.d;
                se1Var.getClass();
                long jB = se1Var.b();
                if (!o83Var.e) {
                    o83Var.a.b(jB);
                    hb3VarA = se1Var.a();
                    if (!hb3VarA.equals(o83Var.a.e)) {
                        o83Var.a.m(hb3VarA);
                        o83Var.b.h.b(16, hb3VarA).b();
                    }
                } else if (jB < o83Var.a.b()) {
                    xc xcVar2 = o83Var.a;
                    if (xcVar2.b) {
                        xcVar2.b(xcVar2.b());
                        xcVar2.b = false;
                    }
                } else {
                    o83Var.e = false;
                    if (o83Var.f) {
                        xc xcVar3 = o83Var.a;
                        if (!xcVar3.b) {
                            xcVar3.a.getClass();
                            xcVar3.d = SystemClock.elapsedRealtime();
                            xcVar3.b = true;
                        }
                    }
                    o83Var.a.b(jB);
                    hb3VarA = se1Var.a();
                    if (!hb3VarA.equals(o83Var.a.e)) {
                        o83Var.a.m(hb3VarA);
                        o83Var.b.h.b(16, hb3VarA).b();
                    }
                }
            }
            long jB2 = o83Var.b();
            this.K = jB2;
            long j2 = jB2 - m92Var.o;
            long j3 = this.w.s;
            if (!this.o.isEmpty() && !this.w.b.a()) {
                if (this.M) {
                    this.M = false;
                }
                j13 j13Var2 = this.w;
                j13Var2.a.d(j13Var2.b.a);
                int iMin = Math.min(this.L, this.o.size());
                if (iMin > 0 && this.o.get(iMin - 1) != null) {
                    throw new ClassCastException();
                }
                if (iMin < this.o.size() && this.o.get(iMin) != null) {
                    throw new ClassCastException();
                }
                this.L = iMin;
            }
            this.w.s = j2;
        }
        m92 m92Var2 = this.r.j;
        j13 j13Var3 = this.w;
        if (m92Var2.d) {
            long jC = m92Var2.e ? m92Var2.a.c() : Long.MIN_VALUE;
            j = jC == Long.MIN_VALUE ? m92Var2.f.e : jC;
        } else {
            j = m92Var2.f.b;
        }
        j13Var3.q = j;
        j13 j13Var4 = this.w;
        j13Var4.r = b(j13Var4.q);
        j13 j13Var5 = this.w;
        if (j13Var5.l && j13Var5.e == 3 && H(j13Var5.a, j13Var5.b)) {
            j13 j13Var6 = this.w;
            float f2 = 1.0f;
            if (j13Var6.n.a == 1.0f) {
                c46 c46Var = this.t;
                long jD = d(j13Var6.a, j13Var6.b.a, j13Var6.s);
                long jB3 = b(this.w.q);
                if (c46Var.c != -9223372036854775807L) {
                    long j4 = jD - jB3;
                    long j5 = c46Var.m;
                    if (j5 == -9223372036854775807L) {
                        c46Var.m = j4;
                        c46Var.n = 0L;
                    } else {
                        long jMax = Math.max(j4, (long) ((j4 * 9.999871E-4f) + (j5 * 0.999f)));
                        c46Var.m = jMax;
                        c46Var.n = (long) ((Math.abs(j4 - jMax) * 9.999871E-4f) + (c46Var.n * 0.999f));
                    }
                    if (c46Var.l == r10 || SystemClock.elapsedRealtime() - c46Var.l >= 1000) {
                        c46Var.l = SystemClock.elapsedRealtime();
                        long j6 = (c46Var.n * 3) + c46Var.m;
                        if (c46Var.h > j6) {
                            float fE = up3.e(1000L);
                            f = 1.0E-7f;
                            long[] jArr = {j6, c46Var.e, c46Var.h - (((long) ((c46Var.k - 1.0f) * fE)) + ((long) ((c46Var.i - 1.0f) * fE)))};
                            long j7 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j8 = jArr[i];
                                if (j8 > j7) {
                                    j7 = j8;
                                }
                            }
                            c46Var.h = j7;
                        } else {
                            f = 1.0E-7f;
                            long jMax2 = jD - ((long) (Math.max(0.0f, c46Var.k - 1.0f) / 1.0E-7f));
                            long j9 = c46Var.h;
                            int i2 = up3.a;
                            long jMax3 = Math.max(j9, Math.min(jMax2, j6));
                            c46Var.h = jMax3;
                            long j10 = c46Var.g;
                            if (j10 != -9223372036854775807 && jMax3 > j10) {
                                c46Var.h = j10;
                            }
                        }
                        long j11 = jD - c46Var.h;
                        if (Math.abs(j11) < c46Var.a) {
                            c46Var.k = 1.0f;
                        } else {
                            float f3 = (j11 * f) + 1.0f;
                            float f4 = c46Var.j;
                            float f5 = c46Var.i;
                            int i3 = up3.a;
                            c46Var.k = Math.max(f4, Math.min(f3, f5));
                        }
                        f2 = c46Var.k;
                    } else {
                        f2 = c46Var.k;
                    }
                }
                if (this.n.a().a != f2) {
                    this.n.m(new hb3(f2, this.w.n.b));
                    t(this.w.n, this.n.a().a, false, false);
                }
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        boolean z;
        m92 m92Var;
        int i = 1000;
        try {
            switch (message.what) {
                case 0:
                    Z();
                    break;
                case 1:
                    C(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    j();
                    break;
                case 3:
                    x((ri5) message.obj);
                    break;
                case 4:
                    s((hb3) message.obj);
                    break;
                case 5:
                    this.v = (in2) message.obj;
                    break;
                case 6:
                    E(false, true);
                    break;
                case 7:
                    b0();
                    return true;
                case 8:
                    T((kz1) message.obj);
                    break;
                case 9:
                    P((kz1) message.obj);
                    break;
                case 10:
                    c0();
                    break;
                case 11:
                    k(message.arg1);
                    break;
                case 12:
                    X(message.arg1 != 0);
                    break;
                case 13:
                    D(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    cn5 cn5Var = (cn5) message.obj;
                    cn5Var.getClass();
                    Q(cn5Var);
                    break;
                case 15:
                    U((cn5) message.obj);
                    break;
                case 16:
                    hb3 hb3Var = (hb3) message.obj;
                    t(hb3Var, hb3Var.a, true, false);
                    break;
                case 17:
                    u((sc4) message.obj);
                    break;
                case 18:
                    v((sc4) message.obj, message.arg1);
                    break;
                case 19:
                    lr3.a(message.obj);
                    Y();
                    throw null;
                case 20:
                    l(message.arg1, message.arg2, (lg4) message.obj);
                    break;
                case 21:
                    w((lg4) message.obj);
                    break;
                case 22:
                    W();
                    break;
                case 23:
                    V(message.arg1 != 0);
                    break;
                case 24:
                    R(message.arg1 == 1);
                    break;
                case 25:
                    M(true);
                    break;
                default:
                    return false;
            }
        } catch (e64 e) {
            A(e, e.a);
        } catch (ln4 e2) {
            A(e2, e2.a);
        } catch (mi1 e3) {
            e = e3;
            if (e.c == 1 && (m92Var = this.r.i) != null) {
                i6 i6Var = m92Var.f.a;
                String message2 = e.getMessage();
                int i2 = up3.a;
                e = new mi1(message2, e.getCause(), e.a, e.c, e.d, e.e, e.f, e.g, i6Var, e.b, e.i);
            }
            if (e.i && this.N == null) {
                LogInstrumentation.w("ExoPlayerImplInternal", bn5.a("Recoverable renderer error", e));
                this.N = e;
                c76 c76Var = this.h;
                ix5 ix5VarB = c76Var.b(25, e);
                Handler handler = c76Var.a;
                Message message3 = ix5VarB.a;
                message3.getClass();
                handler.sendMessageAtFrontOfQueue(message3);
                ix5VarB.a();
                z = false;
            } else {
                mi1 mi1Var = this.N;
                if (mi1Var != null) {
                    mi1Var.addSuppressed(e);
                    e = this.N;
                }
                LogInstrumentation.e("ExoPlayerImplInternal", bn5.a("Playback error", e));
                z = false;
                E(true, false);
                this.w = this.w.d(e);
            }
        } catch (z11 e4) {
            int i3 = e4.b;
            if (i3 == 1) {
                i = e4.a ? CancelType.NAVIGATION : 3003;
            } else if (i3 == 4) {
                i = e4.a ? CancelType.BLOCKED : 3004;
            }
            A(e4, i);
        } catch (IOException e5) {
            A(e5, WebViewLifecycleInfoProvider.LifecycleState.UNINITIALIZED);
        } catch (RuntimeException e6) {
            mi1 mi1Var2 = new mi1(2, e6, ((e6 instanceof IllegalStateException) || (e6 instanceof IllegalArgumentException)) ? 1004 : 1000);
            LogInstrumentation.e("ExoPlayerImplInternal", bn5.a("Playback error", mi1Var2));
            E(true, false);
            this.w = this.w.d(mi1Var2);
        }
        z = false;
        so4 so4Var = this.x;
        j13 j13Var = this.w;
        boolean z2 = so4Var.a | (so4Var.b != j13Var ? true : z);
        so4Var.a = z2;
        so4Var.b = j13Var;
        if (!z2) {
            return true;
        }
        this.q.a(so4Var);
        this.x = new so4(this.w);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0044  */
    /* JADX WARN: Code duplicated, block: B:287:0x0488  */
    /* JADX WARN: Code duplicated, block: B:289:0x048e  */
    /* JADX WARN: Code duplicated, block: B:291:0x0492  */
    /* JADX WARN: Code duplicated, block: B:293:0x049e  */
    /* JADX WARN: Code duplicated, block: B:295:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:297:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:300:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:301:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:304:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:307:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:309:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:310:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:313:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:320:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:323:0x0502  */
    /* JADX WARN: Code duplicated, block: B:326:0x0508  */
    /* JADX WARN: Code duplicated, block: B:328:0x050b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:331:0x052a  */
    /* JADX WARN: Code duplicated, block: B:332:0x052d  */
    /* JADX WARN: Code duplicated, block: B:334:0x0538  */
    /* JADX WARN: Code duplicated, block: B:335:0x053b  */
    /* JADX WARN: Code duplicated, block: B:338:0x0541  */
    /* JADX WARN: Code duplicated, block: B:339:0x054c  */
    /* JADX WARN: Code duplicated, block: B:342:0x0552  */
    /* JADX WARN: Code duplicated, block: B:346:0x055a  */
    /* JADX WARN: Code duplicated, block: B:359:0x0577  */
    /* JADX WARN: Code duplicated, block: B:361:0x0584  */
    /* JADX WARN: Code duplicated, block: B:364:0x0597  */
    /* JADX WARN: Code duplicated, block: B:366:0x059f  */
    /* JADX WARN: Code duplicated, block: B:368:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:374:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:376:0x05be  */
    /* JADX WARN: Code duplicated, block: B:378:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:385:0x05db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:386:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:388:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:390:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:392:0x05f9 A[LOOP:6: B:391:0x05f7->B:392:0x05f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:397:0x060a  */
    /* JADX WARN: Code duplicated, block: B:399:0x0615  */
    /* JADX WARN: Code duplicated, block: B:406:0x0629  */
    /* JADX WARN: Code duplicated, block: B:409:0x062f  */
    /* JADX WARN: Code duplicated, block: B:424:0x0666  */
    /* JADX WARN: Code duplicated, block: B:425:0x0669  */
    /* JADX WARN: Code duplicated, block: B:429:0x0674  */
    /* JADX WARN: Code duplicated, block: B:433:0x0684  */
    /* JADX WARN: Code duplicated, block: B:450:0x0703  */
    /* JADX WARN: Code duplicated, block: B:453:0x070c  */
    /* JADX WARN: Code duplicated, block: B:457:0x071b  */
    /* JADX WARN: Code duplicated, block: B:462:0x055d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:484:0x064c A[EDGE_INSN: B:484:0x064c->B:415:0x064c BREAK  A[LOOP:4: B:407:0x062a->B:414:0x0649], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:491:0x05aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:492:0x05b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0175  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v34, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42, types: [int] */
    /* JADX WARN: Type inference failed for: r2v49, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r2v75, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v76, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v87, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r3v60, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [int] */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [int] */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r6v18, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v40, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v63 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    /* JADX WARN: Type inference failed for: r7v18, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v37, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    public final void j() throws mi1 {
        long j;
        boolean z;
        boolean z2;
        long j2;
        boolean z3;
        boolean z4;
        long j3;
        boolean z5;
        j13 j13Var;
        long j4;
        j13 j13Var2;
        m92 m92Var;
        c46 c46Var;
        long j5;
        long j6;
        ji0[] ji0VarArr;
        int length;
        ?? r6;
        m92 m92Var2;
        long j7;
        m92 m92Var3;
        boolean z6;
        boolean z7;
        x0 x0Var;
        long jB;
        float f;
        boolean z8;
        long jMin;
        pa3 pa3Var;
        int i;
        int i2;
        xc xcVar;
        k80[] k80VarArr;
        int length2;
        ?? r5;
        k80 k80Var;
        m92 m92Var4;
        long j8;
        boolean z9;
        j13 j13Var3;
        int i3;
        boolean z10;
        j13 j13Var4;
        boolean z11;
        ?? r2;
        k80[] k80VarArr2;
        j13 j13Var5;
        m92 m92Var5;
        long jE;
        tg3 tg3Var;
        long j9;
        int i4;
        vt2 vt2VarD;
        int i5;
        int i6;
        m92 m92Var6;
        m92 m92Var7;
        m92 m92Var8;
        k80[] k80VarArr3;
        ?? r3;
        this.p.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j10 = Long.MIN_VALUE;
        if (this.w.a.o() || !this.s.j) {
            j = Long.MIN_VALUE;
            z = true;
            z2 = false;
            j2 = 0;
        } else {
            t33 t33Var = this.r;
            long j11 = this.K;
            m92 m92Var9 = t33Var.j;
            if (m92Var9 == null) {
                j9 = -9223372036854775807L;
            } else {
                if (m92Var9.l != null) {
                    throw new IllegalStateException();
                }
                if (m92Var9.d) {
                    j9 = -9223372036854775807L;
                    m92Var9.a.f(j11 - m92Var9.o);
                } else {
                    j9 = -9223372036854775807L;
                }
            }
            t33 t33Var2 = this.r;
            m92 m92Var10 = t33Var2.j;
            if (m92Var10 == null || (!m92Var10.f.i && m92Var10.d && ((!m92Var10.e || m92Var10.a.c() == Long.MIN_VALUE) && t33Var2.j.f.e != j9 && t33Var2.k < 100))) {
                t33 t33Var3 = this.r;
                long j12 = this.K;
                j13 j13Var6 = this.w;
                m92 m92Var11 = t33Var3.j;
                if (m92Var11 == null) {
                    ps2 ps2Var = j13Var6.a;
                    i6 i6Var = j13Var6.b;
                    long j13 = j13Var6.c;
                    j2 = 0;
                    long j14 = j13Var6.s;
                    ps2Var.i(i6Var.a, t33Var3.a);
                    if (i6Var.a()) {
                        i4 = 1;
                        vt2VarD = t33Var3.f(ps2Var, i6Var.a, i6Var.b, i6Var.c, j13, i6Var.d);
                    } else {
                        i4 = 1;
                        vt2VarD = t33Var3.g(ps2Var, i6Var.a, j14, j13, i6Var.d);
                    }
                } else {
                    j2 = 0;
                    i4 = 1;
                    vt2VarD = t33Var3.d(j13Var6.a, m92Var11, j12);
                }
                if (vt2VarD != null) {
                    t33 t33Var4 = this.r;
                    k80[] k80VarArr4 = this.c;
                    ve5 ve5Var = this.d;
                    pa3 pa3Var2 = this.f.a;
                    aa2 aa2Var = this.s;
                    so5 so5Var = this.e;
                    m92 m92Var12 = t33Var4.j;
                    m92 m92Var13 = new m92(k80VarArr4, m92Var12 == null ? 1000000000000L : (m92Var12.o + m92Var12.f.e) - vt2VarD.b, ve5Var, pa3Var2, aa2Var, vt2VarD, so5Var);
                    m92 m92Var14 = t33Var4.j;
                    if (m92Var14 == null) {
                        t33Var4.h = m92Var13;
                        t33Var4.i = m92Var13;
                    } else if (m92Var13 != m92Var14.l) {
                        m92Var14.b();
                        m92Var14.l = m92Var13;
                    }
                    t33Var4.l = null;
                    t33Var4.j = m92Var13;
                    t33Var4.k++;
                    t33Var4.n();
                    m92Var13.a.d(this, vt2VarD.b);
                    if (this.r.h == m92Var13) {
                        K(vt2VarD.b);
                    }
                    i5 = 0;
                    B(false);
                } else {
                    i5 = 0;
                }
            } else {
                i5 = 0;
                j2 = 0;
                i4 = 1;
            }
            if (this.C) {
                m92 m92Var15 = this.r.j;
                if (m92Var15 == null) {
                    r3 = i5;
                } else if ((!m92Var15.d ? j2 : m92Var15.a.e()) == Long.MIN_VALUE) {
                    r3 = i5;
                } else {
                    r3 = i4;
                }
                this.C = r3;
                g0();
            } else {
                S();
            }
            m92 m92Var16 = this.r.i;
            if (m92Var16 != null) {
                if (m92Var16.l != null && !this.A) {
                    if (m92Var16.d) {
                        int i7 = i5;
                        while (true) {
                            k80[] k80VarArr5 = this.a;
                            if (i7 < k80VarArr5.length) {
                                k80 k80Var2 = k80VarArr5[i7];
                                tg3 tg3Var2 = m92Var16.c[i7];
                                if (k80Var2.f == tg3Var2) {
                                    if (tg3Var2 != null && !k80Var2.l()) {
                                        m92 m92Var17 = m92Var16.l;
                                        if (!m92Var16.f.f || !m92Var17.d || k80Var2.i < m92Var17.f.b + m92Var17.o) {
                                        }
                                    }
                                    i7++;
                                }
                            } else {
                                m92 m92Var18 = m92Var16.l;
                                if (m92Var18.d || this.K >= m92Var18.f.b + m92Var18.o) {
                                    so5 so5Var2 = m92Var16.n;
                                    t33 t33Var5 = this.r;
                                    m92 m92Var19 = t33Var5.i;
                                    if (m92Var19 == null || (m92Var6 = m92Var19.l) == null) {
                                        throw new IllegalStateException();
                                    }
                                    t33Var5.i = m92Var6;
                                    t33Var5.n();
                                    m92 m92Var20 = t33Var5.i;
                                    so5 so5Var3 = m92Var20.n;
                                    if (!m92Var20.d || m92Var20.a.f() == j9) {
                                        for (int i8 = i5; i8 < this.a.length; i8++) {
                                            boolean zA = so5Var2.a(i8);
                                            boolean zA2 = so5Var3.a(i8);
                                            if (zA && !this.a[i8].j) {
                                                int i9 = this.c[i8].a == -2 ? 1 : i5;
                                                km4 km4Var = so5Var2.b[i8];
                                                km4 km4Var2 = so5Var3.b[i8];
                                                if (!zA2 || !km4Var2.equals(km4Var) || i9 != 0) {
                                                    this.a[i8].j = true;
                                                }
                                            }
                                        }
                                    } else {
                                        k80[] k80VarArr6 = this.a;
                                        int length3 = k80VarArr6.length;
                                        int i10 = i5;
                                        while (i10 < length3) {
                                            k80 k80Var3 = k80VarArr6[i10];
                                            if (k80Var3.f != null) {
                                                k80Var3.j = i4;
                                            }
                                            i10++;
                                            i4 = 1;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i6 = i4;
                } else if (m92Var16.f.i || this.A) {
                    int i11 = i5;
                    while (true) {
                        k80[] k80VarArr7 = this.a;
                        if (i11 >= k80VarArr7.length) {
                            break;
                        }
                        k80 k80Var4 = k80VarArr7[i11];
                        tg3 tg3Var3 = m92Var16.c[i11];
                        if (tg3Var3 != null && k80Var4.f == tg3Var3 && k80Var4.l()) {
                            k80Var4.j = true;
                        }
                        i11++;
                    }
                }
                i6 = 1;
            } else {
                i6 = i4;
            }
            t33 t33Var6 = this.r;
            m92 m92Var21 = t33Var6.i;
            if (m92Var21 != null && t33Var6.h != m92Var21 && !m92Var21.g) {
                so5 so5Var4 = m92Var21.n;
                int i12 = i5;
                int i13 = i12;
                while (true) {
                    k80VarArr3 = this.a;
                    if (i13 >= k80VarArr3.length) {
                        break;
                    }
                    k80 k80Var5 = k80VarArr3[i13];
                    if (N(k80Var5)) {
                        int i14 = k80Var5.f != m92Var21.c[i13] ? i6 : i5;
                        if (!so5Var4.a(i13) || i14 != 0) {
                            if (!k80Var5.j) {
                                ji0 ji0Var = so5Var4.c[i13];
                                int length4 = ji0Var != null ? ji0Var.c.length : i5;
                                th4[] th4VarArr = new th4[length4];
                                for (int i15 = i5; i15 < length4; i15++) {
                                    th4VarArr[i15] = ji0Var.d[i15];
                                }
                                tg3 tg3Var4 = m92Var21.c[i13];
                                long j15 = m92Var21.f.b;
                                long j16 = m92Var21.o;
                                k80Var5.i(th4VarArr, tg3Var4, j15 + j16, j16);
                            } else if (k80Var5.n()) {
                                n(k80Var5);
                            } else {
                                i12 = 1;
                            }
                        }
                    }
                    i13++;
                    i5 = 0;
                    i6 = 1;
                }
                if (i12 == 0) {
                    G(new boolean[k80VarArr3.length]);
                }
            }
            boolean z12 = false;
            while (e0() && !this.A && (m92Var7 = this.r.h) != null && (m92Var8 = m92Var7.l) != null && this.K >= m92Var8.f.b + m92Var8.o && m92Var8.g) {
                if (z12) {
                    so4 so4Var = this.x;
                    j13 j13Var7 = this.w;
                    boolean z13 = so4Var.a | (so4Var.b != j13Var7);
                    so4Var.a = z13;
                    so4Var.b = j13Var7;
                    if (z13) {
                        this.q.a(so4Var);
                        this.x = new so4(this.w);
                    }
                }
                t33 t33Var7 = this.r;
                m92 m92Var22 = t33Var7.h;
                m92 m92VarC = t33Var7.c();
                vt2 vt2Var = m92VarC.f;
                i6 i6Var2 = vt2Var.a;
                long j17 = vt2Var.b;
                j13 j13VarH = h(i6Var2, j17, vt2Var.c, j17, true, 0);
                this.w = j13VarH;
                ps2 ps2Var2 = j13VarH.a;
                p(ps2Var2, m92VarC.f.a, ps2Var2, m92Var22.f.a, -9223372036854775807L);
                d0();
                h0();
                z12 = true;
                j10 = j10;
            }
            j = j10;
            z = true;
            z2 = false;
        }
        int i16 = this.w.e;
        if (i16 == z || i16 == 4) {
            this.h.a.removeMessages(2);
            return;
        }
        m92 m92Var23 = this.r.h;
        if (m92Var23 == null) {
            m(jUptimeMillis, 10L);
            return;
        }
        to1.b("doSomeWork");
        h0();
        if (m92Var23.d) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            m92Var23.a.b(this.w.s - this.m);
            z3 = z;
            z4 = z3;
            ?? r4 = z2;
            while (true) {
                k80[] k80VarArr8 = this.a;
                if (r4 >= k80VarArr8.length) {
                    break;
                }
                k80 k80Var6 = k80VarArr8[r4];
                if (N(k80Var6)) {
                    k80Var6.f(this.K, jElapsedRealtime);
                    z3 = (z3 && k80Var6.n()) ? z : z2;
                    boolean z14 = m92Var23.c[r4] != k80Var6.f ? z : z2;
                    boolean z15 = (z14 || ((z14 || !k80Var6.l()) ? z2 : z) || k80Var6.o() || k80Var6.n()) ? z : z2;
                    z4 = (z4 && z15) ? z : z2;
                    if (!z15) {
                        tg3 tg3Var5 = k80Var6.f;
                        tg3Var5.getClass();
                        tg3Var5.a();
                    }
                }
                r4++;
            }
        } else {
            m92Var23.a.d();
            z3 = z;
            z4 = z3;
        }
        long j18 = m92Var23.f.e;
        if (z3 && m92Var23.d) {
            j3 = -9223372036854775807L;
            if (j18 == -9223372036854775807L || j18 <= this.w.s) {
                z5 = z;
            }
            if (z5 && this.A) {
                this.A = z2;
                C(z2, this.w.m, z2, 5);
            }
            if (z5 || !m92Var23.f.i) {
                j13Var = this.w;
                if (j13Var.e != 2) {
                    j4 = j3;
                    j13Var2 = this.w;
                    if (j13Var2.e == 3) {
                        if (this.I == 0) {
                            m92Var2 = this.r.h;
                            long j19 = m92Var2.f.e;
                            if (m92Var2.d || (j19 != j4 && j13Var2.s >= j19 && e0())) {
                                this.B = e0();
                                J(2);
                                if (this.B) {
                                    for (m92Var = this.r.h; m92Var != null; m92Var = m92Var.l) {
                                        ji0VarArr = m92Var.n.c;
                                        length = ji0VarArr.length;
                                        for (r6 = z2; r6 < length; r6++) {
                                            ji0 ji0Var2 = ji0VarArr[r6];
                                        }
                                    }
                                    c46Var = this.t;
                                    j5 = c46Var.h;
                                    if (j5 != j4) {
                                        long j20 = j5 + c46Var.b;
                                        c46Var.h = j20;
                                        j6 = c46Var.g;
                                        if (j6 != j4 && j20 > j6) {
                                            c46Var.h = j6;
                                        }
                                        c46Var.l = j4;
                                    }
                                }
                                f0();
                            }
                        } else if (!z4) {
                            this.B = e0();
                            J(2);
                            if (this.B) {
                                while (m92Var != null) {
                                    ji0VarArr = m92Var.n.c;
                                    length = ji0VarArr.length;
                                    while (r6 < length) {
                                        ji0 ji0Var3 = ji0VarArr[r6];
                                    }
                                }
                                c46Var = this.t;
                                j5 = c46Var.h;
                                if (j5 != j4) {
                                    long j21 = j5 + c46Var.b;
                                    c46Var.h = j21;
                                    j6 = c46Var.g;
                                    if (j6 != j4) {
                                        c46Var.h = j6;
                                    }
                                    c46Var.l = j4;
                                }
                            }
                            f0();
                        }
                    }
                } else if (this.I == 0) {
                    m92Var4 = this.r.h;
                    j8 = m92Var4.f.e;
                    if (m92Var4.d) {
                        if (j8 != j3) {
                            j4 = j3;
                            if (j13Var.s >= j8 || !e0()) {
                            }
                        }
                        J(3);
                        this.N = null;
                        if (e0()) {
                            this.B = z2;
                            o83 o83Var = this.n;
                            i2 = 1;
                            o83Var.f = true;
                            xcVar = o83Var.a;
                            if (!xcVar.b) {
                                xcVar.a.getClass();
                                xcVar.d = SystemClock.elapsedRealtime();
                                xcVar.b = true;
                            }
                            k80VarArr = this.a;
                            length2 = k80VarArr.length;
                            for (r5 = z2; r5 < length2; r5++) {
                                k80Var = k80VarArr[r5];
                                if (!N(k80Var)) {
                                    if (k80Var.e == i2) {
                                        throw new IllegalStateException();
                                    }
                                    k80Var.e = 2;
                                    k80Var.r();
                                }
                                i2 = 1;
                            }
                        }
                    } else {
                        j4 = j3;
                    }
                    j13Var2 = this.w;
                    if (j13Var2.e == 3) {
                        if (this.I == 0) {
                            m92Var2 = this.r.h;
                            long j110 = m92Var2.f.e;
                            if (m92Var2.d) {
                                this.B = e0();
                                J(2);
                                if (this.B) {
                                    while (m92Var != null) {
                                        ji0VarArr = m92Var.n.c;
                                        length = ji0VarArr.length;
                                        while (r6 < length) {
                                            ji0 ji0Var4 = ji0VarArr[r6];
                                        }
                                    }
                                    c46Var = this.t;
                                    j5 = c46Var.h;
                                    if (j5 != j4) {
                                        long j22 = j5 + c46Var.b;
                                        c46Var.h = j22;
                                        j6 = c46Var.g;
                                        if (j6 != j4) {
                                            c46Var.h = j6;
                                        }
                                        c46Var.l = j4;
                                    }
                                }
                                f0();
                            } else {
                                this.B = e0();
                                J(2);
                                if (this.B) {
                                    while (m92Var != null) {
                                        ji0VarArr = m92Var.n.c;
                                        length = ji0VarArr.length;
                                        while (r6 < length) {
                                            ji0 ji0Var5 = ji0VarArr[r6];
                                        }
                                    }
                                    c46Var = this.t;
                                    j5 = c46Var.h;
                                    if (j5 != j4) {
                                        long j23 = j5 + c46Var.b;
                                        c46Var.h = j23;
                                        j6 = c46Var.g;
                                        if (j6 != j4) {
                                            c46Var.h = j6;
                                        }
                                        c46Var.l = j4;
                                    }
                                }
                                f0();
                            }
                        } else if (!z4) {
                            this.B = e0();
                            J(2);
                            if (this.B) {
                                while (m92Var != null) {
                                    ji0VarArr = m92Var.n.c;
                                    length = ji0VarArr.length;
                                    while (r6 < length) {
                                        ji0 ji0Var6 = ji0VarArr[r6];
                                    }
                                }
                                c46Var = this.t;
                                j5 = c46Var.h;
                                if (j5 != j4) {
                                    long j24 = j5 + c46Var.b;
                                    c46Var.h = j24;
                                    j6 = c46Var.g;
                                    if (j6 != j4) {
                                        c46Var.h = j6;
                                    }
                                    c46Var.l = j4;
                                }
                            }
                            f0();
                        }
                    }
                } else {
                    j4 = j3;
                    if (z4) {
                        if (j13Var.g) {
                            if (H(j13Var.a, this.r.h.f.a)) {
                                j7 = this.t.h;
                            } else {
                                j7 = j4;
                            }
                            m92Var3 = this.r.j;
                            if (m92Var3.d || ((m92Var3.e && m92Var3.a.c() != j) || !m92Var3.f.i)) {
                                z6 = z2;
                            } else {
                                z6 = z;
                            }
                            if (m92Var3.f.a.a() || m92Var3.d) {
                                z7 = z2;
                            } else {
                                z7 = z;
                            }
                            if (!z6 && !z7) {
                                x0Var = this.f;
                                jB = b(this.w.q);
                                f = this.n.a().a;
                                z8 = this.B;
                                x0Var.getClass();
                                if (f != 1.0f) {
                                    jB = Math.round(jB / ((double) f));
                                }
                                if (z8) {
                                    jMin = x0Var.e;
                                } else {
                                    jMin = x0Var.d;
                                }
                                if (j7 != j4) {
                                    jMin = Math.min(j7 / 2, jMin);
                                }
                                if (jMin > j2 && jB < jMin) {
                                    if (!x0Var.g) {
                                        pa3Var = x0Var.a;
                                        synchronized (pa3Var) {
                                            i = pa3Var.c * 65536;
                                        }
                                        if (i >= x0Var.i) {
                                        }
                                    }
                                }
                            }
                        }
                        J(3);
                        this.N = null;
                        if (e0()) {
                            this.B = z2;
                            o83 o83Var2 = this.n;
                            i2 = 1;
                            o83Var2.f = true;
                            xcVar = o83Var2.a;
                            if (!xcVar.b) {
                                xcVar.a.getClass();
                                xcVar.d = SystemClock.elapsedRealtime();
                                xcVar.b = true;
                            }
                            k80VarArr = this.a;
                            length2 = k80VarArr.length;
                            while (r5 < length2) {
                                k80Var = k80VarArr[r5];
                                if (!N(k80Var)) {
                                    if (k80Var.e == i2) {
                                        throw new IllegalStateException();
                                    }
                                    k80Var.e = 2;
                                    k80Var.r();
                                }
                                i2 = 1;
                            }
                        }
                    }
                    j13Var2 = this.w;
                    if (j13Var2.e == 3) {
                        if (this.I == 0) {
                            m92Var2 = this.r.h;
                            long j111 = m92Var2.f.e;
                            if (m92Var2.d) {
                                this.B = e0();
                                J(2);
                                if (this.B) {
                                    while (m92Var != null) {
                                        ji0VarArr = m92Var.n.c;
                                        length = ji0VarArr.length;
                                        while (r6 < length) {
                                            ji0 ji0Var7 = ji0VarArr[r6];
                                        }
                                    }
                                    c46Var = this.t;
                                    j5 = c46Var.h;
                                    if (j5 != j4) {
                                        long j25 = j5 + c46Var.b;
                                        c46Var.h = j25;
                                        j6 = c46Var.g;
                                        if (j6 != j4) {
                                            c46Var.h = j6;
                                        }
                                        c46Var.l = j4;
                                    }
                                }
                                f0();
                            } else {
                                this.B = e0();
                                J(2);
                                if (this.B) {
                                    while (m92Var != null) {
                                        ji0VarArr = m92Var.n.c;
                                        length = ji0VarArr.length;
                                        while (r6 < length) {
                                            ji0 ji0Var8 = ji0VarArr[r6];
                                        }
                                    }
                                    c46Var = this.t;
                                    j5 = c46Var.h;
                                    if (j5 != j4) {
                                        long j26 = j5 + c46Var.b;
                                        c46Var.h = j26;
                                        j6 = c46Var.g;
                                        if (j6 != j4) {
                                            c46Var.h = j6;
                                        }
                                        c46Var.l = j4;
                                    }
                                }
                                f0();
                            }
                        } else if (!z4) {
                            this.B = e0();
                            J(2);
                            if (this.B) {
                                while (m92Var != null) {
                                    ji0VarArr = m92Var.n.c;
                                    length = ji0VarArr.length;
                                    while (r6 < length) {
                                        ji0 ji0Var9 = ji0VarArr[r6];
                                    }
                                }
                                c46Var = this.t;
                                j5 = c46Var.h;
                                if (j5 != j4) {
                                    long j27 = j5 + c46Var.b;
                                    c46Var.h = j27;
                                    j6 = c46Var.g;
                                    if (j6 != j4) {
                                        c46Var.h = j6;
                                    }
                                    c46Var.l = j4;
                                }
                            }
                            f0();
                        }
                    }
                }
            } else {
                J(4);
                f0();
            }
            if (this.w.e == 2) {
                r2 = z2;
                while (true) {
                    k80VarArr2 = this.a;
                    if (r2 < k80VarArr2.length) {
                        break;
                    }
                    if (!N(k80VarArr2[r2]) && (tg3Var = this.a[r2].f) == m92Var23.c[r2]) {
                        tg3Var.getClass();
                        tg3Var.a();
                    }
                    r2++;
                }
                j13Var5 = this.w;
                if (!j13Var5.g && j13Var5.r < 500000 && (m92Var5 = this.r.j) != null) {
                    if (m92Var5.d) {
                        jE = m92Var5.a.e();
                    } else {
                        jE = j2;
                    }
                    if (jE != j) {
                        throw new IllegalStateException("Playback stuck buffering and not loading");
                    }
                }
            }
            z9 = this.H;
            j13Var3 = this.w;
            if (z9 != j13Var3.o) {
                this.w = new j13(j13Var3.a, j13Var3.b, j13Var3.c, j13Var3.d, j13Var3.e, j13Var3.f, j13Var3.g, j13Var3.h, j13Var3.i, j13Var3.j, j13Var3.k, j13Var3.l, j13Var3.m, j13Var3.n, j13Var3.q, j13Var3.r, j13Var3.s, z9, j13Var3.p);
            }
            if ((e0() || this.w.e != 3) && (i3 = this.w.e) != 2) {
                if (this.I != 0 || i3 == 4) {
                    this.h.a.removeMessages(2);
                } else {
                    m(jUptimeMillis, 1000L);
                }
                z10 = false;
            } else {
                if (this.H && this.G) {
                    z11 = false;
                } else {
                    m(jUptimeMillis, 10L);
                    z11 = true;
                }
                z10 = !z11;
            }
            j13Var4 = this.w;
            if (j13Var4.p != z10) {
                this.w = new j13(j13Var4.a, j13Var4.b, j13Var4.c, j13Var4.d, j13Var4.e, j13Var4.f, j13Var4.g, j13Var4.h, j13Var4.i, j13Var4.j, j13Var4.k, j13Var4.l, j13Var4.m, j13Var4.n, j13Var4.q, j13Var4.r, j13Var4.s, j13Var4.o, z10);
            }
            this.G = false;
            to1.a();
        }
        j3 = -9223372036854775807L;
        z5 = z2;
        if (z5) {
            this.A = z2;
            C(z2, this.w.m, z2, 5);
        }
        if (z5) {
            j13Var = this.w;
            if (j13Var.e != 2) {
                j4 = j3;
                j13Var2 = this.w;
                if (j13Var2.e == 3) {
                    if (this.I == 0) {
                        m92Var2 = this.r.h;
                        long j112 = m92Var2.f.e;
                        if (m92Var2.d) {
                            this.B = e0();
                            J(2);
                            if (this.B) {
                                while (m92Var != null) {
                                    ji0VarArr = m92Var.n.c;
                                    length = ji0VarArr.length;
                                    while (r6 < length) {
                                        ji0 ji0Var10 = ji0VarArr[r6];
                                    }
                                }
                                c46Var = this.t;
                                j5 = c46Var.h;
                                if (j5 != j4) {
                                    long j28 = j5 + c46Var.b;
                                    c46Var.h = j28;
                                    j6 = c46Var.g;
                                    if (j6 != j4) {
                                        c46Var.h = j6;
                                    }
                                    c46Var.l = j4;
                                }
                            }
                            f0();
                        } else {
                            this.B = e0();
                            J(2);
                            if (this.B) {
                                while (m92Var != null) {
                                    ji0VarArr = m92Var.n.c;
                                    length = ji0VarArr.length;
                                    while (r6 < length) {
                                        ji0 ji0Var11 = ji0VarArr[r6];
                                    }
                                }
                                c46Var = this.t;
                                j5 = c46Var.h;
                                if (j5 != j4) {
                                    long j29 = j5 + c46Var.b;
                                    c46Var.h = j29;
                                    j6 = c46Var.g;
                                    if (j6 != j4) {
                                        c46Var.h = j6;
                                    }
                                    c46Var.l = j4;
                                }
                            }
                            f0();
                        }
                    } else if (!z4) {
                        this.B = e0();
                        J(2);
                        if (this.B) {
                            while (m92Var != null) {
                                ji0VarArr = m92Var.n.c;
                                length = ji0VarArr.length;
                                while (r6 < length) {
                                    ji0 ji0Var12 = ji0VarArr[r6];
                                }
                            }
                            c46Var = this.t;
                            j5 = c46Var.h;
                            if (j5 != j4) {
                                long j210 = j5 + c46Var.b;
                                c46Var.h = j210;
                                j6 = c46Var.g;
                                if (j6 != j4) {
                                    c46Var.h = j6;
                                }
                                c46Var.l = j4;
                            }
                        }
                        f0();
                    }
                }
            } else if (this.I == 0) {
                m92Var4 = this.r.h;
                j8 = m92Var4.f.e;
                if (m92Var4.d) {
                    if (j8 != j3) {
                        j4 = j3;
                        if (j13Var.s >= j8) {
                        }
                    }
                    J(3);
                    this.N = null;
                    if (e0()) {
                        this.B = z2;
                        o83 o83Var3 = this.n;
                        i2 = 1;
                        o83Var3.f = true;
                        xcVar = o83Var3.a;
                        if (!xcVar.b) {
                            xcVar.a.getClass();
                            xcVar.d = SystemClock.elapsedRealtime();
                            xcVar.b = true;
                        }
                        k80VarArr = this.a;
                        length2 = k80VarArr.length;
                        while (r5 < length2) {
                            k80Var = k80VarArr[r5];
                            if (!N(k80Var)) {
                                if (k80Var.e == i2) {
                                    throw new IllegalStateException();
                                }
                                k80Var.e = 2;
                                k80Var.r();
                            }
                            i2 = 1;
                        }
                    }
                } else {
                    j4 = j3;
                }
                j13Var2 = this.w;
                if (j13Var2.e == 3) {
                    if (this.I == 0) {
                        m92Var2 = this.r.h;
                        long j113 = m92Var2.f.e;
                        if (m92Var2.d) {
                            this.B = e0();
                            J(2);
                            if (this.B) {
                                while (m92Var != null) {
                                    ji0VarArr = m92Var.n.c;
                                    length = ji0VarArr.length;
                                    while (r6 < length) {
                                        ji0 ji0Var13 = ji0VarArr[r6];
                                    }
                                }
                                c46Var = this.t;
                                j5 = c46Var.h;
                                if (j5 != j4) {
                                    long j211 = j5 + c46Var.b;
                                    c46Var.h = j211;
                                    j6 = c46Var.g;
                                    if (j6 != j4) {
                                        c46Var.h = j6;
                                    }
                                    c46Var.l = j4;
                                }
                            }
                            f0();
                        } else {
                            this.B = e0();
                            J(2);
                            if (this.B) {
                                while (m92Var != null) {
                                    ji0VarArr = m92Var.n.c;
                                    length = ji0VarArr.length;
                                    while (r6 < length) {
                                        ji0 ji0Var14 = ji0VarArr[r6];
                                    }
                                }
                                c46Var = this.t;
                                j5 = c46Var.h;
                                if (j5 != j4) {
                                    long j212 = j5 + c46Var.b;
                                    c46Var.h = j212;
                                    j6 = c46Var.g;
                                    if (j6 != j4) {
                                        c46Var.h = j6;
                                    }
                                    c46Var.l = j4;
                                }
                            }
                            f0();
                        }
                    } else if (!z4) {
                        this.B = e0();
                        J(2);
                        if (this.B) {
                            while (m92Var != null) {
                                ji0VarArr = m92Var.n.c;
                                length = ji0VarArr.length;
                                while (r6 < length) {
                                    ji0 ji0Var15 = ji0VarArr[r6];
                                }
                            }
                            c46Var = this.t;
                            j5 = c46Var.h;
                            if (j5 != j4) {
                                long j213 = j5 + c46Var.b;
                                c46Var.h = j213;
                                j6 = c46Var.g;
                                if (j6 != j4) {
                                    c46Var.h = j6;
                                }
                                c46Var.l = j4;
                            }
                        }
                        f0();
                    }
                }
            } else {
                j4 = j3;
                if (z4) {
                    if (j13Var.g) {
                        if (H(j13Var.a, this.r.h.f.a)) {
                            j7 = this.t.h;
                        } else {
                            j7 = j4;
                        }
                        m92Var3 = this.r.j;
                        if (m92Var3.d) {
                            z6 = z2;
                        } else {
                            z6 = z2;
                        }
                        if (m92Var3.f.a.a()) {
                            z7 = z2;
                        } else {
                            z7 = z2;
                        }
                        if (!z6) {
                            x0Var = this.f;
                            jB = b(this.w.q);
                            f = this.n.a().a;
                            z8 = this.B;
                            x0Var.getClass();
                            if (f != 1.0f) {
                                jB = Math.round(jB / ((double) f));
                            }
                            if (z8) {
                                jMin = x0Var.e;
                            } else {
                                jMin = x0Var.d;
                            }
                            if (j7 != j4) {
                                jMin = Math.min(j7 / 2, jMin);
                            }
                            if (jMin > j2) {
                                if (!x0Var.g) {
                                    pa3Var = x0Var.a;
                                    synchronized (pa3Var) {
                                        i = pa3Var.c * 65536;
                                        if (i >= x0Var.i) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    J(3);
                    this.N = null;
                    if (e0()) {
                        this.B = z2;
                        o83 o83Var4 = this.n;
                        i2 = 1;
                        o83Var4.f = true;
                        xcVar = o83Var4.a;
                        if (!xcVar.b) {
                            xcVar.a.getClass();
                            xcVar.d = SystemClock.elapsedRealtime();
                            xcVar.b = true;
                        }
                        k80VarArr = this.a;
                        length2 = k80VarArr.length;
                        while (r5 < length2) {
                            k80Var = k80VarArr[r5];
                            if (!N(k80Var)) {
                                if (k80Var.e == i2) {
                                    throw new IllegalStateException();
                                }
                                k80Var.e = 2;
                                k80Var.r();
                            }
                            i2 = 1;
                        }
                    }
                }
                j13Var2 = this.w;
                if (j13Var2.e == 3) {
                    if (this.I == 0) {
                        m92Var2 = this.r.h;
                        long j114 = m92Var2.f.e;
                        if (m92Var2.d) {
                            this.B = e0();
                            J(2);
                            if (this.B) {
                                while (m92Var != null) {
                                    ji0VarArr = m92Var.n.c;
                                    length = ji0VarArr.length;
                                    while (r6 < length) {
                                        ji0 ji0Var16 = ji0VarArr[r6];
                                    }
                                }
                                c46Var = this.t;
                                j5 = c46Var.h;
                                if (j5 != j4) {
                                    long j214 = j5 + c46Var.b;
                                    c46Var.h = j214;
                                    j6 = c46Var.g;
                                    if (j6 != j4) {
                                        c46Var.h = j6;
                                    }
                                    c46Var.l = j4;
                                }
                            }
                            f0();
                        } else {
                            this.B = e0();
                            J(2);
                            if (this.B) {
                                while (m92Var != null) {
                                    ji0VarArr = m92Var.n.c;
                                    length = ji0VarArr.length;
                                    while (r6 < length) {
                                        ji0 ji0Var17 = ji0VarArr[r6];
                                    }
                                }
                                c46Var = this.t;
                                j5 = c46Var.h;
                                if (j5 != j4) {
                                    long j215 = j5 + c46Var.b;
                                    c46Var.h = j215;
                                    j6 = c46Var.g;
                                    if (j6 != j4) {
                                        c46Var.h = j6;
                                    }
                                    c46Var.l = j4;
                                }
                            }
                            f0();
                        }
                    } else if (!z4) {
                        this.B = e0();
                        J(2);
                        if (this.B) {
                            while (m92Var != null) {
                                ji0VarArr = m92Var.n.c;
                                length = ji0VarArr.length;
                                while (r6 < length) {
                                    ji0 ji0Var18 = ji0VarArr[r6];
                                }
                            }
                            c46Var = this.t;
                            j5 = c46Var.h;
                            if (j5 != j4) {
                                long j216 = j5 + c46Var.b;
                                c46Var.h = j216;
                                j6 = c46Var.g;
                                if (j6 != j4) {
                                    c46Var.h = j6;
                                }
                                c46Var.l = j4;
                            }
                        }
                        f0();
                    }
                }
            }
        } else {
            j13Var = this.w;
            if (j13Var.e != 2) {
                j4 = j3;
                j13Var2 = this.w;
                if (j13Var2.e == 3) {
                    if (this.I == 0) {
                        m92Var2 = this.r.h;
                        long j115 = m92Var2.f.e;
                        if (m92Var2.d) {
                            this.B = e0();
                            J(2);
                            if (this.B) {
                                while (m92Var != null) {
                                    ji0VarArr = m92Var.n.c;
                                    length = ji0VarArr.length;
                                    while (r6 < length) {
                                        ji0 ji0Var19 = ji0VarArr[r6];
                                    }
                                }
                                c46Var = this.t;
                                j5 = c46Var.h;
                                if (j5 != j4) {
                                    long j217 = j5 + c46Var.b;
                                    c46Var.h = j217;
                                    j6 = c46Var.g;
                                    if (j6 != j4) {
                                        c46Var.h = j6;
                                    }
                                    c46Var.l = j4;
                                }
                            }
                            f0();
                        } else {
                            this.B = e0();
                            J(2);
                            if (this.B) {
                                while (m92Var != null) {
                                    ji0VarArr = m92Var.n.c;
                                    length = ji0VarArr.length;
                                    while (r6 < length) {
                                        ji0 ji0Var110 = ji0VarArr[r6];
                                    }
                                }
                                c46Var = this.t;
                                j5 = c46Var.h;
                                if (j5 != j4) {
                                    long j218 = j5 + c46Var.b;
                                    c46Var.h = j218;
                                    j6 = c46Var.g;
                                    if (j6 != j4) {
                                        c46Var.h = j6;
                                    }
                                    c46Var.l = j4;
                                }
                            }
                            f0();
                        }
                    } else if (!z4) {
                        this.B = e0();
                        J(2);
                        if (this.B) {
                            while (m92Var != null) {
                                ji0VarArr = m92Var.n.c;
                                length = ji0VarArr.length;
                                while (r6 < length) {
                                    ji0 ji0Var111 = ji0VarArr[r6];
                                }
                            }
                            c46Var = this.t;
                            j5 = c46Var.h;
                            if (j5 != j4) {
                                long j219 = j5 + c46Var.b;
                                c46Var.h = j219;
                                j6 = c46Var.g;
                                if (j6 != j4) {
                                    c46Var.h = j6;
                                }
                                c46Var.l = j4;
                            }
                        }
                        f0();
                    }
                }
            } else if (this.I == 0) {
                m92Var4 = this.r.h;
                j8 = m92Var4.f.e;
                if (m92Var4.d) {
                    if (j8 != j3) {
                        j4 = j3;
                        if (j13Var.s >= j8) {
                        }
                    }
                    J(3);
                    this.N = null;
                    if (e0()) {
                        this.B = z2;
                        o83 o83Var5 = this.n;
                        i2 = 1;
                        o83Var5.f = true;
                        xcVar = o83Var5.a;
                        if (!xcVar.b) {
                            xcVar.a.getClass();
                            xcVar.d = SystemClock.elapsedRealtime();
                            xcVar.b = true;
                        }
                        k80VarArr = this.a;
                        length2 = k80VarArr.length;
                        while (r5 < length2) {
                            k80Var = k80VarArr[r5];
                            if (!N(k80Var)) {
                                if (k80Var.e == i2) {
                                    throw new IllegalStateException();
                                }
                                k80Var.e = 2;
                                k80Var.r();
                            }
                            i2 = 1;
                        }
                    }
                } else {
                    j4 = j3;
                }
                j13Var2 = this.w;
                if (j13Var2.e == 3) {
                    if (this.I == 0) {
                        m92Var2 = this.r.h;
                        long j116 = m92Var2.f.e;
                        if (m92Var2.d) {
                            this.B = e0();
                            J(2);
                            if (this.B) {
                                while (m92Var != null) {
                                    ji0VarArr = m92Var.n.c;
                                    length = ji0VarArr.length;
                                    while (r6 < length) {
                                        ji0 ji0Var112 = ji0VarArr[r6];
                                    }
                                }
                                c46Var = this.t;
                                j5 = c46Var.h;
                                if (j5 != j4) {
                                    long j2110 = j5 + c46Var.b;
                                    c46Var.h = j2110;
                                    j6 = c46Var.g;
                                    if (j6 != j4) {
                                        c46Var.h = j6;
                                    }
                                    c46Var.l = j4;
                                }
                            }
                            f0();
                        } else {
                            this.B = e0();
                            J(2);
                            if (this.B) {
                                while (m92Var != null) {
                                    ji0VarArr = m92Var.n.c;
                                    length = ji0VarArr.length;
                                    while (r6 < length) {
                                        ji0 ji0Var113 = ji0VarArr[r6];
                                    }
                                }
                                c46Var = this.t;
                                j5 = c46Var.h;
                                if (j5 != j4) {
                                    long j2111 = j5 + c46Var.b;
                                    c46Var.h = j2111;
                                    j6 = c46Var.g;
                                    if (j6 != j4) {
                                        c46Var.h = j6;
                                    }
                                    c46Var.l = j4;
                                }
                            }
                            f0();
                        }
                    } else if (!z4) {
                        this.B = e0();
                        J(2);
                        if (this.B) {
                            while (m92Var != null) {
                                ji0VarArr = m92Var.n.c;
                                length = ji0VarArr.length;
                                while (r6 < length) {
                                    ji0 ji0Var114 = ji0VarArr[r6];
                                }
                            }
                            c46Var = this.t;
                            j5 = c46Var.h;
                            if (j5 != j4) {
                                long j2112 = j5 + c46Var.b;
                                c46Var.h = j2112;
                                j6 = c46Var.g;
                                if (j6 != j4) {
                                    c46Var.h = j6;
                                }
                                c46Var.l = j4;
                            }
                        }
                        f0();
                    }
                }
            } else {
                j4 = j3;
                if (z4) {
                    if (j13Var.g) {
                        if (H(j13Var.a, this.r.h.f.a)) {
                            j7 = this.t.h;
                        } else {
                            j7 = j4;
                        }
                        m92Var3 = this.r.j;
                        if (m92Var3.d) {
                            z6 = z2;
                        } else {
                            z6 = z2;
                        }
                        if (m92Var3.f.a.a()) {
                            z7 = z2;
                        } else {
                            z7 = z2;
                        }
                        if (!z6) {
                            x0Var = this.f;
                            jB = b(this.w.q);
                            f = this.n.a().a;
                            z8 = this.B;
                            x0Var.getClass();
                            if (f != 1.0f) {
                                jB = Math.round(jB / ((double) f));
                            }
                            if (z8) {
                                jMin = x0Var.e;
                            } else {
                                jMin = x0Var.d;
                            }
                            if (j7 != j4) {
                                jMin = Math.min(j7 / 2, jMin);
                            }
                            if (jMin > j2) {
                                if (!x0Var.g) {
                                    pa3Var = x0Var.a;
                                    synchronized (pa3Var) {
                                        i = pa3Var.c * 65536;
                                        if (i >= x0Var.i) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    J(3);
                    this.N = null;
                    if (e0()) {
                        this.B = z2;
                        o83 o83Var6 = this.n;
                        i2 = 1;
                        o83Var6.f = true;
                        xcVar = o83Var6.a;
                        if (!xcVar.b) {
                            xcVar.a.getClass();
                            xcVar.d = SystemClock.elapsedRealtime();
                            xcVar.b = true;
                        }
                        k80VarArr = this.a;
                        length2 = k80VarArr.length;
                        while (r5 < length2) {
                            k80Var = k80VarArr[r5];
                            if (!N(k80Var)) {
                                if (k80Var.e == i2) {
                                    throw new IllegalStateException();
                                }
                                k80Var.e = 2;
                                k80Var.r();
                            }
                            i2 = 1;
                        }
                    }
                }
                j13Var2 = this.w;
                if (j13Var2.e == 3) {
                    if (this.I == 0) {
                        m92Var2 = this.r.h;
                        long j117 = m92Var2.f.e;
                        if (m92Var2.d) {
                            this.B = e0();
                            J(2);
                            if (this.B) {
                                while (m92Var != null) {
                                    ji0VarArr = m92Var.n.c;
                                    length = ji0VarArr.length;
                                    while (r6 < length) {
                                        ji0 ji0Var115 = ji0VarArr[r6];
                                    }
                                }
                                c46Var = this.t;
                                j5 = c46Var.h;
                                if (j5 != j4) {
                                    long j2113 = j5 + c46Var.b;
                                    c46Var.h = j2113;
                                    j6 = c46Var.g;
                                    if (j6 != j4) {
                                        c46Var.h = j6;
                                    }
                                    c46Var.l = j4;
                                }
                            }
                            f0();
                        } else {
                            this.B = e0();
                            J(2);
                            if (this.B) {
                                while (m92Var != null) {
                                    ji0VarArr = m92Var.n.c;
                                    length = ji0VarArr.length;
                                    while (r6 < length) {
                                        ji0 ji0Var116 = ji0VarArr[r6];
                                    }
                                }
                                c46Var = this.t;
                                j5 = c46Var.h;
                                if (j5 != j4) {
                                    long j2114 = j5 + c46Var.b;
                                    c46Var.h = j2114;
                                    j6 = c46Var.g;
                                    if (j6 != j4) {
                                        c46Var.h = j6;
                                    }
                                    c46Var.l = j4;
                                }
                            }
                            f0();
                        }
                    } else if (!z4) {
                        this.B = e0();
                        J(2);
                        if (this.B) {
                            while (m92Var != null) {
                                ji0VarArr = m92Var.n.c;
                                length = ji0VarArr.length;
                                while (r6 < length) {
                                    ji0 ji0Var117 = ji0VarArr[r6];
                                }
                            }
                            c46Var = this.t;
                            j5 = c46Var.h;
                            if (j5 != j4) {
                                long j2115 = j5 + c46Var.b;
                                c46Var.h = j2115;
                                j6 = c46Var.g;
                                if (j6 != j4) {
                                    c46Var.h = j6;
                                }
                                c46Var.l = j4;
                            }
                        }
                        f0();
                    }
                }
            }
        }
        if (this.w.e == 2) {
            r2 = z2;
            while (true) {
                k80VarArr2 = this.a;
                if (r2 < k80VarArr2.length) {
                    break;
                    break;
                } else {
                    if (!N(k80VarArr2[r2])) {
                    }
                    r2++;
                }
            }
            j13Var5 = this.w;
            if (!j13Var5.g) {
                if (m92Var5.d) {
                    jE = j2;
                } else {
                    jE = m92Var5.a.e();
                }
                if (jE != j) {
                    throw new IllegalStateException("Playback stuck buffering and not loading");
                }
            }
        }
        z9 = this.H;
        j13Var3 = this.w;
        if (z9 != j13Var3.o) {
            this.w = new j13(j13Var3.a, j13Var3.b, j13Var3.c, j13Var3.d, j13Var3.e, j13Var3.f, j13Var3.g, j13Var3.h, j13Var3.i, j13Var3.j, j13Var3.k, j13Var3.l, j13Var3.m, j13Var3.n, j13Var3.q, j13Var3.r, j13Var3.s, z9, j13Var3.p);
        }
        if (e0()) {
            if (this.I != 0) {
                this.h.a.removeMessages(2);
            } else {
                this.h.a.removeMessages(2);
            }
            z10 = false;
        } else {
            if (this.I != 0) {
                this.h.a.removeMessages(2);
            } else {
                this.h.a.removeMessages(2);
            }
            z10 = false;
        }
        j13Var4 = this.w;
        if (j13Var4.p != z10) {
            this.w = new j13(j13Var4.a, j13Var4.b, j13Var4.c, j13Var4.d, j13Var4.e, j13Var4.f, j13Var4.g, j13Var4.h, j13Var4.i, j13Var4.j, j13Var4.k, j13Var4.l, j13Var4.m, j13Var4.n, j13Var4.q, j13Var4.r, j13Var4.s, j13Var4.o, z10);
        }
        this.G = false;
        to1.a();
    }

    public final void k(int i) throws mi1 {
        this.D = i;
        t33 t33Var = this.r;
        ps2 ps2Var = this.w.a;
        t33Var.f = i;
        if (!t33Var.j(ps2Var)) {
            M(true);
        }
        B(false);
    }

    public final void l(int i, int i2, lg4 lg4Var) throws Throwable {
        this.x.a(1);
        aa2 aa2Var = this.s;
        aa2Var.getClass();
        if (i < 0 || i > i2 || i2 > aa2Var.a.size()) {
            throw new IllegalArgumentException();
        }
        aa2Var.i = lg4Var;
        aa2Var.c(i, i2);
        r(aa2Var.a(), false);
    }

    public final void m(long j, long j2) {
        this.h.a.removeMessages(2);
        this.h.a.sendEmptyMessageAtTime(2, j + j2);
    }

    public final void n(k80 k80Var) {
        if (N(k80Var)) {
            o83 o83Var = this.n;
            if (k80Var == o83Var.c) {
                o83Var.d = null;
                o83Var.c = null;
                o83Var.e = true;
            }
            int i = k80Var.e;
            if (i == 2) {
                if (i != 2) {
                    throw new IllegalStateException();
                }
                k80Var.e = 1;
                k80Var.s();
            }
            if (k80Var.e != 1) {
                throw new IllegalStateException();
            }
            sr4 sr4Var = k80Var.b;
            sr4Var.a = null;
            sr4Var.b = null;
            k80Var.e = 0;
            k80Var.f = null;
            k80Var.g = null;
            k80Var.j = false;
            k80Var.p();
            this.I--;
        }
    }

    public final synchronized void o(zg2 zg2Var, long j) {
        this.p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        boolean z = false;
        while (!((Boolean) zg2Var.get()).booleanValue() && j > 0) {
            try {
                this.p.getClass();
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            this.p.getClass();
            j = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public final void p(ps2 ps2Var, i6 i6Var, ps2 ps2Var2, i6 i6Var2, long j) {
        if (ps2Var.o() || !H(ps2Var, i6Var)) {
            float f = this.n.a().a;
            hb3 hb3Var = this.w.n;
            if (f != hb3Var.a) {
                this.n.m(hb3Var);
                return;
            }
            return;
        }
        ps2Var.j(ps2Var.i(i6Var.a, this.l).c, this.k, 0L);
        c46 c46Var = this.t;
        ko3 ko3Var = this.k.i;
        int i = up3.a;
        c46Var.getClass();
        c46Var.c = up3.e(ko3Var.a);
        c46Var.f = up3.e(ko3Var.b);
        c46Var.g = up3.e(ko3Var.c);
        float f2 = ko3Var.d;
        if (f2 == -3.4028235E38f) {
            f2 = 0.97f;
        }
        c46Var.j = f2;
        float f3 = ko3Var.e;
        if (f3 == -3.4028235E38f) {
            f3 = 1.03f;
        }
        c46Var.i = f3;
        c46Var.a();
        if (j != -9223372036854775807L) {
            c46 c46Var2 = this.t;
            c46Var2.d = d(ps2Var, i6Var.a, j);
            c46Var2.a();
        } else {
            if (up3.p(!ps2Var2.o() ? ps2Var2.j(ps2Var2.i(i6Var2.a, this.l).c, this.k, 0L).a : null, this.k.a)) {
                return;
            }
            c46 c46Var3 = this.t;
            c46Var3.d = -9223372036854775807L;
            c46Var3.a();
        }
    }

    public final void q(ps2 ps2Var, ps2 ps2Var2) {
        if (ps2Var.o() && ps2Var2.o()) {
            return;
        }
        int size = this.o.size() - 1;
        if (size < 0) {
            Collections.sort(this.o);
        } else {
            lr3.a(this.o.get(size));
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:177:0x0307  */
    /* JADX WARN: Code duplicated, block: B:178:0x0309  */
    /* JADX WARN: Code duplicated, block: B:183:0x031a  */
    /* JADX WARN: Code duplicated, block: B:185:0x0324 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:191:0x0339  */
    /* JADX WARN: Code duplicated, block: B:195:0x0349  */
    /* JADX WARN: Code duplicated, block: B:199:0x036a  */
    /* JADX WARN: Code duplicated, block: B:206:0x0382  */
    /* JADX WARN: Code duplicated, block: B:208:0x0386  */
    /* JADX WARN: Code duplicated, block: B:211:0x0390  */
    /* JADX WARN: Code duplicated, block: B:213:0x0398  */
    /* JADX WARN: Code duplicated, block: B:215:0x03a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:221:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:225:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:229:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [com.snap.camerakit.internal.j13] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [com.snap.camerakit.internal.ri5] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24, types: [long] */
    /* JADX WARN: Type inference failed for: r11v6, types: [long] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [com.snap.camerakit.internal.ri5] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v11 */
    /* JADX WARN: Type inference failed for: r20v13 */
    /* JADX WARN: Type inference failed for: r20v14 */
    /* JADX WARN: Type inference failed for: r20v15 */
    /* JADX WARN: Type inference failed for: r20v16 */
    /* JADX WARN: Type inference failed for: r20v17 */
    /* JADX WARN: Type inference failed for: r20v18 */
    /* JADX WARN: Type inference failed for: r20v19 */
    /* JADX WARN: Type inference failed for: r20v20 */
    /* JADX WARN: Type inference failed for: r20v21 */
    /* JADX WARN: Type inference failed for: r20v22 */
    /* JADX WARN: Type inference failed for: r20v23 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r22v13 */
    /* JADX WARN: Type inference failed for: r22v16 */
    /* JADX WARN: Type inference failed for: r22v17, types: [long] */
    /* JADX WARN: Type inference failed for: r22v19 */
    /* JADX WARN: Type inference failed for: r22v20 */
    /* JADX WARN: Type inference failed for: r22v21 */
    /* JADX WARN: Type inference failed for: r22v22, types: [long] */
    /* JADX WARN: Type inference failed for: r22v23 */
    /* JADX WARN: Type inference failed for: r22v24 */
    /* JADX WARN: Type inference failed for: r22v25 */
    /* JADX WARN: Type inference failed for: r22v27 */
    /* JADX WARN: Type inference failed for: r22v28 */
    /* JADX WARN: Type inference failed for: r22v29 */
    /* JADX WARN: Type inference failed for: r22v30 */
    /* JADX WARN: Type inference failed for: r22v31 */
    /* JADX WARN: Type inference failed for: r22v32 */
    /* JADX WARN: Type inference failed for: r22v33 */
    /* JADX WARN: Type inference failed for: r22v34 */
    /* JADX WARN: Type inference failed for: r22v35 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [com.snap.camerakit.internal.ps2] */
    /* JADX WARN: Type inference failed for: r2v13, types: [com.snap.camerakit.internal.ps2] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v18, types: [com.snap.camerakit.internal.ps2] */
    /* JADX WARN: Type inference failed for: r2v23, types: [com.snap.camerakit.internal.j13] */
    /* JADX WARN: Type inference failed for: r2v28, types: [com.snap.camerakit.internal.ps2] */
    /* JADX WARN: Type inference failed for: r2v38, types: [com.snap.camerakit.internal.t33] */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r33v0, types: [com.snap.camerakit.internal.ns5] */
    /* JADX WARN: Type inference failed for: r34v0, types: [com.snap.camerakit.internal.ps2] */
    /* JADX WARN: Type inference failed for: r5v13, types: [long] */
    /* JADX WARN: Type inference failed for: r5v20, types: [long] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v40, types: [com.snap.camerakit.internal.ps2] */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.snap.camerakit.internal.t33] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void r(ps2 ps2Var, boolean z) throws Throwable {
        long j;
        i6 i6Var;
        di2 di2Var;
        long j2;
        boolean z2;
        int iE;
        long j3;
        Object obj;
        int iE2;
        int i;
        boolean z3;
        boolean z4;
        boolean z5;
        long j4;
        float f;
        ?? r2;
        long j5;
        long j6;
        q85 q85Var;
        long j7;
        int i2;
        long j8;
        ?? r22;
        ?? r3;
        boolean z6;
        ?? r12;
        ?? r11;
        ?? r23;
        ?? r20;
        i6 i6Var2;
        ?? r24;
        ?? r21;
        ?? r13;
        ?? r14;
        long j9;
        i6 i6Var3;
        ?? r4;
        ?? r9;
        boolean z7;
        ?? r25;
        ?? r26;
        ?? r27;
        ?? r15;
        ?? r7;
        i6 i6Var4;
        ?? r5;
        long j10;
        ?? r10;
        ?? r28;
        ?? r29;
        ?? r16;
        ?? r8;
        ?? r17;
        boolean z8;
        ?? r210;
        Object obj2;
        j13 j13Var = this.w;
        ri5 ri5Var = this.J;
        ?? r18 = this.r;
        int i3 = this.D;
        boolean z9 = this.E;
        di2 di2Var2 = this.k;
        dy1 dy1Var = this.l;
        if (ps2Var.o()) {
            r25 = -9223372036854775807;
            r22 = 0;
            r3 = ps2Var;
            q85Var = new q85(j13.t, 0L, -9223372036854775807L, false, true, false);
            j = -9223372036854775807L;
        } else {
            i6 i6Var5 = j13Var.b;
            Object obj3 = i6Var5.a;
            j = -9223372036854775807L;
            ps2 ps2Var2 = j13Var.a;
            boolean z10 = ps2Var2.o() || ps2Var2.i(i6Var5.a, dy1Var).f;
            long jLongValue = (j13Var.b.a() || z10) ? j13Var.c : j13Var.s;
            if (ri5Var != null) {
                obj = obj3;
                i6Var = i6Var5;
                di2Var = di2Var2;
                Pair pairG = g(ps2Var, ri5Var, true, i3, z9, di2Var, dy1Var);
                if (pairG == null) {
                    iE2 = ps2Var.e(z9);
                    di2Var = di2Var;
                    obj = obj;
                    i = -1;
                    j4 = 0;
                    z3 = false;
                    z4 = true;
                    z5 = false;
                    f = j4;
                } else {
                    if (ri5Var.c == -9223372036854775807L) {
                        iE2 = ps2Var.i(pairG.first, dy1Var).c;
                        jLongValue = jLongValue;
                        z5 = false;
                    } else {
                        Object obj4 = pairG.first;
                        jLongValue = ((Long) pairG.second).longValue();
                        obj = obj4;
                        iE2 = -1;
                        z5 = true;
                    }
                    if (j13Var.e == 4) {
                        i = -1;
                        j8 = 0;
                        z3 = true;
                    } else {
                        i = -1;
                        j8 = 0;
                        z3 = false;
                    }
                    z4 = false;
                    f = j8;
                }
            } else {
                i6Var = i6Var5;
                Object obj5 = obj3;
                if (j13Var.a.o()) {
                    iE2 = ps2Var.e(z9);
                    di2Var = di2Var2;
                } else {
                    if (ps2Var.d(obj5) == -1) {
                        Object objI = i(di2Var2, dy1Var, i3, z9, obj5, j13Var.a, ps2Var);
                        di2Var = di2Var2;
                        if (objI == null) {
                            dy1Var = dy1Var;
                            obj5 = obj5;
                            iE = ps2Var.e(z9);
                            z2 = true;
                        } else {
                            dy1Var = dy1Var;
                            obj5 = obj5;
                            iE = ps2Var.i(objI, dy1Var).c;
                            z2 = false;
                        }
                        j2 = 0;
                    } else {
                        di2Var = di2Var2;
                        if (jLongValue == -9223372036854775807L) {
                            iE2 = ps2Var.i(obj5, dy1Var).c;
                        } else if (z10) {
                            j13Var.a.i(i6Var.a, dy1Var);
                            if (j13Var.a.j(dy1Var.c, di2Var, 0L).m == j13Var.a.d(i6Var.a)) {
                                j3 = 0;
                                Pair pairF = ps2Var.f(di2Var, dy1Var, ps2Var.i(obj5, dy1Var).c, jLongValue + dy1Var.e);
                                obj = pairF.first;
                                jLongValue = ((Long) pairF.second).longValue();
                            } else {
                                j3 = 0;
                                obj = obj5;
                                jLongValue = jLongValue;
                            }
                            iE2 = -1;
                            i = -1;
                            z3 = false;
                            z4 = false;
                            z5 = true;
                            f = j3;
                        } else {
                            j2 = 0;
                            z2 = false;
                            iE = -1;
                        }
                    }
                    z4 = z2;
                    iE2 = iE;
                    obj = obj5;
                    i = -1;
                    z3 = false;
                    j4 = j2;
                    z5 = false;
                    f = j4;
                }
                obj = obj5;
                i = -1;
                j4 = 0;
                z3 = false;
                z4 = false;
                z5 = false;
                f = j4;
            }
            if (iE2 != i) {
                ?? r6 = ps2Var;
                Pair pairF2 = r6.f(di2Var, dy1Var, iE2, -9223372036854775807L);
                obj = pairF2.first;
                jLongValue = ((Long) pairF2.second).longValue();
                j5 = -9223372036854775807L;
                r2 = r6;
            } else {
                r2 = ps2Var;
                j5 = jLongValue;
            }
            i6 i6VarA = r18.a(r2, obj, jLongValue);
            boolean z11 = i6VarA.e == i || ((i2 = i6Var.e) != i && i6VarA.b >= i2);
            boolean zEquals = i6Var.a.equals(obj);
            boolean z12 = zEquals && !i6Var.a() && !i6VarA.a() && z11;
            r2.i(obj, dy1Var);
            if (zEquals && !z10 && jLongValue == j5) {
                if (i6VarA.a()) {
                    if (!dy1Var.g.a(i6VarA.b).g) {
                        if (i6Var.a()) {
                            if (dy1Var.g.a(i6Var.b).g) {
                            }
                        }
                    }
                } else if (i6Var.a()) {
                    ps2Var = dy1Var.g.a(i6Var.b).g ? 1 : 0;
                }
            }
            if (z12 || ps2Var != 0) {
                i6VarA = i6Var;
            }
            if (i6VarA.a()) {
                if (i6VarA.equals(i6Var)) {
                    j7 = j13Var.s;
                } else {
                    r2.i(i6VarA.a, dy1Var);
                    if (i6VarA.c == dy1Var.a(i6VarA.b)) {
                        j7 = dy1Var.g.b;
                    } else {
                        j6 = f == true ? 1 : 0;
                    }
                }
                j6 = j7;
            } else {
                j6 = jLongValue;
            }
            q85Var = new q85(i6VarA, j6, j5, z3, z4, z5);
            r3 = r2;
            r22 = f;
        }
        i6 i6Var6 = q85Var.a;
        ?? r19 = q85Var.c;
        boolean z13 = q85Var.d;
        long jC = q85Var.b;
        boolean z14 = (this.w.b.equals(i6Var6) && jC == this.w.s) ? false : true;
        try {
            if (q85Var.e) {
                try {
                    z7 = true;
                    if (this.w.e != 1) {
                        try {
                            J(4);
                        } catch (Throwable th) {
                            th = th;
                            z6 = z7;
                            r12 = r3;
                            r11 = 0;
                            r20 = z6;
                            r23 = r19;
                            i6Var2 = i6Var6;
                            r14 = r11;
                            r13 = r12;
                            r21 = r20;
                            r24 = r23;
                            j13 j13Var2 = this.w;
                            ps2 ps2Var3 = j13Var2.a;
                            i6 i6Var7 = j13Var2.b;
                            if (q85Var.f) {
                                j9 = jC;
                            } else {
                                j9 = j;
                            }
                            i6Var3 = i6Var2;
                            r4 = r13;
                            p(r4, i6Var3, ps2Var3, i6Var7, j9);
                            if (z14 || r24 != this.w.c) {
                                j13 j13Var3 = this.w;
                                Object obj6 = j13Var3.b.a;
                                ps2 ps2Var4 = j13Var3.a;
                                if (z14 || !z || ps2Var4.o() || ps2Var4.i(obj6, this.l).f) {
                                    r9 = 0;
                                } else {
                                    r9 = r21;
                                }
                                this.w = h(i6Var3, jC, r24, this.w.d, r9, r4.d(obj6) != -1 ? 3 : 4);
                            }
                            d0();
                            q(r4, this.w.a);
                            this.w = this.w.e(r4);
                            if (!r4.o()) {
                                this.J = r14;
                            }
                            B(false);
                            throw th;
                        }
                    }
                    F(false, false, false, true);
                } catch (Throwable th2) {
                    th = th2;
                    z7 = true;
                }
            } else {
                z7 = true;
            }
            try {
                if (z14) {
                    r17 = r3;
                    z8 = z7;
                    r210 = r19;
                    obj2 = null;
                    if (!r17.o()) {
                        try {
                            r8 = r17;
                            r16 = obj2;
                            r29 = z8;
                            r28 = r210;
                            for (m92 m92Var = this.r.h; m92Var != null; m92Var = m92Var.l) {
                                if (m92Var.f.a.equals(i6Var6)) {
                                    vt2 vt2VarE = this.r.e(r17, m92Var.f);
                                    m92Var.f = vt2VarE;
                                    Object obj7 = m92Var.a;
                                    if (obj7 instanceof k26) {
                                        long j11 = vt2VarE.d;
                                        if (j11 == j) {
                                            j11 = Long.MIN_VALUE;
                                        }
                                        ((k26) obj7).e = j11;
                                    }
                                }
                            }
                            t33 t33Var = this.r;
                            i6Var2 = i6Var6;
                            try {
                                jC = c(i6Var2, jC, t33Var.h != t33Var.i ? z8 : false, z13);
                                r7 = r17;
                                r15 = obj2;
                                r27 = z8;
                                r26 = r210;
                            } catch (Throwable th3) {
                                th = th3;
                                jC = jC;
                                r13 = r17;
                                r14 = obj2;
                                r21 = z8;
                                r24 = r210;
                                j13 j13Var4 = this.w;
                                ps2 ps2Var5 = j13Var4.a;
                                i6 i6Var8 = j13Var4.b;
                                if (q85Var.f) {
                                    j9 = jC;
                                } else {
                                    j9 = j;
                                }
                                i6Var3 = i6Var2;
                                r4 = r13;
                                p(r4, i6Var3, ps2Var5, i6Var8, j9);
                                if (z14) {
                                    j13 j13Var5 = this.w;
                                    Object obj8 = j13Var5.b.a;
                                    ps2 ps2Var6 = j13Var5.a;
                                    if (z14) {
                                        r9 = 0;
                                    } else {
                                        r9 = 0;
                                    }
                                    this.w = h(i6Var3, jC, r24, this.w.d, r9, r4.d(obj8) != -1 ? 3 : 4);
                                } else {
                                    j13 j13Var6 = this.w;
                                    Object obj9 = j13Var6.b.a;
                                    ps2 ps2Var7 = j13Var6.a;
                                    if (z14) {
                                        r9 = 0;
                                    } else {
                                        r9 = 0;
                                    }
                                    this.w = h(i6Var3, jC, r24, this.w.d, r9, r4.d(obj9) != -1 ? 3 : 4);
                                }
                                d0();
                                q(r4, this.w.a);
                                this.w = this.w.e(r4);
                                if (!r4.o()) {
                                    this.J = r14;
                                }
                                B(false);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            i6Var2 = i6Var6;
                        }
                    }
                    j13 j13Var7 = this.w;
                    ps2 ps2Var8 = j13Var7.a;
                    i6 i6Var9 = j13Var7.b;
                    i6Var4 = i6Var2;
                    r5 = r7;
                    if (q85Var.f) {
                        j10 = jC;
                    } else {
                        j10 = j;
                    }
                    p(r5, i6Var4, ps2Var8, i6Var9, j10);
                    if (z14 || r26 != this.w.c) {
                        j13 j13Var8 = this.w;
                        Object obj10 = j13Var8.b.a;
                        ps2 ps2Var9 = j13Var8.a;
                        if (z14 || !z || ps2Var9.o() || ps2Var9.i(obj10, this.l).f) {
                            r10 = 0;
                        } else {
                            r10 = r27;
                        }
                        this.w = h(i6Var4, jC, r26, this.w.d, r10, r5.d(obj10) != -1 ? 3 : 4);
                    }
                    d0();
                    q(r5, this.w.a);
                    this.w = this.w.e(r5);
                    if (!r5.o()) {
                        this.J = r15;
                    }
                    B(false);
                }
                try {
                    r25 = z7;
                    try {
                        r22 = r19;
                        r19 = 0;
                        try {
                            ?? r30 = ps2Var;
                            r8 = r30;
                            r16 = r19;
                            r29 = r25;
                            r28 = r22;
                            if (!this.r.k(ps2Var, this.K, I())) {
                                M(false);
                                r8 = r30;
                                r16 = r19;
                                r29 = r25;
                                r28 = r22;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            ps2Var = ps2Var;
                            r12 = ps2Var;
                            r11 = r19;
                            r20 = r25;
                            r23 = r22;
                            i6Var2 = i6Var6;
                            r14 = r11;
                            r13 = r12;
                            r21 = r20;
                            r24 = r23;
                            j13 j13Var9 = this.w;
                            ps2 ps2Var10 = j13Var9.a;
                            i6 i6Var10 = j13Var9.b;
                            if (q85Var.f) {
                                j9 = jC;
                            } else {
                                j9 = j;
                            }
                            i6Var3 = i6Var2;
                            r4 = r13;
                            p(r4, i6Var3, ps2Var10, i6Var10, j9);
                            if (z14) {
                                j13 j13Var10 = this.w;
                                Object obj11 = j13Var10.b.a;
                                ps2 ps2Var11 = j13Var10.a;
                                if (z14) {
                                    r9 = 0;
                                } else {
                                    r9 = 0;
                                }
                                this.w = h(i6Var3, jC, r24, this.w.d, r9, r4.d(obj11) != -1 ? 3 : 4);
                            } else {
                                j13 j13Var11 = this.w;
                                Object obj12 = j13Var11.b.a;
                                ps2 ps2Var12 = j13Var11.a;
                                if (z14) {
                                    r9 = 0;
                                } else {
                                    r9 = 0;
                                }
                                this.w = h(i6Var3, jC, r24, this.w.d, r9, r4.d(obj12) != -1 ? 3 : 4);
                            }
                            d0();
                            q(r4, this.w.a);
                            this.w = this.w.e(r4);
                            if (!r4.o()) {
                                this.J = r14;
                            }
                            B(false);
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        r25 = r25;
                        r22 = r19;
                        r19 = 0;
                        r12 = ps2Var;
                        r11 = r19;
                        r20 = r25;
                        r23 = r22;
                        i6Var2 = i6Var6;
                        r14 = r11;
                        r13 = r12;
                        r21 = r20;
                        r24 = r23;
                        j13 j13Var12 = this.w;
                        ps2 ps2Var13 = j13Var12.a;
                        i6 i6Var11 = j13Var12.b;
                        if (q85Var.f) {
                            j9 = jC;
                        } else {
                            j9 = j;
                        }
                        i6Var3 = i6Var2;
                        r4 = r13;
                        p(r4, i6Var3, ps2Var13, i6Var11, j9);
                        if (z14) {
                            j13 j13Var13 = this.w;
                            Object obj13 = j13Var13.b.a;
                            ps2 ps2Var14 = j13Var13.a;
                            if (z14) {
                                r9 = 0;
                            } else {
                                r9 = 0;
                            }
                            this.w = h(i6Var3, jC, r24, this.w.d, r9, r4.d(obj13) != -1 ? 3 : 4);
                        } else {
                            j13 j13Var14 = this.w;
                            Object obj14 = j13Var14.b.a;
                            ps2 ps2Var15 = j13Var14.a;
                            if (z14) {
                                r9 = 0;
                            } else {
                                r9 = 0;
                            }
                            this.w = h(i6Var3, jC, r24, this.w.d, r9, r4.d(obj14) != -1 ? 3 : 4);
                        }
                        d0();
                        q(r4, this.w.a);
                        this.w = this.w.e(r4);
                        if (!r4.o()) {
                            this.J = r14;
                        }
                        B(false);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    r25 = z7;
                }
                r8 = r17;
                r16 = obj2;
                r29 = z8;
                r28 = r210;
                i6Var2 = i6Var6;
                r7 = r8;
                r15 = r16;
                r27 = r29;
                r26 = r28;
                j13 j13Var15 = this.w;
                ps2 ps2Var16 = j13Var15.a;
                i6 i6Var12 = j13Var15.b;
                i6Var4 = i6Var2;
                r5 = r7;
                if (q85Var.f) {
                    j10 = jC;
                } else {
                    j10 = j;
                }
                p(r5, i6Var4, ps2Var16, i6Var12, j10);
                if (z14) {
                    j13 j13Var16 = this.w;
                    Object obj15 = j13Var16.b.a;
                    ps2 ps2Var17 = j13Var16.a;
                    if (z14) {
                        r10 = 0;
                    } else {
                        r10 = 0;
                    }
                    this.w = h(i6Var4, jC, r26, this.w.d, r10, r5.d(obj15) != -1 ? 3 : 4);
                } else {
                    j13 j13Var17 = this.w;
                    Object obj16 = j13Var17.b.a;
                    ps2 ps2Var18 = j13Var17.a;
                    if (z14) {
                        r10 = 0;
                    } else {
                        r10 = 0;
                    }
                    this.w = h(i6Var4, jC, r26, this.w.d, r10, r5.d(obj16) != -1 ? 3 : 4);
                }
                d0();
                q(r5, this.w.a);
                this.w = this.w.e(r5);
                if (!r5.o()) {
                    this.J = r15;
                }
                B(false);
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Throwable th9) {
            th = th9;
            z6 = true;
        }
    }

    public final void s(hb3 hb3Var) {
        this.n.m(hb3Var);
        hb3 hb3VarA = this.n.a();
        t(hb3VarA, hb3VarA.a, true, true);
    }

    public final void t(hb3 hb3Var, float f, boolean z, boolean z2) {
        hb3 hb3Var2;
        int i;
        if (z) {
            if (z2) {
                this.x.a(1);
            }
            j13 j13Var = this.w;
            j13 j13Var2 = new j13(j13Var.a, j13Var.b, j13Var.c, j13Var.d, j13Var.e, j13Var.f, j13Var.g, j13Var.h, j13Var.i, j13Var.j, j13Var.k, j13Var.l, j13Var.m, hb3Var, j13Var.q, j13Var.r, j13Var.s, j13Var.o, j13Var.p);
            hb3Var2 = hb3Var;
            this.w = j13Var2;
        } else {
            hb3Var2 = hb3Var;
        }
        float f2 = hb3Var2.a;
        m92 m92Var = this.r.h;
        while (true) {
            i = 0;
            if (m92Var == null) {
                break;
            }
            ji0[] ji0VarArr = m92Var.n.c;
            int length = ji0VarArr.length;
            while (i < length) {
                ji0 ji0Var = ji0VarArr[i];
                i++;
            }
            m92Var = m92Var.l;
        }
        k80[] k80VarArr = this.a;
        int length2 = k80VarArr.length;
        while (i < length2) {
            k80 k80Var = k80VarArr[i];
            if (k80Var != null) {
                k80Var.e(f, hb3Var2.a);
            }
            i++;
        }
    }

    public final void u(sc4 sc4Var) throws Throwable {
        this.x.a(1);
        if (sc4Var.c != -1) {
            this.J = new ri5(new hx5(sc4Var.a, sc4Var.b), sc4Var.c, sc4Var.d);
        }
        aa2 aa2Var = this.s;
        ArrayList arrayList = sc4Var.a;
        lg4 lg4Var = sc4Var.b;
        aa2Var.c(0, aa2Var.a.size());
        r(aa2Var.b(aa2Var.a.size(), arrayList, lg4Var), false);
    }

    public final void v(sc4 sc4Var, int i) throws Throwable {
        this.x.a(1);
        aa2 aa2Var = this.s;
        if (i == -1) {
            i = aa2Var.a.size();
        }
        r(aa2Var.b(i, sc4Var.a, sc4Var.b), false);
    }

    public final void w(lg4 lg4Var) throws Throwable {
        this.x.a(1);
        aa2 aa2Var = this.s;
        int size = aa2Var.a.size();
        if (lg4Var.a() != size) {
            lg4Var = lg4Var.d().a(size);
        }
        aa2Var.i = lg4Var;
        r(aa2Var.a(), false);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    public final void x(ri5 ri5Var) throws Throwable {
        long jLongValue;
        i6 i6VarA;
        long j;
        boolean z;
        long j2;
        long j3;
        long jC;
        j13 j13Var;
        int i;
        i6 i6Var;
        boolean z2;
        long j4;
        this.x.a(1);
        Pair pairG = g(this.w.a, ri5Var, true, this.D, this.E, this.k, this.l);
        if (pairG == null) {
            Pair pairF = f(this.w.a);
            i6VarA = (i6) pairF.first;
            jLongValue = ((Long) pairF.second).longValue();
            z = !this.w.a.o();
            j2 = -9223372036854775807L;
            j = 0;
        } else {
            Object obj = pairG.first;
            jLongValue = ((Long) pairG.second).longValue();
            long j5 = ri5Var.c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
            i6VarA = this.r.a(this.w.a, obj, jLongValue);
            if (i6VarA.a()) {
                this.w.a.i(i6VarA.a, this.l);
                jLongValue = this.l.a(i6VarA.b) == i6VarA.c ? this.l.g.b : 0L;
                j = 0;
            } else {
                j = 0;
                if (ri5Var.c != -9223372036854775807L) {
                    z = false;
                }
                j2 = j5;
            }
            z = true;
            j2 = j5;
        }
        try {
            if (!this.w.a.o()) {
                if (pairG == null) {
                    if (this.w.e != 1) {
                        J(4);
                    }
                    F(false, true, false, true);
                } else {
                    if (i6VarA.equals(this.w.b)) {
                        try {
                            m92 m92Var = this.r.h;
                            jC = (m92Var == null || !m92Var.d || jLongValue == j) ? jLongValue : m92Var.a.c(jLongValue, this.v);
                            if (up3.t(jC) != up3.t(this.w.s) || ((i = (j13Var = this.w).e) != 2 && i != 3)) {
                            }
                            long j6 = j13Var.s;
                            this.w = h(i6VarA, j6, j2, j6, z, 2);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            i6VarA = i6VarA;
                            j3 = jLongValue;
                            this.w = h(i6VarA, j3, j2, j3, z, 2);
                            throw th;
                        }
                    }
                    jC = jLongValue;
                    try {
                        boolean z3 = this.w.e == 4;
                        t33 t33Var = this.r;
                        long jC2 = c(i6VarA, jC, t33Var.h != t33Var.i, z3);
                        boolean z4 = z | (jLongValue != jC2);
                        try {
                            j13 j13Var2 = this.w;
                            i6 i6Var2 = i6VarA;
                            try {
                                ps2 ps2Var = j13Var2.a;
                                long j7 = j2;
                                try {
                                    p(ps2Var, i6Var2, ps2Var, j13Var2.b, j7);
                                    i6Var = i6Var2;
                                    j2 = j7;
                                    z2 = z4;
                                    j4 = jC2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    i6VarA = i6Var2;
                                    j2 = j7;
                                    z = z4;
                                    j3 = jC2;
                                    this.w = h(i6VarA, j3, j2, j3, z, 2);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                i6VarA = i6Var2;
                                j2 = j2;
                                z = z4;
                                j3 = jC2;
                                this.w = h(i6VarA, j3, j2, j3, z, 2);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        j2 = j2;
                        j3 = jLongValue;
                        this.w = h(i6VarA, j3, j2, j3, z, 2);
                        throw th;
                    }
                }
                this.w = h(i6Var, j4, j2, j4, z2, 2);
            }
            this.J = ri5Var;
            z2 = z;
            i6Var = i6VarA;
            j4 = jLongValue;
            this.w = h(i6Var, j4, j2, j4, z2, 2);
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public final void z(so5 so5Var) {
        x0 x0Var = this.f;
        k80[] k80VarArr = this.a;
        ji0[] ji0VarArr = so5Var.c;
        int iMax = x0Var.f;
        if (iMax == -1) {
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = 13107200;
                if (i >= k80VarArr.length) {
                    iMax = Math.max(13107200, i2);
                    break;
                }
                if (ji0VarArr[i] != null) {
                    int i4 = k80VarArr[i].a;
                    if (i4 == 0) {
                        i3 = 144310272;
                    } else if (i4 != 1) {
                        if (i4 == 2) {
                            i3 = 131072000;
                        } else {
                            if (i4 != 3) {
                                throw new IllegalArgumentException();
                            }
                            i3 = 131072;
                        }
                    }
                    i2 += i3;
                }
                i++;
            }
        }
        x0Var.i = iMax;
        x0Var.a.b(iMax);
    }
}
