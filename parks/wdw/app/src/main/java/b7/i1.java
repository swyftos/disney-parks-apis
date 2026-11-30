package b7;

import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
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

        public b1 a() {
            return this.a;
        }

        @Override // b7.b1
        public int e(l6.y yVar, k6.f fVar, int i) {
            int iE = this.a.e(yVar, fVar, i);
            if (iE == -4) {
                fVar.f += this.b;
            }
            return iE;
        }

        @Override // b7.b1
        public boolean isReady() {
            return this.a.isReady();
        }

        @Override // b7.b1
        public void maybeThrowError() throws IOException {
            this.a.maybeThrowError();
        }

        @Override // b7.b1
        public int skipData(long j) {
            return this.a.skipData(j - this.b);
        }
    }

    public i1(c0 c0Var, long j) {
        this.a = c0Var;
        this.b = j;
    }

    @Override // b7.c0
    public long a(long j, l6.f0 f0Var) {
        return this.a.a(j - this.b, f0Var) + this.b;
    }

    @Override // b7.c0, b7.c1
    public boolean b(androidx.media3.exoplayer.k1 k1Var) {
        return this.a.b(k1Var.a().f(k1Var.a - this.b).d());
    }

    @Override // b7.c0
    public void c(c0.a aVar, long j) {
        this.c = aVar;
        this.a.c(this, j - this.b);
    }

    @Override // b7.c0
    public void discardBuffer(long j, boolean z) {
        this.a.discardBuffer(j - this.b, z);
    }

    public c0 e() {
        return this.a;
    }

    @Override // b7.c0.a
    public void f(c0 c0Var) {
        ((c0.a) com.google.common.base.s.s(this.c)).f(this);
    }

    @Override // b7.c0
    public long g(e7.r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        b1[] b1VarArr2 = new b1[b1VarArr.length];
        int i = 0;
        while (true) {
            b1 b1VarA = null;
            if (i >= b1VarArr.length) {
                break;
            }
            a aVar = (a) b1VarArr[i];
            if (aVar != null) {
                b1VarA = aVar.a();
            }
            b1VarArr2[i] = b1VarA;
            i++;
        }
        long jG = this.a.g(rVarArr, zArr, b1VarArr2, zArr2, j - this.b);
        for (int i2 = 0; i2 < b1VarArr.length; i2++) {
            b1 b1Var = b1VarArr2[i2];
            if (b1Var == null) {
                b1VarArr[i2] = null;
            } else {
                b1 b1Var2 = b1VarArr[i2];
                if (b1Var2 == null || ((a) b1Var2).a() != b1Var) {
                    b1VarArr[i2] = new a(b1Var, this.b);
                }
            }
        }
        return jG + this.b;
    }

    @Override // b7.c0, b7.c1
    public long getBufferedPositionUs() {
        long bufferedPositionUs = this.a.getBufferedPositionUs();
        if (bufferedPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return bufferedPositionUs + this.b;
    }

    @Override // b7.c0, b7.c1
    public long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.a.getNextLoadPositionUs();
        if (nextLoadPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return nextLoadPositionUs + this.b;
    }

    @Override // b7.c0
    public l1 getTrackGroups() {
        return this.a.getTrackGroups();
    }

    @Override // b7.c1.a
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void d(c0 c0Var) {
        ((c0.a) com.google.common.base.s.s(this.c)).d(this);
    }

    @Override // b7.c0, b7.c1
    public boolean isLoading() {
        return this.a.isLoading();
    }

    @Override // b7.c0
    public void maybeThrowPrepareError() throws IOException {
        this.a.maybeThrowPrepareError();
    }

    @Override // b7.c0
    public long readDiscontinuity() {
        long discontinuity = this.a.readDiscontinuity();
        if (discontinuity == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return discontinuity + this.b;
    }

    @Override // b7.c0, b7.c1
    public void reevaluateBuffer(long j) {
        this.a.reevaluateBuffer(j - this.b);
    }

    @Override // b7.c0
    public long seekToUs(long j) {
        return this.a.seekToUs(j - this.b) + this.b;
    }
}
