package b7;

import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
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

        public void a() {
            this.b = false;
        }

        @Override // b7.b1
        public int e(l6.y yVar, k6.f fVar, int i) {
            if (e.this.j()) {
                return -3;
            }
            if (this.b) {
                fVar.k(4);
                return -4;
            }
            long bufferedPositionUs = e.this.getBufferedPositionUs();
            int iE = this.a.e(yVar, fVar, i);
            if (iE == -5) {
                androidx.media3.common.a aVar = (androidx.media3.common.a) com.google.common.base.s.s(yVar.b);
                int i2 = aVar.J;
                if (i2 != 0 || aVar.K != 0) {
                    e eVar = e.this;
                    if (eVar.f != 0) {
                        i2 = 0;
                    }
                    yVar.b = aVar.b().d0(i2).e0(eVar.g == Long.MIN_VALUE ? aVar.K : 0).P();
                }
                return -5;
            }
            long j = e.this.g;
            if (j == Long.MIN_VALUE || ((iE != -4 || fVar.f < j) && !(iE == -3 && bufferedPositionUs == Long.MIN_VALUE && !fVar.e))) {
                return iE;
            }
            fVar.c();
            fVar.k(4);
            this.b = true;
            return -4;
        }

        @Override // b7.b1
        public boolean isReady() {
            return !e.this.j() && this.a.isReady();
        }

        @Override // b7.b1
        public void maybeThrowError() throws IOException {
            this.a.maybeThrowError();
        }

        @Override // b7.b1
        public int skipData(long j) {
            if (e.this.j()) {
                return -3;
            }
            return this.a.skipData(j);
        }
    }

    public e(c0 c0Var, boolean z, long j, long j2) {
        this.a = c0Var;
        this.d = z ? j : -9223372036854775807L;
        this.e = -9223372036854775807L;
        this.f = j;
        this.g = j2;
    }

    private l6.f0 e(long j, l6.f0 f0Var) {
        long jP = h6.q0.p(f0Var.a, 0L, j - this.f);
        long j2 = f0Var.b;
        long j3 = this.g;
        long jP2 = h6.q0.p(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        return (jP == f0Var.a && jP2 == f0Var.b) ? f0Var : new l6.f0(jP, jP2);
    }

    private static long i(long j, long j2, long j3) {
        long jMax = Math.max(j, j2);
        return j3 != Long.MIN_VALUE ? Math.min(jMax, j3) : jMax;
    }

    private static boolean m(long j, long j2, e7.r[] rVarArr) {
        if (j < j2) {
            return true;
        }
        if (j != 0) {
            for (e7.r rVar : rVarArr) {
                if (rVar != null) {
                    androidx.media3.common.a selectedFormat = rVar.getSelectedFormat();
                    if (!e6.v.a(selectedFormat.o, selectedFormat.k)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // b7.c0
    public long a(long j, l6.f0 f0Var) {
        long j2 = this.f;
        if (j == j2) {
            return j2;
        }
        return this.a.a(j, e(j, f0Var));
    }

    @Override // b7.c0, b7.c1
    public boolean b(androidx.media3.exoplayer.k1 k1Var) {
        return this.a.b(k1Var);
    }

    @Override // b7.c0
    public void c(c0.a aVar, long j) {
        this.b = aVar;
        this.a.c(this, j);
    }

    @Override // b7.c0
    public void discardBuffer(long j, boolean z) {
        this.a.discardBuffer(j, z);
    }

    @Override // b7.c0.a
    public void f(c0 c0Var) {
        if (this.h != null) {
            return;
        }
        ((c0.a) com.google.common.base.s.s(this.b)).f(this);
    }

    @Override // b7.c0
    public long g(e7.r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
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
        long jG = this.a.g(rVarArr, zArr, b1VarArr2, zArr2, j);
        long jI = i(jG, j, this.g);
        this.d = (j() && m(jG, j, rVarArr)) ? jI : -9223372036854775807L;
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
        return jI;
    }

    @Override // b7.c0, b7.c1
    public long getBufferedPositionUs() {
        long bufferedPositionUs = this.a.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j = this.g;
            if (j == Long.MIN_VALUE || bufferedPositionUs < j) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // b7.c0, b7.c1
    public long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.a.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j = this.g;
            if (j == Long.MIN_VALUE || nextLoadPositionUs < j) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // b7.c0
    public l1 getTrackGroups() {
        return this.a.getTrackGroups();
    }

    @Override // b7.c0, b7.c1
    public boolean isLoading() {
        return this.a.isLoading();
    }

    boolean j() {
        return this.d != -9223372036854775807L;
    }

    @Override // b7.c1.a
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void d(c0 c0Var) {
        ((c0.a) com.google.common.base.s.s(this.b)).d(this);
    }

    public void l(f.d dVar) {
        this.h = dVar;
    }

    @Override // b7.c0
    public void maybeThrowPrepareError() throws IOException {
        f.d dVar = this.h;
        if (dVar != null) {
            throw dVar;
        }
        this.a.maybeThrowPrepareError();
    }

    public void n(long j, long j2) {
        this.f = j;
        this.g = j2;
    }

    @Override // b7.c0
    public long readDiscontinuity() {
        if (j()) {
            long j = this.d;
            this.d = -9223372036854775807L;
            this.e = j;
            long discontinuity = readDiscontinuity();
            return discontinuity != -9223372036854775807L ? discontinuity : j;
        }
        long discontinuity2 = this.a.readDiscontinuity();
        if (discontinuity2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long jI = i(discontinuity2, this.f, this.g);
        if (jI == this.e) {
            return -9223372036854775807L;
        }
        this.e = jI;
        return jI;
    }

    @Override // b7.c0, b7.c1
    public void reevaluateBuffer(long j) {
        this.a.reevaluateBuffer(j);
    }

    @Override // b7.c0
    public long seekToUs(long j) {
        this.d = -9223372036854775807L;
        for (a aVar : this.c) {
            if (aVar != null) {
                aVar.a();
            }
        }
        return i(this.a.seekToUs(j), this.f, this.g);
    }
}
