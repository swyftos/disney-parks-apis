package com.snap.camerakit.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class th3 extends zx {
    public j13 A;
    public int B;
    public long C;
    public final so5 b;
    public final fw3 c;
    public final k80[] d;
    public final ve5 e;
    public final c76 f;
    public final ry4 g;
    public final ns5 h;
    public final oc1 i;
    public final CopyOnWriteArraySet j;
    public final dy1 k;
    public final ArrayList l;
    public final boolean m;
    public final rf4 n;
    public final Looper o;
    public final rs4 p;
    public final dn5 q;
    public int r;
    public int s;
    public int t;
    public boolean u;
    public int v;
    public lg4 w;
    public fw3 x;
    public kq y;
    public kq z;

    static {
        n26.a("goog.exo.exoplayer");
    }

    public th3(k80[] k80VarArr, ve5 ve5Var, x0 x0Var, rs4 rs4Var, rf4 rf4Var, boolean z, in2 in2Var, c46 c46Var, long j, dn5 dn5Var, Looper looper, final le2 le2Var, fw3 fw3Var) {
        LogInstrumentation.i("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.16.1] [" + up3.e + "]");
        if (k80VarArr.length <= 0) {
            throw new IllegalStateException();
        }
        this.d = k80VarArr;
        ve5Var.getClass();
        this.e = ve5Var;
        this.p = rs4Var;
        this.n = rf4Var;
        this.m = z;
        this.o = looper;
        this.q = dn5Var;
        this.r = 0;
        this.i = new oc1(new CopyOnWriteArraySet(), looper, dn5Var, new ps0() { // from class: com.snap.camerakit.internal.gh3
            @Override // com.snap.camerakit.internal.ps0
            public final void a(Object obj, x91 x91Var) {
                zx zxVar = le2Var;
                ((c74) obj).getClass();
            }
        });
        this.j = new CopyOnWriteArraySet();
        this.l = new ArrayList();
        this.w = new ht3(new Random());
        so5 so5Var = new so5(new km4[k80VarArr.length], new ji0[k80VarArr.length], a92.b, null);
        this.b = so5Var;
        this.k = new dy1();
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 20, 30};
        for (int i = 0; i < 12; i++) {
            sparseBooleanArray.append(iArr[i], true);
        }
        sparseBooleanArray.append(29, true);
        x91 x91Var = fw3Var.a;
        for (int i2 = 0; i2 < x91Var.a.size(); i2++) {
            sparseBooleanArray.append(x91Var.a(i2), true);
        }
        x91 x91Var2 = new x91(sparseBooleanArray);
        this.c = new fw3(x91Var2);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i3 = 0; i3 < x91Var2.a.size(); i3++) {
            sparseBooleanArray2.append(x91Var2.a(i3), true);
        }
        sparseBooleanArray2.append(4, true);
        sparseBooleanArray2.append(10, true);
        this.x = new fw3(new x91(sparseBooleanArray2));
        kq kqVar = kq.F;
        this.y = kqVar;
        this.z = kqVar;
        this.B = -1;
        this.f = dn5Var.a(looper, null);
        ry4 ry4Var = new ry4() { // from class: com.snap.camerakit.internal.hh3
            @Override // com.snap.camerakit.internal.ry4
            public final void a(so4 so4Var) {
                this.a.F(so4Var);
            }
        };
        this.g = ry4Var;
        fo1 fo1Var = ps2.a;
        i6 i6Var = j13.t;
        ct2 ct2Var = ct2.d;
        mk2 mk2Var = u43.b;
        this.A = new j13(fo1Var, i6Var, -9223372036854775807L, 0L, 1, null, false, ct2Var, so5Var, if5.e, i6Var, false, 0, hb3.d, 0L, 0L, 0L, false, false);
        if (rf4Var != null) {
            rf4Var.Q(le2Var, looper);
            y(rf4Var);
            Handler handler = new Handler(looper);
            vs0 vs0Var = (vs0) rs4Var;
            vs0Var.getClass();
            ti4 ti4Var = vs0Var.b;
            ti4Var.getClass();
            for (q64 q64Var : ti4Var.a) {
                if (q64Var.b == rf4Var) {
                    q64Var.c = true;
                    ti4Var.a.remove(q64Var);
                }
            }
            ti4Var.a.add(new q64(handler, rf4Var));
        }
        this.h = new ns5(k80VarArr, ve5Var, so5Var, x0Var, rs4Var, this.r, rf4Var, in2Var, c46Var, j, looper, dn5Var, ry4Var);
    }

    public static long B(j13 j13Var) {
        di2 di2Var = new di2();
        dy1 dy1Var = new dy1();
        j13Var.a.i(j13Var.b.a, dy1Var);
        long j = j13Var.c;
        return j == -9223372036854775807L ? j13Var.a.j(dy1Var.c, di2Var, 0L).k : dy1Var.e + j;
    }

    public static void E(c74 c74Var) {
        c74Var.s(new mi1(2, new fe0(1), 1003));
    }

    public static /* synthetic */ void I(j13 j13Var, c74 c74Var) {
        boolean z = j13Var.g;
        c74Var.getClass();
        c74Var.a(j13Var.g);
    }

    public static void M(j13 j13Var, c74 c74Var) {
        c74Var.I(j13Var.e == 3 && j13Var.l && j13Var.m == 0);
    }

    public static /* synthetic */ void q(int i, dt4 dt4Var, dt4 dt4Var2, c74 c74Var) {
        c74Var.b(i);
        c74Var.j(dt4Var, dt4Var2, i);
    }

    public static /* synthetic */ void x(j13 j13Var, c74 c74Var) {
        mi1 mi1Var = j13Var.f;
        c74Var.getClass();
    }

    public final void F(final so4 so4Var) {
        c76 c76Var = this.f;
        c76Var.a.post(new Runnable() { // from class: com.snap.camerakit.internal.jh3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.z(so4Var);
            }
        });
    }

    public final /* synthetic */ void H(c74 c74Var) {
        c74Var.f(this.x);
    }

    public final long O() {
        if (this.A.b.a()) {
            j13 j13Var = this.A;
            i6 i6Var = j13Var.b;
            j13Var.a.i(i6Var.a, this.k);
            return up3.t(this.k.c(i6Var.b, i6Var.c));
        }
        ps2 ps2Var = this.A.a;
        if (ps2Var.o()) {
            return -9223372036854775807L;
        }
        return up3.t(ps2Var.j(e(), this.a, 0L).l);
    }

    public final int P() {
        return this.r;
    }

    public final void Q() {
        String str;
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [ExoPlayerLib/2.16.1] [");
        sb.append(up3.e);
        sb.append("] [");
        synchronized (n26.class) {
            str = n26.b;
        }
        sb.append(str);
        sb.append("]");
        LogInstrumentation.i("ExoPlayerImpl", sb.toString());
        if (!this.h.a0()) {
            oc1 oc1Var = this.i;
            oc1Var.b(10, new gi0() { // from class: com.snap.camerakit.internal.eh3
                @Override // com.snap.camerakit.internal.gi0
                public final void a(Object obj) {
                    th3.E((c74) obj);
                }
            });
            oc1Var.a();
        }
        oc1 oc1Var2 = this.i;
        for (m21 m21Var : oc1Var2.d) {
            ps0 ps0Var = oc1Var2.c;
            m21Var.d = true;
            if (m21Var.c) {
                ps0Var.a(m21Var.a, m21Var.b.b());
            }
        }
        oc1Var2.d.clear();
        oc1Var2.g = true;
        this.f.a.removeCallbacksAndMessages(null);
        rf4 rf4Var = this.n;
        if (rf4Var != null) {
            ti4 ti4Var = ((vs0) this.p).b;
            for (q64 q64Var : ti4Var.a) {
                if (q64Var.b == rf4Var) {
                    q64Var.c = true;
                    ti4Var.a.remove(q64Var);
                }
            }
        }
        j13 j13VarA = this.A.a(1);
        this.A = j13VarA;
        j13 j13VarB = j13VarA.b(j13VarA.b);
        this.A = j13VarB;
        j13VarB.q = j13VarB.s;
        this.A.r = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:52:0x00df  */
    /* JADX WARN: Code duplicated, block: B:92:0x017d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0187  */
    /* JADX WARN: Code duplicated, block: B:95:0x0189  */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x0189, please report this as an issue */
    public final void R() {
        int iM;
        boolean z;
        int iB;
        boolean z2;
        int iB2;
        int iM2;
        fw3 fw3Var = this.x;
        fw3 fw3Var2 = this.c;
        gm3 gm3Var = new gm3();
        zz0 zz0Var = gm3Var.a;
        x91 x91Var = fw3Var2.a;
        zz0Var.getClass();
        boolean z3 = false;
        for (int i = 0; i < x91Var.a.size(); i++) {
            zz0Var.a(x91Var.a(i));
        }
        gm3 gm3VarA = gm3Var.a(4, !this.A.b.a()).a(5, j() && !this.A.b.a());
        ps2 ps2VarH = h();
        if (ps2VarH.o()) {
            iM = -1;
        } else {
            int iE = e();
            int iP = P();
            if (iP == 1) {
                iP = 0;
            }
            iM = ps2VarH.m(iE, iP, false);
        }
        gm3 gm3VarA2 = gm3VarA.a(6, (iM != -1) && !this.A.b.a());
        if (this.A.a.o()) {
            z = false;
        } else {
            ps2 ps2VarH2 = h();
            if (ps2VarH2.o()) {
                iM2 = -1;
            } else {
                int iE2 = e();
                int iP2 = P();
                if (iP2 == 1) {
                    iP2 = 0;
                }
                iM2 = ps2VarH2.m(iE2, iP2, false);
            }
            if (!(iM2 != -1)) {
                ps2 ps2VarH3 = h();
                if ((!ps2VarH3.o() && ps2VarH3.j(e(), this.a, 0L).b()) && !j()) {
                    z = false;
                } else if (this.A.b.a()) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (this.A.b.a()) {
                z = true;
            } else {
                z = false;
            }
        }
        gm3 gm3VarA3 = gm3VarA2.a(7, z);
        ps2 ps2VarH4 = h();
        if (ps2VarH4.o()) {
            iB = -1;
        } else {
            int iE3 = e();
            int iP3 = P();
            if (iP3 == 1) {
                iP3 = 0;
            }
            iB = ps2VarH4.b(iE3, iP3, false);
        }
        gm3 gm3VarA4 = gm3VarA3.a(8, (iB != -1) && !this.A.b.a());
        if (!this.A.a.o()) {
            ps2 ps2VarH5 = h();
            if (ps2VarH5.o()) {
                iB2 = -1;
            } else {
                int iE4 = e();
                int iP4 = P();
                if (iP4 == 1) {
                    iP4 = 0;
                }
                iB2 = ps2VarH5.b(iE4, iP4, false);
            }
            if (!(iB2 != -1)) {
                ps2 ps2VarH6 = h();
                if (!ps2VarH6.o() && ps2VarH6.j(e(), this.a, 0L).b()) {
                    ps2 ps2Var = this.A.a;
                    if (!ps2Var.o() && ps2Var.j(e(), this.a, 0L).g) {
                        z2 = this.A.b.a();
                    }
                }
            } else if (this.A.b.a()) {
            }
        }
        gm3 gm3VarA5 = gm3VarA4.a(9, z2).a(10, !this.A.b.a()).a(11, j() && !this.A.b.a());
        if (j() && !this.A.b.a()) {
            z3 = true;
        }
        fw3 fw3Var3 = new fw3(gm3VarA5.a(12, z3).a.b());
        this.x = fw3Var3;
        if (fw3Var3.equals(fw3Var)) {
            return;
        }
        this.i.b(13, new gi0() { // from class: com.snap.camerakit.internal.kh3
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                this.a.H((c74) obj);
            }
        });
    }

    @Override // com.snap.camerakit.internal.zx
    public final long a() {
        if (!this.A.b.a()) {
            return up3.t(l(this.A));
        }
        j13 j13Var = this.A;
        j13Var.a.i(j13Var.b.a, this.k);
        j13 j13Var2 = this.A;
        if (j13Var2.c == -9223372036854775807L) {
            return up3.t(j13Var2.a.j(e(), this.a, 0L).k);
        }
        return up3.t(this.A.c) + up3.t(this.k.e);
    }

    @Override // com.snap.camerakit.internal.zx
    public final void b(int i, long j) {
        ps2 ps2Var = this.A.a;
        if (i < 0 || (!ps2Var.o() && i >= ps2Var.l())) {
            throw new bg1();
        }
        this.s++;
        if (this.A.b.a()) {
            LogInstrumentation.w("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            so4 so4Var = new so4(this.A);
            so4Var.a(1);
            this.g.a(so4Var);
            return;
        }
        int i2 = this.A.e != 1 ? 2 : 1;
        int iE = e();
        j13 j13VarN = n(this.A.a(i2), ps2Var, m(ps2Var, i, j));
        this.h.h.b(3, new ri5(ps2Var, i, up3.e(j))).b();
        u(j13VarN, 0, 1, true, true, 1, l(j13VarN), iE);
    }

    @Override // com.snap.camerakit.internal.zx
    public final int c() {
        if (this.A.b.a()) {
            return this.A.b.b;
        }
        return -1;
    }

    @Override // com.snap.camerakit.internal.zx
    public final int d() {
        if (this.A.b.a()) {
            return this.A.b.c;
        }
        return -1;
    }

    @Override // com.snap.camerakit.internal.zx
    public final int e() {
        int i;
        if (this.A.a.o()) {
            i = this.B;
        } else {
            j13 j13Var = this.A;
            i = j13Var.a.i(j13Var.b.a, this.k).c;
        }
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // com.snap.camerakit.internal.zx
    public final int f() {
        if (this.A.a.o()) {
            return 0;
        }
        j13 j13Var = this.A;
        return j13Var.a.d(j13Var.b.a);
    }

    @Override // com.snap.camerakit.internal.zx
    public final long g() {
        return up3.t(l(this.A));
    }

    @Override // com.snap.camerakit.internal.zx
    public final ps2 h() {
        return this.A.a;
    }

    @Override // com.snap.camerakit.internal.zx
    public final long i() {
        return up3.t(this.A.r);
    }

    @Override // com.snap.camerakit.internal.zx
    public final boolean k() {
        return this.A.b.a();
    }

    public final long l(j13 j13Var) {
        if (j13Var.a.o()) {
            return up3.e(this.C);
        }
        if (j13Var.b.a()) {
            return j13Var.s;
        }
        ps2 ps2Var = j13Var.a;
        i6 i6Var = j13Var.b;
        long j = j13Var.s;
        ps2Var.i(i6Var.a, this.k);
        return j + this.k.e;
    }

    public final Pair m(ps2 ps2Var, int i, long j) {
        if (ps2Var.o()) {
            this.B = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.C = j;
            return null;
        }
        if (i == -1 || i >= ps2Var.l()) {
            i = ps2Var.e(false);
            j = up3.t(ps2Var.j(i, this.a, 0L).k);
        }
        return ps2Var.f(this.a, this.k, i, up3.e(j));
    }

    public final j13 n(j13 j13Var, ps2 ps2Var, Pair pair) {
        List list;
        if (!ps2Var.o() && pair == null) {
            throw new IllegalArgumentException();
        }
        ps2 ps2Var2 = j13Var.a;
        j13 j13VarE = j13Var.e(ps2Var);
        if (ps2Var.o()) {
            i6 i6Var = j13.t;
            long jE = up3.e(this.C);
            ct2 ct2Var = ct2.d;
            so5 so5Var = this.b;
            mk2 mk2Var = u43.b;
            j13 j13VarB = j13VarE.c(i6Var, jE, jE, jE, 0L, ct2Var, so5Var, if5.e).b(i6Var);
            j13VarB.q = j13VarB.s;
            return j13VarB;
        }
        Object obj = j13VarE.b.a;
        int i = up3.a;
        boolean zEquals = obj.equals(pair.first);
        i6 i6Var2 = !zEquals ? new i6(pair.first) : j13VarE.b;
        long jLongValue = ((Long) pair.second).longValue();
        long jE2 = up3.e(a());
        if (!ps2Var2.o()) {
            jE2 -= ps2Var2.i(obj, this.k).e;
        }
        if (!zEquals || jLongValue < jE2) {
            i6 i6Var3 = i6Var2;
            if (i6Var3.a()) {
                throw new IllegalStateException();
            }
            ct2 ct2Var2 = !zEquals ? ct2.d : j13VarE.h;
            so5 so5Var2 = !zEquals ? this.b : j13VarE.i;
            if (zEquals) {
                list = j13VarE.j;
            } else {
                mk2 mk2Var2 = u43.b;
                list = if5.e;
            }
            j13 j13VarB2 = j13VarE.c(i6Var3, jLongValue, jLongValue, jLongValue, 0L, ct2Var2, so5Var2, list).b(i6Var3);
            j13VarB2.q = jLongValue;
            return j13VarB2;
        }
        if (jLongValue == jE2) {
            int iD = ps2Var.d(j13VarE.k.a);
            if (iD != -1 && ps2Var.h(iD, this.k, false).c == ps2Var.i(i6Var2.a, this.k).c) {
                return j13VarE;
            }
            ps2Var.i(i6Var2.a, this.k);
            long jC = i6Var2.a() ? this.k.c(i6Var2.b, i6Var2.c) : this.k.d;
            i6 i6Var4 = i6Var2;
            j13 j13VarB3 = j13VarE.c(i6Var4, j13VarE.s, j13VarE.s, j13VarE.d, jC - j13VarE.s, j13VarE.h, j13VarE.i, j13VarE.j).b(i6Var4);
            j13VarB3.q = jC;
            return j13VarB3;
        }
        i6 i6Var5 = i6Var2;
        if (i6Var5.a()) {
            throw new IllegalStateException();
        }
        long jMax = Math.max(0L, j13VarE.r - (jLongValue - jE2));
        long j = j13VarE.q;
        if (j13VarE.k.equals(j13VarE.b)) {
            j = jLongValue + jMax;
        }
        j13 j13VarC = j13VarE.c(i6Var5, jLongValue, jLongValue, jLongValue, jMax, j13VarE.h, j13VarE.i, j13VarE.j);
        j13VarC.q = j;
        return j13VarC;
    }

    public final void o(final int i) {
        if (this.r != i) {
            this.r = i;
            c76 c76Var = this.h.h;
            c76Var.getClass();
            ix5 ix5VarA = c76.a();
            ix5VarA.a = c76Var.a.obtainMessage(11, i, 0);
            ix5VarA.b();
            this.i.b(8, new gi0() { // from class: com.snap.camerakit.internal.fh3
                @Override // com.snap.camerakit.internal.gi0
                public final void a(Object obj) {
                    ((c74) obj).d(i);
                }
            });
            R();
            this.i.a();
        }
    }

    public final void t(mi1 mi1Var) {
        j13 j13Var = this.A;
        j13 j13VarB = j13Var.b(j13Var.b);
        j13VarB.q = j13VarB.s;
        j13VarB.r = 0L;
        j13 j13VarA = j13VarB.a(1);
        if (mi1Var != null) {
            j13VarA = j13VarA.d(mi1Var);
        }
        j13 j13Var2 = j13VarA;
        this.s++;
        c76 c76Var = this.h.h;
        c76Var.getClass();
        ix5 ix5VarA = c76.a();
        ix5VarA.a = c76Var.a.obtainMessage(6);
        ix5VarA.b();
        u(j13Var2, 0, 1, false, j13Var2.a.o() && !this.A.a.o(), 4, l(j13Var2), -1);
    }

    public final void u(final j13 j13Var, final int i, final int i2, boolean z, boolean z2, final int i3, long j, int i4) {
        int i5;
        Pair pair;
        int i6;
        final jv4 jv4Var;
        boolean z3;
        int i7;
        Object obj;
        jv4 jv4Var2;
        Object obj2;
        int i8;
        long jB;
        long jC;
        long jB2;
        long j2;
        Object obj3;
        jv4 jv4Var3;
        Object obj4;
        int iD;
        j13 j13Var2 = this.A;
        this.A = j13Var;
        boolean zEquals = j13Var2.a.equals(j13Var.a);
        ps2 ps2Var = j13Var2.a;
        ps2 ps2Var2 = j13Var.a;
        int i9 = 0;
        if (ps2Var2.o() && ps2Var.o()) {
            pair = new Pair(Boolean.FALSE, -1);
            i5 = 3;
        } else {
            i5 = 3;
            if (ps2Var2.o() != ps2Var.o()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (ps2Var.j(ps2Var.i(j13Var2.b.a, this.k).c, this.a, 0L).a.equals(ps2Var2.j(ps2Var2.i(j13Var.b.a, this.k).c, this.a, 0L).a)) {
                pair = (z2 && i3 == 0 && j13Var2.b.d < j13Var.b.d) ? new Pair(Boolean.TRUE, 0) : new Pair(Boolean.FALSE, -1);
            } else {
                if (z2 && i3 == 0) {
                    i6 = 1;
                } else if (z2 && i3 == 1) {
                    i6 = 2;
                } else {
                    if (zEquals) {
                        throw new IllegalStateException();
                    }
                    i6 = 3;
                }
                pair = new Pair(Boolean.TRUE, Integer.valueOf(i6));
            }
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        final int iIntValue = ((Integer) pair.second).intValue();
        kq kqVar = this.y;
        if (zBooleanValue) {
            if (j13Var.a.o()) {
                jv4Var = null;
            } else {
                jv4Var = j13Var.a.j(j13Var.a.i(j13Var.b.a, this.k).c, this.a, 0L).b;
            }
            this.z = kq.F;
        } else {
            jv4Var = null;
        }
        if (zBooleanValue || !j13Var2.j.equals(j13Var.j)) {
            kq kqVar2 = this.z;
            kqVar2.getClass();
            hf5 hf5Var = new hf5(kqVar2);
            List list = j13Var.j;
            int i10 = 0;
            while (i10 < list.size()) {
                jt3 jt3Var = (jt3) list.get(i10);
                int i11 = i9;
                while (true) {
                    et3[] et3VarArr = jt3Var.a;
                    if (i11 < et3VarArr.length) {
                        et3VarArr[i11].k0(hf5Var);
                        i11++;
                    }
                }
                i10++;
                i9 = 0;
            }
            this.z = new kq(hf5Var);
            ps2 ps2Var3 = this.A.a;
            jv4 jv4Var4 = ps2Var3.o() ? null : ps2Var3.j(e(), this.a, 0L).b;
            if (jv4Var4 == null) {
                kqVar = this.z;
            } else {
                kq kqVar3 = this.z;
                kqVar3.getClass();
                hf5 hf5Var2 = new hf5(kqVar3);
                kq kqVar4 = jv4Var4.d;
                if (kqVar4 != null) {
                    CharSequence charSequence = kqVar4.a;
                    if (charSequence != null) {
                        hf5Var2.a = charSequence;
                    }
                    CharSequence charSequence2 = kqVar4.b;
                    if (charSequence2 != null) {
                        hf5Var2.b = charSequence2;
                    }
                    CharSequence charSequence3 = kqVar4.c;
                    if (charSequence3 != null) {
                        hf5Var2.c = charSequence3;
                    }
                    CharSequence charSequence4 = kqVar4.d;
                    if (charSequence4 != null) {
                        hf5Var2.d = charSequence4;
                    }
                    CharSequence charSequence5 = kqVar4.e;
                    if (charSequence5 != null) {
                        hf5Var2.e = charSequence5;
                    }
                    CharSequence charSequence6 = kqVar4.f;
                    if (charSequence6 != null) {
                        hf5Var2.f = charSequence6;
                    }
                    CharSequence charSequence7 = kqVar4.g;
                    if (charSequence7 != null) {
                        hf5Var2.g = charSequence7;
                    }
                    Uri uri = kqVar4.h;
                    if (uri != null) {
                        hf5Var2.h = uri;
                    }
                    byte[] bArr = kqVar4.i;
                    if (bArr != null) {
                        Integer num = kqVar4.j;
                        hf5Var2.i = (byte[]) bArr.clone();
                        hf5Var2.j = num;
                    }
                    Uri uri2 = kqVar4.k;
                    if (uri2 != null) {
                        hf5Var2.k = uri2;
                    }
                    Integer num2 = kqVar4.l;
                    if (num2 != null) {
                        hf5Var2.l = num2;
                    }
                    Integer num3 = kqVar4.m;
                    if (num3 != null) {
                        hf5Var2.m = num3;
                    }
                    Integer num4 = kqVar4.n;
                    if (num4 != null) {
                        hf5Var2.n = num4;
                    }
                    Boolean bool = kqVar4.o;
                    if (bool != null) {
                        hf5Var2.o = bool;
                    }
                    Integer num5 = kqVar4.p;
                    if (num5 != null) {
                        hf5Var2.p = num5;
                    }
                    Integer num6 = kqVar4.q;
                    if (num6 != null) {
                        hf5Var2.p = num6;
                    }
                    Integer num7 = kqVar4.r;
                    if (num7 != null) {
                        hf5Var2.q = num7;
                    }
                    Integer num8 = kqVar4.s;
                    if (num8 != null) {
                        hf5Var2.r = num8;
                    }
                    Integer num9 = kqVar4.t;
                    if (num9 != null) {
                        hf5Var2.s = num9;
                    }
                    Integer num10 = kqVar4.u;
                    if (num10 != null) {
                        hf5Var2.t = num10;
                    }
                    Integer num11 = kqVar4.v;
                    if (num11 != null) {
                        hf5Var2.u = num11;
                    }
                    CharSequence charSequence8 = kqVar4.w;
                    if (charSequence8 != null) {
                        hf5Var2.v = charSequence8;
                    }
                    CharSequence charSequence9 = kqVar4.x;
                    if (charSequence9 != null) {
                        hf5Var2.w = charSequence9;
                    }
                    CharSequence charSequence10 = kqVar4.y;
                    if (charSequence10 != null) {
                        hf5Var2.x = charSequence10;
                    }
                    Integer num12 = kqVar4.z;
                    if (num12 != null) {
                        hf5Var2.y = num12;
                    }
                    Integer num13 = kqVar4.A;
                    if (num13 != null) {
                        hf5Var2.z = num13;
                    }
                    CharSequence charSequence11 = kqVar4.B;
                    if (charSequence11 != null) {
                        hf5Var2.A = charSequence11;
                    }
                    CharSequence charSequence12 = kqVar4.C;
                    if (charSequence12 != null) {
                        hf5Var2.B = charSequence12;
                    }
                    CharSequence charSequence13 = kqVar4.D;
                    if (charSequence13 != null) {
                        hf5Var2.C = charSequence13;
                    }
                    Bundle bundle = kqVar4.E;
                    if (bundle != null) {
                        hf5Var2.D = bundle;
                    }
                }
                kqVar = new kq(hf5Var2);
            }
        }
        boolean zEquals2 = kqVar.equals(this.y);
        this.y = kqVar;
        if (!j13Var2.a.equals(j13Var.a)) {
            this.i.b(0, new gi0() { // from class: com.snap.camerakit.internal.xg3
                @Override // com.snap.camerakit.internal.gi0
                public final void a(Object obj5) {
                    c74 c74Var = (c74) obj5;
                    c74Var.M(j13Var.a, i);
                }
            });
        }
        if (z2) {
            dy1 dy1Var = new dy1();
            if (j13Var2.a.o()) {
                i7 = i4;
                obj = null;
                jv4Var2 = null;
                obj2 = null;
                i8 = -1;
            } else {
                Object obj5 = j13Var2.b.a;
                j13Var2.a.i(obj5, dy1Var);
                int i12 = dy1Var.c;
                int iD2 = j13Var2.a.d(obj5);
                obj2 = obj5;
                obj = j13Var2.a.j(i12, this.a, 0L).a;
                i7 = i12;
                i8 = iD2;
                jv4Var2 = this.a.b;
            }
            if (i3 == 0) {
                jB = dy1Var.e + dy1Var.d;
                if (j13Var2.b.a()) {
                    i6 i6Var = j13Var2.b;
                    jC = dy1Var.c(i6Var.b, i6Var.c);
                    jB2 = B(j13Var2);
                    long j3 = jB2;
                    j2 = jC;
                    jB = j3;
                } else {
                    if (j13Var2.b.e != -1 && this.A.b.a()) {
                        jB = B(this.A);
                    }
                    j2 = jB;
                }
            } else if (j13Var2.b.a()) {
                jC = j13Var2.s;
                jB2 = B(j13Var2);
                long j4 = jB2;
                j2 = jC;
                jB = j4;
            } else {
                jB = dy1Var.e + j13Var2.s;
                j2 = jB;
            }
            long jT = up3.t(j2);
            long jT2 = up3.t(jB);
            i6 i6Var2 = j13Var2.b;
            final dt4 dt4Var = new dt4(obj, i7, jv4Var2, obj2, i8, jT, jT2, i6Var2.b, i6Var2.c);
            int iE = e();
            if (this.A.a.o()) {
                obj3 = null;
                jv4Var3 = null;
                obj4 = null;
                iD = -1;
            } else {
                j13 j13Var3 = this.A;
                Object obj6 = j13Var3.b.a;
                j13Var3.a.i(obj6, this.k);
                iD = this.A.a.d(obj6);
                obj4 = obj6;
                obj3 = this.A.a.j(iE, this.a, 0L).a;
                jv4Var3 = this.a.b;
            }
            long jT3 = up3.t(j);
            long jT4 = this.A.b.a() ? up3.t(B(this.A)) : jT3;
            i6 i6Var3 = this.A.b;
            final dt4 dt4Var2 = new dt4(obj3, iE, jv4Var3, obj4, iD, jT3, jT4, i6Var3.b, i6Var3.c);
            this.i.b(11, new gi0() { // from class: com.snap.camerakit.internal.qh3
                @Override // com.snap.camerakit.internal.gi0
                public final void a(Object obj7) {
                    th3.q(i3, dt4Var, dt4Var2, (c74) obj7);
                }
            });
        }
        if (zBooleanValue) {
            oc1 oc1Var = this.i;
            gi0 gi0Var = new gi0() { // from class: com.snap.camerakit.internal.rh3
                @Override // com.snap.camerakit.internal.gi0
                public final void a(Object obj7) {
                    ((c74) obj7).g(jv4Var, iIntValue);
                }
            };
            z3 = true;
            oc1Var.b(1, gi0Var);
        } else {
            z3 = true;
        }
        if (j13Var2.f != j13Var.f) {
            this.i.b(10, new gi0() { // from class: com.snap.camerakit.internal.sh3
                @Override // com.snap.camerakit.internal.gi0
                public final void a(Object obj7) {
                    th3.x(j13Var, (c74) obj7);
                }
            });
            if (j13Var.f != null) {
                this.i.b(10, new gi0() { // from class: com.snap.camerakit.internal.yg3
                    @Override // com.snap.camerakit.internal.gi0
                    public final void a(Object obj7) {
                        ((c74) obj7).s(j13Var.f);
                    }
                });
            }
        }
        so5 so5Var = j13Var2.i;
        so5 so5Var2 = j13Var.i;
        if (so5Var != so5Var2) {
            ve5 ve5Var = this.e;
            hn3 hn3Var = so5Var2.e;
            ((lx3) ve5Var).getClass();
            final by3 by3Var = new by3(j13Var.i.c);
            this.i.b(2, new gi0() { // from class: com.snap.camerakit.internal.zg3
                @Override // com.snap.camerakit.internal.gi0
                public final void a(Object obj7) {
                    c74 c74Var = (c74) obj7;
                    c74Var.r(j13Var.h, by3Var);
                }
            });
            this.i.b(2, new gi0() { // from class: com.snap.camerakit.internal.ah3
                @Override // com.snap.camerakit.internal.gi0
                public final void a(Object obj7) {
                    ((c74) obj7).h(j13Var.i.d);
                }
            });
        }
        if (!zEquals2) {
            final kq kqVar5 = this.y;
            this.i.b(14, new gi0() { // from class: com.snap.camerakit.internal.bh3
                @Override // com.snap.camerakit.internal.gi0
                public final void a(Object obj7) {
                    ((c74) obj7).k(kqVar5);
                }
            });
        }
        if (j13Var2.g != j13Var.g) {
            this.i.b(i5, new gi0() { // from class: com.snap.camerakit.internal.ch3
                @Override // com.snap.camerakit.internal.gi0
                public final void a(Object obj7) {
                    th3.I(j13Var, (c74) obj7);
                }
            });
        }
        if (j13Var2.e != j13Var.e || j13Var2.l != j13Var.l) {
            this.i.b(-1, new gi0() { // from class: com.snap.camerakit.internal.dh3
                @Override // com.snap.camerakit.internal.gi0
                public final void a(Object obj7) {
                    j13 j13Var4 = j13Var;
                    ((c74) obj7).K(j13Var4.e, j13Var4.l);
                }
            });
        }
        if (j13Var2.e != j13Var.e) {
            this.i.b(4, new gi0() { // from class: com.snap.camerakit.internal.ih3
                @Override // com.snap.camerakit.internal.gi0
                public final void a(Object obj7) {
                    ((c74) obj7).a(j13Var.e);
                }
            });
        }
        if (j13Var2.l != j13Var.l) {
            this.i.b(5, new gi0() { // from class: com.snap.camerakit.internal.lh3
                @Override // com.snap.camerakit.internal.gi0
                public final void a(Object obj7) {
                    c74 c74Var = (c74) obj7;
                    c74Var.e(i2, j13Var.l);
                }
            });
        }
        if (j13Var2.m != j13Var.m) {
            this.i.b(6, new gi0() { // from class: com.snap.camerakit.internal.mh3
                @Override // com.snap.camerakit.internal.gi0
                public final void a(Object obj7) {
                    ((c74) obj7).c(j13Var.m);
                }
            });
        }
        if (((j13Var2.e == 3 && j13Var2.l && j13Var2.m == 0) ? z3 : false) != ((j13Var.e == 3 && j13Var.l && j13Var.m == 0) ? z3 : false)) {
            this.i.b(7, new gi0() { // from class: com.snap.camerakit.internal.nh3
                @Override // com.snap.camerakit.internal.gi0
                public final void a(Object obj7) {
                    th3.M(j13Var, (c74) obj7);
                }
            });
        }
        if (!j13Var2.n.equals(j13Var.n)) {
            this.i.b(12, new gi0() { // from class: com.snap.camerakit.internal.oh3
                @Override // com.snap.camerakit.internal.gi0
                public final void a(Object obj7) {
                    ((c74) obj7).m(j13Var.n);
                }
            });
        }
        if (z) {
            this.i.b(-1, new gi0() { // from class: com.snap.camerakit.internal.ph3
                @Override // com.snap.camerakit.internal.gi0
                public final void a(Object obj7) {
                    ((c74) obj7).b();
                }
            });
        }
        R();
        this.i.a();
        if (j13Var2.o != j13Var.o) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                ((js1) it.next()).getClass();
            }
        }
        if (j13Var2.p != j13Var.p) {
            Iterator it2 = this.j.iterator();
            while (it2.hasNext()) {
                le2.q(((ju1) ((js1) it2.next())).a);
            }
        }
    }

    public final void y(c74 c74Var) {
        oc1 oc1Var = this.i;
        if (oc1Var.g) {
            return;
        }
        c74Var.getClass();
        oc1Var.d.add(new m21(c74Var));
    }

    public final void z(so4 so4Var) {
        int i = this.s - so4Var.c;
        this.s = i;
        boolean z = true;
        if (so4Var.d) {
            this.t = so4Var.e;
            this.u = true;
        }
        if (so4Var.f) {
            this.v = so4Var.g;
        }
        if (i == 0) {
            ps2 ps2Var = so4Var.b.a;
            if (!this.A.a.o() && ps2Var.o()) {
                this.B = -1;
                this.C = 0L;
            }
            if (!ps2Var.o()) {
                List listAsList = Arrays.asList(((hx5) ps2Var).h);
                if (listAsList.size() != this.l.size()) {
                    throw new IllegalStateException();
                }
                for (int i2 = 0; i2 < listAsList.size(); i2++) {
                    ((q63) this.l.get(i2)).b = (ps2) listAsList.get(i2);
                }
            }
            long j = -9223372036854775807L;
            if (this.u) {
                if (so4Var.b.b.equals(this.A.b) && so4Var.b.d == this.A.s) {
                    z = false;
                }
                if (z) {
                    if (ps2Var.o() || so4Var.b.b.a()) {
                        j = so4Var.b.d;
                    } else {
                        j13 j13Var = so4Var.b;
                        i6 i6Var = j13Var.b;
                        long j2 = j13Var.d;
                        ps2Var.i(i6Var.a, this.k);
                        j = j2 + this.k.e;
                    }
                }
            } else {
                z = false;
            }
            long j3 = j;
            this.u = false;
            u(so4Var.b, 1, this.v, false, z, this.t, j3, -1);
        }
    }
}
