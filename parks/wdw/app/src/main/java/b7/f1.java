package b7;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
final class f1 implements c0, f7.m.b<c> {
    private final j6.j a;
    private final j6.f.a b;
    private final j6.x c;
    private final f7.k d;
    private final l0.a e;
    private final l1 f;
    private final ArrayList<b> g = new ArrayList<>();
    private final long h;
    final f7.m i;
    final androidx.media3.common.a j;
    final boolean k;
    boolean l;
    byte[] m;
    int n;

    private final class b implements b1 {
        private int a;
        private boolean b;

        private b() {
        }

        private void a() {
            if (this.b) {
                return;
            }
            f1.this.e.j(e6.v.k(f1.this.j.o), f1.this.j, 0, null, 0L);
            this.b = true;
        }

        public void b() {
            if (this.a == 2) {
                this.a = 1;
            }
        }

        @Override // b7.b1
        public int e(l6.y yVar, k6.f fVar, int i) {
            a();
            f1 f1Var = f1.this;
            boolean z = f1Var.l;
            if (z && f1Var.m == null) {
                this.a = 2;
            }
            int i2 = this.a;
            if (i2 == 2) {
                fVar.a(4);
                return -4;
            }
            if ((i & 2) != 0 || i2 == 0) {
                yVar.b = f1Var.j;
                this.a = 1;
                return -5;
            }
            if (!z) {
                return -3;
            }
            com.google.common.base.s.s(f1Var.m);
            fVar.a(1);
            fVar.f = 0L;
            if ((i & 4) == 0) {
                fVar.o(f1.this.n);
                ByteBuffer byteBuffer = fVar.d;
                f1 f1Var2 = f1.this;
                byteBuffer.put(f1Var2.m, 0, f1Var2.n);
            }
            if ((i & 1) == 0) {
                this.a = 2;
            }
            return -4;
        }

        @Override // b7.b1
        public boolean isReady() {
            return f1.this.l;
        }

        @Override // b7.b1
        public void maybeThrowError() throws IOException {
            f1 f1Var = f1.this;
            if (f1Var.k) {
                return;
            }
            f1Var.i.maybeThrowError();
        }

        @Override // b7.b1
        public int skipData(long j) {
            a();
            if (j <= 0 || this.a == 2) {
                return 0;
            }
            this.a = 2;
            return 1;
        }
    }

    static final class c implements f7.m.e {
        public final long a = y.b();
        public final j6.j b;
        private final j6.w c;
        private byte[] d;

        public c(j6.j jVar, j6.f fVar) {
            this.b = jVar;
            this.c = new j6.w(fVar);
        }

        @Override // f7.m.e
        public void cancelLoad() {
        }

        @Override // f7.m.e
        public void load() throws IOException {
            this.c.h();
            try {
                this.c.b(this.b);
                int i = 0;
                while (i != -1) {
                    int iD = (int) this.c.d();
                    byte[] bArr = this.d;
                    if (bArr == null) {
                        this.d = new byte[1024];
                    } else if (iD == bArr.length) {
                        this.d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    j6.w wVar = this.c;
                    byte[] bArr2 = this.d;
                    i = wVar.read(bArr2, iD, bArr2.length - iD);
                }
            } finally {
                j6.i.a(this.c);
            }
        }
    }

    public f1(j6.j jVar, j6.f.a aVar, j6.x xVar, androidx.media3.common.a aVar2, long j, f7.k kVar, l0.a aVar3, boolean z, g7.a aVar4) {
        this.a = jVar;
        this.b = aVar;
        this.c = xVar;
        this.j = aVar2;
        this.h = j;
        this.d = kVar;
        this.e = aVar3;
        this.k = z;
        this.f = new l1(new e6.e0(aVar2));
        this.i = aVar4 != null ? new f7.m(aVar4) : new f7.m("SingleSampleMediaPeriod");
    }

    @Override // b7.c0
    public long a(long j, l6.f0 f0Var) {
        return j;
    }

