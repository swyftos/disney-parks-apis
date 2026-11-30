package androidx.media3.exoplayer;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class l1 {
    public final b7.c0 a;
    public final Object b;
    public final b7.b1[] c;
    public final long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public m1 h;
    public boolean i;
    private final boolean[] j;
    private final i2[] k;
    private final e7.x l;
    private final d2 m;
    private l1 n;
    private b7.l1 o;
    private e7.y p;
    private long q;

    interface a {
        l1 a(m1 m1Var, long j);
    }

    public l1(i2[] i2VarArr, long j, e7.x xVar, f7.b bVar, d2 d2Var, m1 m1Var, e7.y yVar, long j2) {
        this.k = i2VarArr;
        this.q = j;
        this.l = xVar;
        this.m = d2Var;
        b7.d0.b bVar2 = m1Var.a;
        this.b = bVar2.a;
        this.h = m1Var;
        this.d = j2;
        this.o = b7.l1.d;
        this.p = yVar;
        this.c = new b7.b1[i2VarArr.length];
        this.j = new boolean[i2VarArr.length];
        this.a = f(bVar2, d2Var, bVar, m1Var.b, m1Var.d, m1Var.f);
    }

    private void c(b7.b1[] b1VarArr) {
        int i = 0;
        while (true) {
            i2[] i2VarArr = this.k;
            if (i >= i2VarArr.length) {
                return;
            }
            if (i2VarArr[i].getTrackType() == -2 && this.p.c(i)) {
                b1VarArr[i] = new b7.s();
            }
            i++;
        }
    }

    private static b7.c0 f(b7.d0.b bVar, d2 d2Var, f7.b bVar2, long j, long j2, boolean z) {
        b7.c0 c0VarH = d2Var.h(bVar, bVar2, j);
        return j2 != -9223372036854775807L ? new b7.e(c0VarH, !z, 0L, j2) : c0VarH;
    }

    private void g() {
        if (!u()) {
            return;
        }
        int i = 0;
        while (true) {
            e7.y yVar = this.p;
            if (i >= yVar.a) {
                return;
            }
            boolean zC = yVar.c(i);
            e7.r rVar = this.p.c[i];
            if (zC && rVar != null) {
                rVar.disable();
            }
            i++;
        }
    }

    private void h(b7.b1[] b1VarArr) {
        int i = 0;
        while (true) {
            i2[] i2VarArr = this.k;
            if (i >= i2VarArr.length) {
                return;
            }
            if (i2VarArr[i].getTrackType() == -2) {
                b1VarArr[i] = null;
            }
            i++;
        }
    }

    private void i() {
        if (!u()) {
            return;
        }
        int i = 0;
        while (true) {
            e7.y yVar = this.p;
            if (i >= yVar.a) {
                return;
            }
            boolean zC = yVar.c(i);
            e7.r rVar = this.p.c[i];
            if (zC && rVar != null) {
                rVar.enable();
            }
            i++;
        }
    }

    private boolean u() {
        return this.n == null;
    }

    private static void y(d2 d2Var, b7.c0 c0Var) {
        try {
            if (c0Var instanceof b7.e) {
                d2Var.z(((b7.e) c0Var).a);
            } else {
                d2Var.z(c0Var);
            }
        } catch (RuntimeException e) {
            h6.t.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public void A(l1 l1Var) {
        if (l1Var == this.n) {
            return;
        }
        g();
        this.n = l1Var;
        i();
    }

    public void B(long j) {
        this.q = j;
    }

    public long C(long j) {
        return j - m();
    }

    public long D(long j) {
        return j + m();
    }

    public void E() {
        b7.c0 c0Var = this.a;
        if (c0Var instanceof b7.e) {
            long j = this.h.d;
            if (j == -9223372036854775807L) {
                j = Long.MIN_VALUE;
            }
            ((b7.e) c0Var).n(0L, j);
        }
    }

    public long a(e7.y yVar, long j, boolean z) {
        return b(yVar, j, z, new boolean[this.k.length]);
    }

    public long b(e7.y yVar, long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= yVar.a) {
                break;
            }
            boolean[] zArr2 = this.j;
            if (z || !yVar.b(this.p, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        h(this.c);
        g();
        this.p = yVar;
        i();
        long jG = this.a.g(yVar.c, this.j, this.c, zArr, j);
        c(this.c);
        this.g = false;
        int i2 = 0;
        while (true) {
            b7.b1[] b1VarArr = this.c;
            if (i2 >= b1VarArr.length) {
                return jG;
            }
            if (b1VarArr[i2] != null) {
                com.google.common.base.s.y(yVar.c(i2));
                if (this.k[i2].getTrackType() != -2) {
                    this.g = true;
                }
            } else {
                com.google.common.base.s.y(yVar.c[i2] == null);
            }
            i2++;
        }
    }

    public boolean d(m1 m1Var) {
        if (!o1.e(this.h.e, m1Var.e)) {
            return false;
        }
        m1 m1Var2 = this.h;
        return m1Var2.b == m1Var.b && m1Var2.a.equals(m1Var.a);
    }

    public void e(k1 k1Var) {
        com.google.common.base.s.y(u());
        this.a.b(k1Var);
    }

    public long j() {
        if (!this.f) {
            return this.h.b;
        }
        long bufferedPositionUs = this.g ? this.a.getBufferedPositionUs() : Long.MIN_VALUE;
        return bufferedPositionUs == Long.MIN_VALUE ? this.h.e : bufferedPositionUs;
    }

    public l1 k() {
        return this.n;
    }

    public long l() {
        if (this.f) {
            return this.a.getNextLoadPositionUs();
        }
        return 0L;
    }

    public long m() {
        return this.q;
    }

    public long n() {
        return this.h.b + this.q;
    }

    public b7.l1 o() {
        return this.o;
    }

    public e7.y p() {
        return this.p;
    }

    public void q(float f, e6.d0 d0Var, boolean z) throws m {
        this.f = true;
        this.o = this.a.getTrackGroups();
        e7.y yVarZ = z(f, d0Var, z);
        m1 m1Var = this.h;
        long jMax = m1Var.b;
        long j = m1Var.e;
        if (j != -9223372036854775807L && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jA = a(yVarZ, jMax, false);
        long j2 = this.q;
        m1 m1Var2 = this.h;
        this.q = j2 + (m1Var2.b - jA);
        this.h = m1Var2.b(jA);
    }

    public boolean r() {
        try {
            if (this.f) {
                for (b7.b1 b1Var : this.c) {
                    if (b1Var != null) {
                        b1Var.maybeThrowError();
                    }
                }
            } else {
                this.a.maybeThrowPrepareError();
            }
            return false;
        } catch (IOException unused) {
            return true;
        }
    }

    public boolean s() {
        if (this.f) {
            return !this.g || this.a.getBufferedPositionUs() == Long.MIN_VALUE;
        }
        return false;
    }

    public boolean t() {
        if (this.f) {
            return s() || j() - this.h.b >= this.d;
        }
        return false;
    }

    public void v(b7.c0.a aVar, long j) {
        this.e = true;
        this.a.c(aVar, j);
    }

    public void w(long j) {
        com.google.common.base.s.y(u());
        if (this.f) {
            this.a.reevaluateBuffer(C(j));
        }
    }

    public void x() {
        g();
        y(this.m, this.a);
    }

    public e7.y z(float f, e6.d0 d0Var, boolean z) throws m {
        e7.y yVarK = this.l.k(this.k, o(), this.h.a, d0Var);
        for (int i = 0; i < yVarK.a; i++) {
            boolean z2 = true;
            if (yVarK.c(i)) {
                if (yVarK.c[i] == null && this.k[i].getTrackType() != -2) {
                    z2 = false;
                }
                com.google.common.base.s.y(z2);
            } else {
                com.google.common.base.s.y(yVarK.c[i] == null);
            }
        }
        for (e7.r rVar : yVarK.c) {
            if (rVar != null) {
                rVar.onPlaybackSpeed(f);
                rVar.onPlayWhenReadyChanged(z);
            }
        }
        return yVarK;
    }
}
