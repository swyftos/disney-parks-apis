package z6;

import androidx.media3.common.StreamKey;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class i1 implements c0, c0.a {
    private final c0 a;
    private final long b;
    private c0.a c;

    private static final class a implements b1 {
        private final b1 a;
        private final long b;

        public a(b1 b1Var, long j) {
            this.a = b1Var;
            this.b = j;
        }

        @Override // z6.b1
        public void a() throws IOException {
            this.a.a();
        }

        public b1 b() {
            return this.a;
        }

        @Override // z6.b1
        public int d(f6.d0 d0Var, e6.f fVar, int i) {
            int iD = this.a.d(d0Var, fVar, i);
            if (iD == -4) {
                fVar.f += this.b;
            }
            return iD;
        }

        @Override // z6.b1
        public boolean isReady() {
            return this.a.isReady();
        }

        @Override // z6.b1
        public int k(long j) {
            return this.a.k(j - this.b);
        }
    }

    public i1(c0 c0Var, long j) {
        this.a = c0Var;
        this.b = j;
    }

    @Override // z6.c0, z6.c1
    public boolean b() {
        return this.a.b();
    }

    @Override // z6.c0
    public long c(long j, f6.l0 l0Var) {
        return this.a.c(j - this.b, l0Var) + this.b;
    }

    public c0 d() {
        return this.a;
    }

    @Override // z6.c0, z6.c1
    public long e() {
        long jE = this.a.e();
        if (jE == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jE + this.b;
    }

    @Override // z6.c0, z6.c1
    public void f(long j) {
        this.a.f(j - this.b);
    }

    @Override // z6.c0, z6.c1
    public boolean g(androidx.media3.exoplayer.k1 k1Var) {
        return this.a.g(k1Var.a().f(k1Var.a - this.b).d());
    }

    @Override // z6.c0, z6.c1
    public long h() {
        long jH = this.a.h();
        if (jH == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jH + this.b;
    }

    @Override // z6.c0.a
    public void i(c0 c0Var) {
        ((c0.a) com.google.common.base.p.s(this.c)).i(this);
    }

    @Override // z6.c0
    public List<StreamKey> j(List<androidx.media3.exoplayer.trackselection.r> list) {
        return this.a.j(list);
    }

    @Override // z6.c0
    public long l(long j) {
        return this.a.l(j - this.b) + this.b;
    }

    @Override // z6.c0
    public long m() {
        long jM = this.a.m();
        if (jM == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jM + this.b;
    }

    @Override // z6.c1.a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void k(c0 c0Var) {
        ((c0.a) com.google.common.base.p.s(this.c)).k(this);
    }

    @Override // z6.c0
    public l1 q() {
        return this.a.q();
    }

    @Override // z6.c0
    public void s(c0.a aVar, long j) {
        this.c = aVar;
        this.a.s(this, j - this.b);
    }

    @Override // z6.c0
    public void u() throws IOException {
        this.a.u();
    }

    @Override // z6.c0
    public long w(androidx.media3.exoplayer.trackselection.r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        b1[] b1VarArr2 = new b1[b1VarArr.length];
        int i = 0;
        while (true) {
            b1 b1VarB = null;
            if (i >= b1VarArr.length) {
                break;
            }
            a aVar = (a) b1VarArr[i];
            if (aVar != null) {
                b1VarB = aVar.b();
            }
            b1VarArr2[i] = b1VarB;
            i++;
        }
        long jW = this.a.w(rVarArr, zArr, b1VarArr2, zArr2, j - this.b);
        for (int i2 = 0; i2 < b1VarArr.length; i2++) {
            b1 b1Var = b1VarArr2[i2];
            if (b1Var == null) {
                b1VarArr[i2] = null;
            } else {
                b1 b1Var2 = b1VarArr[i2];
                if (b1Var2 == null || ((a) b1Var2).b() != b1Var) {
                    b1VarArr[i2] = new a(b1Var, this.b);
                }
            }
        }
        return jW + this.b;
    }

    @Override // z6.c0
    public void x(long j, boolean z) {
        this.a.x(j - this.b, z);
    }
}
