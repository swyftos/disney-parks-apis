package z6;

import androidx.media3.common.StreamKey;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e implements c0, c0.a {
    public final c0 a;
    private c0.a b;
    private a[] c = new a[0];
    private long d;
    private long e;
    long f;
    long g;
    private f.d h;

    private final class a implements b1 {
        public final b1 a;
        private boolean b;

        public a(b1 b1Var) {
            this.a = b1Var;
        }

        @Override // z6.b1
        public void a() throws IOException {
            this.a.a();
        }

        public void b() {
            this.b = false;
        }

        @Override // z6.b1
        public int d(f6.d0 d0Var, e6.f fVar, int i) {
            if (e.this.p()) {
                return -3;
            }
            if (this.b) {
                fVar.q(4);
                return -4;
            }
            long jE = e.this.e();
            int iD = this.a.d(d0Var, fVar, i);
            if (iD == -5) {
                androidx.media3.common.a aVar = (androidx.media3.common.a) com.google.common.base.p.s(d0Var.b);
                int i2 = aVar.J;
                if (i2 != 0 || aVar.K != 0) {
                    e eVar = e.this;
                    if (eVar.f != 0) {
                        i2 = 0;
                    }
                    d0Var.b = aVar.b().d0(i2).e0(eVar.g == Long.MIN_VALUE ? aVar.K : 0).P();
                }
                return -5;
            }
            long j = e.this.g;
            if (j == Long.MIN_VALUE || ((iD != -4 || fVar.f < j) && !(iD == -3 && jE == Long.MIN_VALUE && !fVar.e))) {
                return iD;
            }
            fVar.g();
            fVar.q(4);
            this.b = true;
            return -4;
        }

        @Override // z6.b1
        public boolean isReady() {
            return !e.this.p() && this.a.isReady();
        }

        @Override // z6.b1
        public int k(long j) {
            if (e.this.p()) {
                return -3;
            }
            return this.a.k(j);
        }
    }

    public e(c0 c0Var, boolean z, long j, long j2) {
        this.a = c0Var;
        this.d = z ? j : -9223372036854775807L;
        this.e = -9223372036854775807L;
        this.f = j;
        this.g = j2;
    }

    private f6.l0 d(long j, f6.l0 l0Var) {
        long jP = z5.t0.p(l0Var.a, 0L, j - this.f);
        long j2 = l0Var.b;
        long j3 = this.g;
        long jP2 = z5.t0.p(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        return (jP == l0Var.a && jP2 == l0Var.b) ? l0Var : new f6.l0(jP, jP2);
    }

    private static long o(long j, long j2, long j3) {
        long jMax = Math.max(j, j2);
        return j3 != Long.MIN_VALUE ? Math.min(jMax, j3) : jMax;
    }

    private static boolean v(long j, long j2, androidx.media3.exoplayer.trackselection.r[] rVarArr) {
        if (j < j2) {
            return true;
        }
        if (j != 0) {
            for (androidx.media3.exoplayer.trackselection.r rVar : rVarArr) {
                if (rVar != null) {
                    androidx.media3.common.a selectedFormat = rVar.getSelectedFormat();
                    if (!x5.v.a(selectedFormat.o, selectedFormat.k)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // z6.c0, z6.c1
    public boolean b() {
        return this.a.b();
    }

    @Override // z6.c0
    public long c(long j, f6.l0 l0Var) {
        long j2 = this.f;
        if (j == j2) {
            return j2;
        }
        return this.a.c(j, d(j, l0Var));
    }

    @Override // z6.c0, z6.c1
    public long e() {
        long jE = this.a.e();
        if (jE != Long.MIN_VALUE) {
            long j = this.g;
            if (j == Long.MIN_VALUE || jE < j) {
                return jE;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // z6.c0, z6.c1
    public void f(long j) {
        this.a.f(j);
    }

    @Override // z6.c0, z6.c1
    public boolean g(androidx.media3.exoplayer.k1 k1Var) {
        return this.a.g(k1Var);
    }

    @Override // z6.c0, z6.c1
    public long h() {
        long jH = this.a.h();
        if (jH != Long.MIN_VALUE) {
            long j = this.g;
            if (j == Long.MIN_VALUE || jH < j) {
                return jH;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // z6.c0.a
    public void i(c0 c0Var) {
        if (this.h != null) {
            return;
        }
        ((c0.a) com.google.common.base.p.s(this.b)).i(this);
    }

    @Override // z6.c0
    public List<StreamKey> j(List<androidx.media3.exoplayer.trackselection.r> list) {
        return this.a.j(list);
    }

    @Override // z6.c0
    public long l(long j) {
        this.d = -9223372036854775807L;
        for (a aVar : this.c) {
            if (aVar != null) {
                aVar.b();
            }
        }
        return o(this.a.l(j), this.f, this.g);
    }

    @Override // z6.c0
    public long m() {
        if (p()) {
            long j = this.d;
            this.d = -9223372036854775807L;
            this.e = j;
            long jM = m();
            return jM != -9223372036854775807L ? jM : j;
        }
        long jM2 = this.a.m();
        if (jM2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long jO = o(jM2, this.f, this.g);
        if (jO == this.e) {
            return -9223372036854775807L;
        }
        this.e = jO;
        return jO;
    }

    boolean p() {
        return this.d != -9223372036854775807L;
    }

    @Override // z6.c0
    public l1 q() {
        return this.a.q();
    }

    @Override // z6.c1.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void k(c0 c0Var) {
        ((c0.a) com.google.common.base.p.s(this.b)).k(this);
    }

    @Override // z6.c0
    public void s(c0.a aVar, long j) {
        this.b = aVar;
        this.a.s(this, j);
    }

    public void t(f.d dVar) {
        this.h = dVar;
    }

    @Override // z6.c0
    public void u() throws IOException {
        f.d dVar = this.h;
        if (dVar != null) {
            throw dVar;
        }
        this.a.u();
    }

    @Override // z6.c0
    public long w(androidx.media3.exoplayer.trackselection.r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        this.c = new a[b1VarArr.length];
        b1[] b1VarArr2 = new b1[b1VarArr.length];
        int i = 0;
        while (true) {
            b1 b1Var = null;
            if (i >= b1VarArr.length) {
                break;
            }
            a[] aVarArr = this.c;
            a aVar = (a) b1VarArr[i];
            aVarArr[i] = aVar;
            if (aVar != null) {
                b1Var = aVar.a;
            }
            b1VarArr2[i] = b1Var;
            i++;
        }
        long jW = this.a.w(rVarArr, zArr, b1VarArr2, zArr2, j);
        long jO = o(jW, j, this.g);
        this.d = (p() && v(jW, j, rVarArr)) ? jO : -9223372036854775807L;
        for (int i2 = 0; i2 < b1VarArr.length; i2++) {
            b1 b1Var2 = b1VarArr2[i2];
            if (b1Var2 == null) {
                this.c[i2] = null;
            } else {
                a[] aVarArr2 = this.c;
                a aVar2 = aVarArr2[i2];
                if (aVar2 == null || aVar2.a != b1Var2) {
                    aVarArr2[i2] = new a(b1Var2);
                }
            }
            b1VarArr[i2] = this.c[i2];
        }
        return jO;
    }

    @Override // z6.c0
    public void x(long j, boolean z) {
        this.a.x(j, z);
    }

    public void y(long j, long j2) {
        this.f = j;
        this.g = j2;
    }
}