    @Override // b7.c0, b7.c1
    public boolean b(androidx.media3.exoplayer.k1 k1Var) {
        if (this.l || this.i.i() || this.i.h()) {
            return false;
        }
        j6.f fVarCreateDataSource = this.b.createDataSource();
        j6.x xVar = this.c;
        if (xVar != null) {
            fVarCreateDataSource.a(xVar);
        }
        this.i.m(new c(this.a, fVarCreateDataSource), this, this.d.getMinimumLoadableRetryCount(1));
        return true;
    }

    @Override // b7.c0
    public void c(c0.a aVar, long j) {
        aVar.f(this);
    }

    @Override // b7.c0
    public void discardBuffer(long j, boolean z) {
    }

    @Override // b7.c0
    public long g(e7.r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < rVarArr.length; i++) {
            b1 b1Var = b1VarArr[i];
            if (b1Var != null && (rVarArr[i] == null || !zArr[i])) {
                this.g.remove(b1Var);
                b1VarArr[i] = null;
            }
            if (b1VarArr[i] == null && rVarArr[i] != null) {
                b bVar = new b();
                this.g.add(bVar);
                b1VarArr[i] = bVar;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // b7.c0, b7.c1
    public long getBufferedPositionUs() {
        return this.l ? Long.MIN_VALUE : 0L;
    }

    @Override // b7.c0, b7.c1
    public long getNextLoadPositionUs() {
        return (this.l || this.i.i()) ? Long.MIN_VALUE : 0L;
    }

    @Override // b7.c0
    public l1 getTrackGroups() {
        return this.f;
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void f(c cVar, long j, long j2, boolean z) {
        j6.w wVar = cVar.c;
        y yVar = new y(cVar.a, cVar.b, wVar.f(), wVar.g(), j, j2, wVar.d());
        this.d.onLoadTaskConcluded(cVar.a);
        this.e.m(yVar, 1, -1, null, 0, null, 0L, this.h);
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void n(c cVar, long j, long j2) {
        this.n = (int) cVar.c.d();
        this.m = (byte[]) com.google.common.base.s.s(cVar.d);
        this.l = true;
        j6.w wVar = cVar.c;
        y yVar = new y(cVar.a, cVar.b, wVar.f(), wVar.g(), j, j2, this.n);
        this.d.onLoadTaskConcluded(cVar.a);
        this.e.p(yVar, 1, -1, this.j, 0, null, 0L, this.h);
    }

    @Override // b7.c0, b7.c1
    public boolean isLoading() {
        return this.i.i();
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public f7.m.c d(c cVar, long j, long j2, IOException iOException, int i) {
        f7.m.c cVarG;
        j6.w wVar = cVar.c;
        y yVar = new y(cVar.a, cVar.b, wVar.f(), wVar.g(), j, j2, wVar.d());
        long jB = this.d.b(new f7.k.c(yVar, new b0(1, -1, this.j, 0, null, 0L, h6.q0.A1(this.h)), iOException, i));
        boolean z = jB == -9223372036854775807L || i >= this.d.getMinimumLoadableRetryCount(1);
        if (this.k && z) {
            h6.t.i("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.l = true;
            cVarG = f7.m.f;
        } else {
            cVarG = jB != -9223372036854775807L ? f7.m.g(false, jB) : f7.m.g;
        }
        f7.m.c cVar2 = cVarG;
        boolean zC = cVar2.c();
        this.e.r(yVar, 1, -1, this.j, 0, null, 0L, this.h, iOException, !zC);
        if (!zC) {
            this.d.onLoadTaskConcluded(cVar.a);
        }
        return cVar2;
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void l(c cVar, long j, long j2, int i) {
        j6.w wVar = cVar.c;
        this.e.v(i == 0 ? new y(cVar.a, cVar.b, j) : new y(cVar.a, cVar.b, wVar.f(), wVar.g(), j, j2, wVar.d()), 1, -1, this.j, 0, null, 0L, this.h, i);
    }

    public void m() {
        this.i.k();
    }

    @Override // b7.c0
    public void maybeThrowPrepareError() {
    }

    @Override // b7.c0
    public long readDiscontinuity() {
        return -9223372036854775807L;
    }

    @Override // b7.c0, b7.c1
    public void reevaluateBuffer(long j) {
    }

    @Override // b7.c0
    public long seekToUs(long j) {
        for (int i = 0; i < this.g.size(); i++) {
            this.g.get(i).b();
        }
        return j;
    }
}
