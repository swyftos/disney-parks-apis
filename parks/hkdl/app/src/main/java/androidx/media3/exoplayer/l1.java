package androidx.media3.exoplayer;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class l1 {
    public final z6.c0 a;
    public final Object b;
    public final z6.b1[] c;
    public final long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public m1 h;
    public boolean i;
    private final boolean[] j;
    private final i2[] k;
    private final androidx.media3.exoplayer.trackselection.x l;
    private final d2 m;
    private l1 n;
    private z6.l1 o;
    private androidx.media3.exoplayer.trackselection.y p;
    private long q;

    interface a {
        l1 a(m1 m1Var, long j);
    }

    public l1(i2[] i2VarArr, long j, androidx.media3.exoplayer.trackselection.x xVar, androidx.media3.exoplayer.upstream.b bVar, d2 d2Var, m1 m1Var, androidx.media3.exoplayer.trackselection.y yVar, long j2) {
        this.k = i2VarArr;
        this.q = j;
        this.l = xVar;
        this.m = d2Var;
        z6.d0.b bVar2 = m1Var.a;
        this.b = bVar2.a;
        this.h = m1Var;
        this.d = j2;
        this.o = z6.l1.d;
        this.p = yVar;
        this.c = new z6.b1[i2VarArr.length];
        this.j = new boolean[i2VarArr.length];
        this.a = f(bVar2, d2Var, bVar, m1Var.b, m1Var.d, m1Var.f);
    }

    private void c(z6.b1[] b1VarArr) {
        int i = 0;
        while (true) {
            i2[] i2VarArr = this.k;
            if (i >= i2VarArr.length) {
                return;
            }
            if (i2VarArr[i].e() == -2 && this.p.c(i)) {
                b1VarArr[i] = new z6.s();
            }
            i++;
        }
    }

    private static z6.c0 f(z6.d0.b bVar, d2 d2Var, androidx.media3.exoplayer.upstream.b bVar2, long j, long j2, boolean z) {
        z6.c0 c0VarH = d2Var.h(bVar, bVar2, j);
        return j2 != -9223372036854775807L ? new z6.e(c0VarH, !z, 0L, j2) : c0VarH;
    }

    private void g() {
        if (!u()) {
            return;
        }
        int i = 0;
        while (true) {
            androidx.media3.exoplayer.trackselection.y yVar = this.p;
            if (i >= yVar.a) {
                return;
            }
            boolean zC = yVar.c(i);
            androidx.media3.exoplayer.trackselection.r rVar = this.p.c[i];
            if (zC && rVar != null) {
                rVar.disable();
            }
            i++;
        }
    }

    private void h(z6.b1[] b1VarArr) {
        int i = 0;
        while (true) {
            i2[] i2VarArr = this.k;
            if (i >= i2VarArr.length) {
                return;
            }
            if (i2VarArr[i].e() == -2) {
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
            androidx.media3.exoplayer.trackselection.y yVar = this.p;
            if (i >= yVar.a) {
                return;
            }
            boolean zC = yVar.c(i);
            androidx.media3.exoplayer.trackselection.r rVar = this.p.c[i];
            if (zC && rVar != null) {
                rVar.enable();
            }
            i++;
        }
    }

    private boolean u() {
        return this.n == null;
    }

    private static void y(d2 d2Var, z6.c0 c0Var) {
        try {
            if (c0Var instanceof z6.e) {
                d2Var.z(((z6.e) c0Var).a);
            } else {
                d2Var.z(c0Var);
            }
        } catch (RuntimeException e) {
            z5.v.d("MediaPeriodHolder", "Period release failed.", e);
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
        z6.c0 c0Var = this.a;
        if (c0Var instanceof z6.e) {
            long j = this.h.d;
            if (j == -9223372036854775807L) {
                j = Long.MIN_VALUE;
            }
            ((z6.e) c0Var).y(0L, j);
        }
    }

    public long a(androidx.media3.exoplayer.trackselection.y yVar, long j, boolean z) {
        return b(yVar, j, z, new boolean[this.k.length]);
    }

    public long b(androidx.media3.exoplayer.trackselection.y yVar, long j, boolean z, boolean[] zArr) {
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
        long jW = this.a.w(yVar.c, this.j, this.c, zArr, j);
        c(this.c);
        this.g = false;
        int i2 = 0;
        while (true) {
            z6.b1[] b1VarArr = this.c;
            if (i2 >= b1VarArr.length) {
                return jW;
            }
            if (b1VarArr[i2] != null) {
                com.google.common.base.p.y(yVar.c(i2));
                if (this.k[i2].e() != -2) {
                    this.g = true;
                }
            } else {
                com.google.common.base.p.y(yVar.c[i2] == null);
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
        com.google.common.base.p.y(u());
        this.a.g(k1Var);
    }

    public long j() {
        if (!this.f) {
            return this.h.b;
        }
        long jE = this.g ? this.a.e() : Long.MIN_VALUE;
        return jE == Long.MIN_VALUE ? this.h.e : jE;
    }

    public l1 k() {
        return this.n;
    }

    public long l() {
        if (this.f) {
            return this.a.h();
        }
        return 0L;
    }

    public long m() {
        return this.q;
    }

    public long n() {
        return this.h.b + this.q;
    }

    public z6.l1 o() {
        return this.o;
    }

    public androidx.media3.exoplayer.trackselection.y p() {
        return this.p;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    public void q(float f, x5.d0 d0Var, boolean z) {
        this.f = true;
        this.o = this.a.q();
        androidx.media3.exoplayer.trackselection.y yVarZ = z(f, d0Var, z);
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
                for (z6.b1 b1Var : this.c) {
                    if (b1Var != null) {
                        b1Var.a();
                    }
                }
            } else {
                this.a.u();
            }
            return false;
        } catch (IOException unused) {
            return true;
        }
    }

    public boolean s() {
        if (this.f) {
            return !this.g || this.a.e() == Long.MIN_VALUE;
        }
        return false;
    }

    public boolean t() {
        if (this.f) {
            return s() || j() - this.h.b >= this.d;
        }
        return false;
    }

    public void v(z6.c0.a aVar, long j) {
        this.e = true;
        this.a.s(aVar, j);
    }

    public void w(long j) {
        com.google.common.base.p.y(u());
        if (this.f) {
            this.a.f(C(j));
        }
    }

    public void x() {
        g();
        y(this.m, this.a);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    public androidx.media3.exoplayer.trackselection.y z(float f, x5.d0 d0Var, boolean z) {
        androidx.media3.exoplayer.trackselection.y yVarK = this.l.k(this.k, o(), this.h.a, d0Var);
        for (int i = 0; i < yVarK.a; i++) {
            boolean z2 = true;
            if (yVarK.c(i)) {
                if (yVarK.c[i] == null && this.k[i].e() != -2) {
                    z2 = false;
                }
                com.google.common.base.p.y(z2);
            } else {
                com.google.common.base.p.y(yVarK.c[i] == null);
            }
        }
        for (androidx.media3.exoplayer.trackselection.r rVar : yVarK.c) {
            if (rVar != null) {
                rVar.onPlaybackSpeed(f);
                rVar.onPlayWhenReadyChanged(z);
            }
        }
        return yVarK;
    }
}
