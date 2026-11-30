package com.snap.camerakit.internal;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rf4 implements gj4, r03, ya4, nb0, gh5 {
    public final dn5 a;
    public final dy1 b;
    public final di2 c;
    public final n34 d;
    public final SparseArray e;
    public oc1 f;
    public zx g;
    public c76 h;
    public boolean i;

    public rf4(dn5 dn5Var) {
        dn5Var.getClass();
        this.a = dn5Var;
        int i = up3.a;
        Looper looperMyLooper = Looper.myLooper();
        this.f = new oc1(new CopyOnWriteArraySet(), looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, dn5Var, new ps0() { // from class: com.snap.camerakit.internal.cf4
            @Override // com.snap.camerakit.internal.ps0
            public final void a(Object obj, x91 x91Var) {
                rf4.v0((qz4) obj, x91Var);
            }
        });
        dy1 dy1Var = new dy1();
        this.b = dy1Var;
        this.c = new di2();
        this.d = new n34(dy1Var);
        this.e = new SparseArray();
    }

    public static /* synthetic */ void A0(rp4 rp4Var, th4 th4Var, cc1 cc1Var, qz4 qz4Var) {
        qz4Var.I();
        qz4Var.X();
        qz4Var.f0();
    }

    public static /* synthetic */ void E0(rp4 rp4Var, String str, long j, long j2, qz4 qz4Var) {
        qz4Var.D();
        qz4Var.w();
        qz4Var.i();
    }

    public static /* synthetic */ void K0(rp4 rp4Var, xm xmVar, qz4 qz4Var) {
        qz4Var.G();
        qz4Var.p();
    }

    public static /* synthetic */ void R0(rp4 rp4Var, xm xmVar, qz4 qz4Var) {
        qz4Var.v();
        qz4Var.P();
    }

    public static /* synthetic */ void X(rp4 rp4Var, int i, dt4 dt4Var, dt4 dt4Var2, qz4 qz4Var) {
        qz4Var.L();
        qz4Var.g0();
    }

    public static /* synthetic */ void b0(rp4 rp4Var, xm xmVar, qz4 qz4Var) {
        qz4Var.g();
        qz4Var.p();
    }

    public static /* synthetic */ void i0(rp4 rp4Var, th4 th4Var, cc1 cc1Var, qz4 qz4Var) {
        qz4Var.B();
        qz4Var.E();
        qz4Var.f0();
    }

    public static /* synthetic */ void j0(rp4 rp4Var, in4 in4Var, qz4 qz4Var) {
        qz4Var.W();
        int i = in4Var.a;
        qz4Var.c();
    }

    public static /* synthetic */ void r0(rp4 rp4Var, String str, long j, long j2, qz4 qz4Var) {
        qz4Var.Z();
        qz4Var.j();
        qz4Var.i();
    }

    public static /* synthetic */ void u0(rp4 rp4Var, boolean z, qz4 qz4Var) {
        qz4Var.s();
        qz4Var.M();
    }

    public static /* synthetic */ void v0(qz4 qz4Var, x91 x91Var) {
    }

    public static /* synthetic */ void z0(rp4 rp4Var, xm xmVar, qz4 qz4Var) {
        qz4Var.t();
        qz4Var.P();
    }

    @Override // com.snap.camerakit.internal.r03
    public final void A(final th4 th4Var, final cc1 cc1Var) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1010, new gi0() { // from class: com.snap.camerakit.internal.re4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rf4.i0(rp4VarP0, th4Var, cc1Var, (qz4) obj);
            }
        });
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void B(final th4 th4Var, final cc1 cc1Var) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1022, new gi0() { // from class: com.snap.camerakit.internal.rd4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rf4.A0(rp4VarP0, th4Var, cc1Var, (qz4) obj);
            }
        });
    }

    @Override // com.snap.camerakit.internal.r03
    public final void C(final int i, final long j, final long j2) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1012, new gi0() { // from class: com.snap.camerakit.internal.pd4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarP0;
                int i2 = i;
                long j3 = j;
                long j4 = j2;
                ((qz4) obj).Q();
            }
        });
    }

    @Override // com.snap.camerakit.internal.r03
    public final void D(final xm xmVar) {
        final rp4 rp4VarO = O(this.d.e);
        W(rp4VarO, 1014, new gi0() { // from class: com.snap.camerakit.internal.od4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rf4.b0(rp4VarO, xmVar, (qz4) obj);
            }
        });
    }

    @Override // com.snap.camerakit.internal.nb0
    public final void E(int i, i6 i6Var, final k55 k55Var) {
        final rp4 rp4VarN = N(i, i6Var);
        W(rp4VarN, 1004, new gi0() { // from class: com.snap.camerakit.internal.ff4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarN;
                k55 k55Var2 = k55Var;
                ((qz4) obj).h();
            }
        });
    }

    @Override // com.snap.camerakit.internal.gj4
    public final void F(final float f) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1019, new gi0() { // from class: com.snap.camerakit.internal.te4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarP0;
                float f2 = f;
                ((qz4) obj).b0();
            }
        });
    }

    @Override // com.snap.camerakit.internal.r03
    public final void G(final String str, final long j, final long j2) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1009, new gi0() { // from class: com.snap.camerakit.internal.sd4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rf4.r0(rp4VarP0, str, j2, j, (qz4) obj);
            }
        });
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void H(final String str, final long j, final long j2) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1021, new gi0() { // from class: com.snap.camerakit.internal.ud4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rf4.E0(rp4VarP0, str, j2, j, (qz4) obj);
            }
        });
    }

    @Override // com.snap.camerakit.internal.c74
    public final void I(final boolean z) {
        final rp4 rp4VarI0 = I0();
        W(rp4VarI0, 7, new gi0() { // from class: com.snap.camerakit.internal.ke4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarI0;
                boolean z2 = z;
                ((qz4) obj).R();
            }
        });
    }

    public final rp4 I0() {
        return O(this.d.d);
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void J(final int i, final long j) {
        final rp4 rp4VarO = O(this.d.e);
        W(rp4VarO, 1023, new gi0() { // from class: com.snap.camerakit.internal.ve4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarO;
                int i2 = i;
                long j2 = j;
                ((qz4) obj).n();
            }
        });
    }

    @Override // com.snap.camerakit.internal.c74
    public final void K(final int i, final boolean z) {
        final rp4 rp4VarI0 = I0();
        W(rp4VarI0, -1, new gi0() { // from class: com.snap.camerakit.internal.ze4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarI0;
                boolean z2 = z;
                int i2 = i;
                ((qz4) obj).H();
            }
        });
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void L(final Object obj, final long j) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1027, new gi0() { // from class: com.snap.camerakit.internal.le4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj2) {
                rp4 rp4Var = rp4VarP0;
                Object obj3 = obj;
                long j2 = j;
                ((qz4) obj2).a();
            }
        });
    }

    @Override // com.snap.camerakit.internal.c74
    public final void M(ps2 ps2Var, final int i) {
        n34 n34Var = this.d;
        zx zxVar = this.g;
        zxVar.getClass();
        n34Var.d = n34.a(zxVar, n34Var.b, n34Var.e, n34Var.a);
        n34Var.b(zxVar.h());
        final rp4 rp4VarI0 = I0();
        W(rp4VarI0, 0, new gi0() { // from class: com.snap.camerakit.internal.je4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarI0;
                int i2 = i;
                ((qz4) obj).A();
            }
        });
    }

    public final rp4 N(int i, i6 i6Var) {
        this.g.getClass();
        if (i6Var != null) {
            return ((ps2) this.d.c.get(i6Var)) != null ? O(i6Var) : P(ps2.a, i, i6Var);
        }
        ps2 ps2VarH = this.g.h();
        if (i >= ps2VarH.l()) {
            ps2VarH = ps2.a;
        }
        return P(ps2VarH, i, null);
    }

    public final rp4 O(i6 i6Var) {
        this.g.getClass();
        ps2 ps2Var = i6Var == null ? null : (ps2) this.d.c.get(i6Var);
        if (i6Var != null && ps2Var != null) {
            return P(ps2Var, ps2Var.i(i6Var.a, this.b).c, i6Var);
        }
        int iE = this.g.e();
        ps2 ps2VarH = this.g.h();
        if (iE >= ps2VarH.l()) {
            ps2VarH = ps2.a;
        }
        return P(ps2VarH, iE, null);
    }

    public final rp4 P(ps2 ps2Var, int i, i6 i6Var) {
        i6 i6Var2 = ps2Var.o() ? null : i6Var;
        this.a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = ps2Var.equals(this.g.h()) && i == this.g.e();
        long jT = 0;
        if (i6Var2 == null || !i6Var2.a()) {
            if (z) {
                jT = this.g.a();
            } else if (!ps2Var.o()) {
                jT = up3.t(ps2Var.j(i, this.c, 0L).k);
            }
        } else if (z && this.g.c() == i6Var2.b && this.g.d() == i6Var2.c) {
            jT = this.g.g();
        }
        return new rp4(jElapsedRealtime, ps2Var, i, i6Var2, jT, this.g.h(), this.g.e(), this.d.d, this.g.g(), this.g.i());
    }

    public final rp4 P0() {
        return O(this.d.f);
    }

    public final void Q(final zx zxVar, Looper looper) {
        if (this.g != null && !this.d.b.isEmpty()) {
            throw new IllegalStateException();
        }
        this.g = zxVar;
        this.h = this.a.a(looper, null);
        oc1 oc1Var = this.f;
        this.f = new oc1(oc1Var.d, looper, oc1Var.a, new ps0() { // from class: com.snap.camerakit.internal.jf4
            @Override // com.snap.camerakit.internal.ps0
            public final void a(Object obj, x91 x91Var) {
                this.a.R(zxVar, (qz4) obj, x91Var);
            }
        });
    }

    public final void R(zx zxVar, qz4 qz4Var, x91 x91Var) {
        SparseArray sparseArray = this.e;
        SparseArray sparseArray2 = new SparseArray(x91Var.a.size());
        for (int i = 0; i < x91Var.a.size(); i++) {
            int iA = x91Var.a(i);
            rp4 rp4Var = (rp4) sparseArray.get(iA);
            rp4Var.getClass();
            sparseArray2.append(iA, rp4Var);
        }
        qz4Var.q();
    }

    public final void S0() {
        if (this.i) {
            return;
        }
        final rp4 rp4VarI0 = I0();
        this.i = true;
        W(rp4VarI0, -1, new gi0() { // from class: com.snap.camerakit.internal.md4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarI0;
                ((qz4) obj).J();
            }
        });
    }

    public final void T0() {
        c76 c76Var = this.h;
        if (c76Var == null) {
            throw new IllegalStateException();
        }
        c76Var.a.post(new Runnable() { // from class: com.snap.camerakit.internal.xd4
            @Override // java.lang.Runnable
            public final void run() {
                this.a.U0();
            }
        });
    }

    public final void U0() {
        final rp4 rp4VarI0 = I0();
        W(rp4VarI0, 1036, new gi0() { // from class: com.snap.camerakit.internal.gf4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarI0;
                ((qz4) obj).Y();
            }
        });
        oc1 oc1Var = this.f;
        for (m21 m21Var : oc1Var.d) {
            ps0 ps0Var = oc1Var.c;
            m21Var.d = true;
            if (m21Var.c) {
                ps0Var.a(m21Var.a, m21Var.b.b());
            }
        }
        oc1Var.d.clear();
        oc1Var.g = true;
    }

    public final void W(rp4 rp4Var, int i, gi0 gi0Var) {
        this.e.put(i, rp4Var);
        oc1 oc1Var = this.f;
        oc1Var.b(i, gi0Var);
        oc1Var.a();
    }

    @Override // com.snap.camerakit.internal.r03
    public final void a(final long j) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1011, new gi0() { // from class: com.snap.camerakit.internal.ae4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarP0;
                long j2 = j;
                ((qz4) obj).a0();
            }
        });
    }

    @Override // com.snap.camerakit.internal.r03
    public final void b(final String str) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1013, new gi0() { // from class: com.snap.camerakit.internal.pe4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarP0;
                String str2 = str;
                ((qz4) obj).r();
            }
        });
    }

    @Override // com.snap.camerakit.internal.c74
    public final void c(final int i) {
        final rp4 rp4VarI0 = I0();
        W(rp4VarI0, 6, new gi0() { // from class: com.snap.camerakit.internal.be4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarI0;
                int i2 = i;
                ((qz4) obj).C();
            }
        });
    }

    @Override // com.snap.camerakit.internal.c74
    public final void d(final int i) {
        final rp4 rp4VarI0 = I0();
        W(rp4VarI0, 8, new gi0() { // from class: com.snap.camerakit.internal.me4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarI0;
                int i2 = i;
                ((qz4) obj).e();
            }
        });
    }

    @Override // com.snap.camerakit.internal.gj4, com.snap.camerakit.internal.c74
    public final void e(final int i, final boolean z) {
        final rp4 rp4VarI0 = I0();
        W(rp4VarI0, 5, new gi0() { // from class: com.snap.camerakit.internal.we4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarI0;
                boolean z2 = z;
                int i2 = i;
                ((qz4) obj).k();
            }
        });
    }

    @Override // com.snap.camerakit.internal.gj4, com.snap.camerakit.internal.c74
    public final void f(final fw3 fw3Var) {
        final rp4 rp4VarI0 = I0();
        W(rp4VarI0, 13, new gi0() { // from class: com.snap.camerakit.internal.ce4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarI0;
                fw3 fw3Var2 = fw3Var;
                ((qz4) obj).F();
            }
        });
    }

    @Override // com.snap.camerakit.internal.gj4, com.snap.camerakit.internal.c74
    public final void g(final jv4 jv4Var, final int i) {
        final rp4 rp4VarI0 = I0();
        W(rp4VarI0, 1, new gi0() { // from class: com.snap.camerakit.internal.wd4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarI0;
                jv4 jv4Var2 = jv4Var;
                int i2 = i;
                ((qz4) obj).d();
            }
        });
    }

    @Override // com.snap.camerakit.internal.gj4, com.snap.camerakit.internal.c74
    public final void h(final a92 a92Var) {
        final rp4 rp4VarI0 = I0();
        W(rp4VarI0, 2, new gi0() { // from class: com.snap.camerakit.internal.qd4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarI0;
                a92 a92Var2 = a92Var;
                ((qz4) obj).u();
            }
        });
    }

    @Override // com.snap.camerakit.internal.gj4
    public final void i(final in4 in4Var) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1028, new gi0() { // from class: com.snap.camerakit.internal.af4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rf4.j0(rp4VarP0, in4Var, (qz4) obj);
            }
        });
    }

    @Override // com.snap.camerakit.internal.gj4, com.snap.camerakit.internal.c74
    public final void j(final dt4 dt4Var, final dt4 dt4Var2, final int i) {
        if (i == 1) {
            this.i = false;
        }
        n34 n34Var = this.d;
        zx zxVar = this.g;
        zxVar.getClass();
        n34Var.d = n34.a(zxVar, n34Var.b, n34Var.e, n34Var.a);
        final rp4 rp4VarI0 = I0();
        W(rp4VarI0, 11, new gi0() { // from class: com.snap.camerakit.internal.ge4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rf4.X(rp4VarI0, i, dt4Var, dt4Var2, (qz4) obj);
            }
        });
    }

    @Override // com.snap.camerakit.internal.gj4, com.snap.camerakit.internal.c74
    public final void k(final kq kqVar) {
        final rp4 rp4VarI0 = I0();
        W(rp4VarI0, 14, new gi0() { // from class: com.snap.camerakit.internal.se4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarI0;
                kq kqVar2 = kqVar;
                ((qz4) obj).U();
            }
        });
    }

    @Override // com.snap.camerakit.internal.gj4, com.snap.camerakit.internal.r03
    public final void l(final boolean z) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1017, new gi0() { // from class: com.snap.camerakit.internal.de4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarP0;
                boolean z2 = z;
                ((qz4) obj).N();
            }
        });
    }

    @Override // com.snap.camerakit.internal.c74
    public final void m(final hb3 hb3Var) {
        final rp4 rp4VarI0 = I0();
        W(rp4VarI0, 12, new gi0() { // from class: com.snap.camerakit.internal.ue4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarI0;
                hb3 hb3Var2 = hb3Var;
                ((qz4) obj).m();
            }
        });
    }

    @Override // com.snap.camerakit.internal.gj4
    public final void n(final int i, final int i2) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1029, new gi0() { // from class: com.snap.camerakit.internal.ie4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarP0;
                int i3 = i;
                int i4 = i2;
                ((qz4) obj).e0();
            }
        });
    }

    @Override // com.snap.camerakit.internal.nb0
    public final void o(int i, i6 i6Var, final t66 t66Var, final k55 k55Var) {
        final rp4 rp4VarN = N(i, i6Var);
        W(rp4VarN, 1002, new gi0() { // from class: com.snap.camerakit.internal.nd4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarN;
                t66 t66Var2 = t66Var;
                k55 k55Var2 = k55Var;
                ((qz4) obj).d0();
            }
        });
    }

    @Override // com.snap.camerakit.internal.nb0
    public final void p(int i, i6 i6Var, final t66 t66Var, final k55 k55Var) {
        final rp4 rp4VarN = N(i, i6Var);
        W(rp4VarN, 1000, new gi0() { // from class: com.snap.camerakit.internal.hf4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarN;
                t66 t66Var2 = t66Var;
                k55 k55Var2 = k55Var;
                ((qz4) obj).O();
            }
        });
    }

    @Override // com.snap.camerakit.internal.nb0
    public final void q(int i, i6 i6Var, final t66 t66Var, final k55 k55Var) {
        final rp4 rp4VarN = N(i, i6Var);
        W(rp4VarN, Constants.LOGIN_CALLED_FOR_RESULT, new gi0() { // from class: com.snap.camerakit.internal.if4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarN;
                t66 t66Var2 = t66Var;
                k55 k55Var2 = k55Var;
                ((qz4) obj).K();
            }
        });
    }

    @Override // com.snap.camerakit.internal.c74
    public final void r(final ct2 ct2Var, final by3 by3Var) {
        final rp4 rp4VarI0 = I0();
        W(rp4VarI0, 2, new gi0() { // from class: com.snap.camerakit.internal.fe4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarI0;
                ct2 ct2Var2 = ct2Var;
                by3 by3Var2 = by3Var;
                ((qz4) obj).V();
            }
        });
    }

    @Override // com.snap.camerakit.internal.c74
    public final void s(final lr2 lr2Var) {
        kj2 kj2Var;
        final rp4 rp4VarO = (!(lr2Var instanceof mi1) || (kj2Var = ((mi1) lr2Var).h) == null) ? null : O(new i6(kj2Var));
        if (rp4VarO == null) {
            rp4VarO = I0();
        }
        W(rp4VarO, 10, new gi0() { // from class: com.snap.camerakit.internal.zd4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarO;
                lr2 lr2Var2 = lr2Var;
                ((qz4) obj).o();
            }
        });
    }

    @Override // com.snap.camerakit.internal.r03
    public final void t(final xm xmVar) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1008, new gi0() { // from class: com.snap.camerakit.internal.yd4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rf4.z0(rp4VarP0, xmVar, (qz4) obj);
            }
        });
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void u(final xm xmVar) {
        final rp4 rp4VarO = O(this.d.e);
        W(rp4VarO, 1025, new gi0() { // from class: com.snap.camerakit.internal.bf4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rf4.K0(rp4VarO, xmVar, (qz4) obj);
            }
        });
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void v(final xm xmVar) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1020, new gi0() { // from class: com.snap.camerakit.internal.ye4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rf4.R0(rp4VarP0, xmVar, (qz4) obj);
            }
        });
    }

    @Override // com.snap.camerakit.internal.r03
    public final void w(final Exception exc) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1018, new gi0() { // from class: com.snap.camerakit.internal.he4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarP0;
                Exception exc2 = exc;
                ((qz4) obj).x();
            }
        });
    }

    public final void w0(final int i, final long j, final long j2) {
        Object next;
        Object obj;
        i6 i6Var;
        n34 n34Var = this.d;
        if (n34Var.b.isEmpty()) {
            i6Var = null;
        } else {
            u43 u43Var = n34Var.b;
            if (u43Var == null) {
                Iterator<E> it = u43Var.iterator();
                do {
                    next = it.next();
                } while (it.hasNext());
                obj = next;
            } else {
                if (u43Var.isEmpty()) {
                    throw new NoSuchElementException();
                }
                obj = u43Var.get(u43Var.size() - 1);
            }
            i6Var = (i6) obj;
        }
        final rp4 rp4VarO = O(i6Var);
        W(rp4VarO, 1006, new gi0() { // from class: com.snap.camerakit.internal.df4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj2) {
                rp4 rp4Var = rp4VarO;
                int i2 = i;
                long j3 = j;
                long j4 = j2;
                ((qz4) obj2).T();
            }
        });
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void x(final Exception exc) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1038, new gi0() { // from class: com.snap.camerakit.internal.oe4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarP0;
                Exception exc2 = exc;
                ((qz4) obj).z();
            }
        });
    }

    @Override // com.snap.camerakit.internal.nb0
    public final void y(int i, i6 i6Var, final t66 t66Var, final k55 k55Var, final IOException iOException, final boolean z) {
        final rp4 rp4VarN = N(i, i6Var);
        W(rp4VarN, 1003, new gi0() { // from class: com.snap.camerakit.internal.ef4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarN;
                t66 t66Var2 = t66Var;
                k55 k55Var2 = k55Var;
                IOException iOException2 = iOException;
                boolean z2 = z;
                ((qz4) obj).f();
            }
        });
    }

    @Override // com.snap.camerakit.internal.r03
    public final void z(final Exception exc) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1037, new gi0() { // from class: com.snap.camerakit.internal.td4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarP0;
                Exception exc2 = exc;
                ((qz4) obj).l();
            }
        });
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void a(final String str) {
        final rp4 rp4VarP0 = P0();
        W(rp4VarP0, 1024, new gi0() { // from class: com.snap.camerakit.internal.ee4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarP0;
                String str2 = str;
                ((qz4) obj).y();
            }
        });
    }

    @Override // com.snap.camerakit.internal.c74
    public final void b() {
        final rp4 rp4VarI0 = I0();
        W(rp4VarI0, -1, new gi0() { // from class: com.snap.camerakit.internal.ne4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarI0;
                ((qz4) obj).b();
            }
        });
    }

    @Override // com.snap.camerakit.internal.ya4
    public final void d(final int i, final long j) {
        final rp4 rp4VarO = O(this.d.e);
        W(rp4VarO, 1026, new gi0() { // from class: com.snap.camerakit.internal.xe4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarO;
                long j2 = j;
                int i2 = i;
                ((qz4) obj).S();
            }
        });
    }

    @Override // com.snap.camerakit.internal.gj4, com.snap.camerakit.internal.c74
    public final void a(final boolean z) {
        final rp4 rp4VarI0 = I0();
        W(rp4VarI0, 3, new gi0() { // from class: com.snap.camerakit.internal.vd4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rf4.u0(rp4VarI0, z, (qz4) obj);
            }
        });
    }

    @Override // com.snap.camerakit.internal.gj4, com.snap.camerakit.internal.c74
    public final void a(final int i) {
        final rp4 rp4VarI0 = I0();
        W(rp4VarI0, 4, new gi0() { // from class: com.snap.camerakit.internal.qe4
            @Override // com.snap.camerakit.internal.gi0
            public final void a(Object obj) {
                rp4 rp4Var = rp4VarI0;
                int i2 = i;
                ((qz4) obj).c0();
            }
        });
    }
}
