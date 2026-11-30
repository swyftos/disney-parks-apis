package z6;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class f1 implements c0, androidx.media3.exoplayer.upstream.m.b<c> {
    private final c6.k a;
    private final c6.g.a b;
    private final c6.d0 c;
    private final androidx.media3.exoplayer.upstream.k d;
    private final l0.a e;
    private final l1 f;
    private final ArrayList<b> g = new ArrayList<>();
    private final long h;
    final androidx.media3.exoplayer.upstream.m i;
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

        private void b() {
            if (this.b) {
                return;
            }
            f1.this.e.j(x5.v.k(f1.this.j.o), f1.this.j, 0, null, 0L);
            this.b = true;
        }

        @Override // z6.b1
        public void a() throws IOException {
            f1 f1Var = f1.this;
            if (f1Var.k) {
                return;
            }
            f1Var.i.a();
        }

        public void c() {
            if (this.a == 2) {
                this.a = 1;
            }
        }

        @Override // z6.b1
        public int d(f6.d0 d0Var, e6.f fVar, int i) {
            b();
            f1 f1Var = f1.this;
            boolean z = f1Var.l;
            if (z && f1Var.m == null) {
                this.a = 2;
            }
            int i2 = this.a;
            if (i2 == 2) {
                fVar.f(4);
                return -4;
            }
            if ((i & 2) != 0 || i2 == 0) {
                d0Var.b = f1Var.j;
                this.a = 1;
                return -5;
            }
            if (!z) {
                return -3;
            }
            com.google.common.base.p.s(f1Var.m);
            fVar.f(1);
            fVar.f = 0L;
            if ((i & 4) == 0) {
                fVar.s(f1.this.n);
                ByteBuffer byteBuffer = fVar.d;
                f1 f1Var2 = f1.this;
                byteBuffer.put(f1Var2.m, 0, f1Var2.n);
            }
            if ((i & 1) == 0) {
                this.a = 2;
            }
            return -4;
        }

        @Override // z6.b1
        public boolean isReady() {
            return f1.this.l;
        }

        @Override // z6.b1
        public int k(long j) {
            b();
            if (j <= 0 || this.a == 2) {
                return 0;
            }
            this.a = 2;
            return 1;
        }
    }

    static final class c implements androidx.media3.exoplayer.upstream.m.e {
        public final long a = y.b();
        public final c6.k b;
        private final c6.b0 c;
        private byte[] d;

        public c(c6.k kVar, c6.g gVar) {
            this.b = kVar;
            this.c = new c6.b0(gVar);
        }

        @Override // androidx.media3.exoplayer.upstream.m.e
        public void a() throws IOException {
            this.c.s();
            try {
                this.c.open(this.b);
                int i = 0;
                while (i != -1) {
                    int iK = (int) this.c.k();
                    byte[] bArr = this.d;
                    if (bArr == null) {
                        this.d = new byte[BmLocated.HALF_TOP];
                    } else if (iK == bArr.length) {
                        this.d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    c6.b0 b0Var = this.c;
                    byte[] bArr2 = this.d;
                    i = b0Var.read(bArr2, iK, bArr2.length - iK);
                }
            } finally {
                c6.j.a(this.c);
            }
        }

        @Override // androidx.media3.exoplayer.upstream.m.e
        public void c() {
        }
    }

    public f1(c6.k kVar, c6.g.a aVar, c6.d0 d0Var, androidx.media3.common.a aVar2, long j, androidx.media3.exoplayer.upstream.k kVar2, l0.a aVar3, boolean z, androidx.media3.exoplayer.util.b bVar) {
        this.a = kVar;
        this.b = aVar;
        this.c = d0Var;
        this.j = aVar2;
        this.h = j;
        this.d = kVar2;
        this.e = aVar3;
        this.k = z;
        this.f = new l1(new x5.e0(new androidx.media3.common.a[]{aVar2}));
        this.i = bVar != null ? new androidx.media3.exoplayer.upstream.m(bVar) : new androidx.media3.exoplayer.upstream.m("SingleSampleMediaPeriod");
    }

    @Override // z6.c0, z6.c1
    public boolean b() {
        return this.i.j();
    }

    @Override // z6.c0
    public long c(long j, f6.l0 l0Var) {
        return j;
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void r(c cVar, long j, long j2, boolean z) {
        c6.b0 b0Var = cVar.c;
        y yVar = new y(cVar.a, cVar.b, b0Var.q(), b0Var.r(), j, j2, b0Var.k());
        this.d.onLoadTaskConcluded(cVar.a);
        this.e.m(yVar, 1, -1, null, 0, null, 0L, this.h);
    }

    @Override // z6.c0, z6.c1
    public long e() {
        return this.l ? Long.MIN_VALUE : 0L;
    }

    @Override // z6.c0, z6.c1
    public void f(long j) {
    }

    @Override // z6.c0, z6.c1
    public boolean g(androidx.media3.exoplayer.k1 k1Var) {
        if (this.l || this.i.j() || this.i.i()) {
            return false;
        }
        c6.g gVarCreateDataSource = this.b.createDataSource();
        c6.d0 d0Var = this.c;
        if (d0Var != null) {
            gVarCreateDataSource.addTransferListener(d0Var);
        }
        this.i.n(new c(this.a, gVarCreateDataSource), this, this.d.getMinimumLoadableRetryCount(1));
        return true;
    }

    @Override // z6.c0, z6.c1
    public long h() {
        return (this.l || this.i.j()) ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void v(c cVar, long j, long j2) {
        this.n = (int) cVar.c.k();
        this.m = (byte[]) com.google.common.base.p.s(cVar.d);
        this.l = true;
        c6.b0 b0Var = cVar.c;
        y yVar = new y(cVar.a, cVar.b, b0Var.q(), b0Var.r(), j, j2, this.n);
        this.d.onLoadTaskConcluded(cVar.a);
        this.e.p(yVar, 1, -1, this.j, 0, null, 0L, this.h);
    }

    @Override // z6.c0
    public long l(long j) {
        for (int i = 0; i < this.g.size(); i++) {
            this.g.get(i).c();
        }
        return j;
    }

    @Override // z6.c0
    public long m() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public androidx.media3.exoplayer.upstream.m.c i(c cVar, long j, long j2, IOException iOException, int i) {
        androidx.media3.exoplayer.upstream.m.c cVarH;
        c6.b0 b0Var = cVar.c;
        y yVar = new y(cVar.a, cVar.b, b0Var.q(), b0Var.r(), j, j2, b0Var.k());
        long retryDelayMsFor = this.d.getRetryDelayMsFor(new androidx.media3.exoplayer.upstream.k.c(yVar, new b0(1, -1, this.j, 0, null, 0L, z5.t0.F1(this.h)), iOException, i));
        boolean z = retryDelayMsFor == -9223372036854775807L || i >= this.d.getMinimumLoadableRetryCount(1);
        if (this.k && z) {
            z5.v.i("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.l = true;
            cVarH = androidx.media3.exoplayer.upstream.m.f;
        } else {
            cVarH = retryDelayMsFor != -9223372036854775807L ? androidx.media3.exoplayer.upstream.m.h(false, retryDelayMsFor) : androidx.media3.exoplayer.upstream.m.g;
        }
        androidx.media3.exoplayer.upstream.m.c cVar2 = cVarH;
        boolean zC = cVar2.c();
        this.e.r(yVar, 1, -1, this.j, 0, null, 0L, this.h, iOException, !zC);
        if (!zC) {
            this.d.onLoadTaskConcluded(cVar.a);
        }
        return cVar2;
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void o(c cVar, long j, long j2, int i) {
        c6.b0 b0Var = cVar.c;
        this.e.v(i == 0 ? new y(cVar.a, cVar.b, j) : new y(cVar.a, cVar.b, b0Var.q(), b0Var.r(), j, j2, b0Var.k()), 1, -1, this.j, 0, null, 0L, this.h, i);
    }

    @Override // z6.c0
    public l1 q() {
        return this.f;
    }

    @Override // z6.c0
    public void s(c0.a aVar, long j) {
        aVar.i(this);
    }

    public void t() {
        this.i.l();
    }

    @Override // z6.c0
    public void u() {
    }

    @Override // z6.c0
    public long w(androidx.media3.exoplayer.trackselection.r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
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

    @Override // z6.c0
    public void x(long j, boolean z) {
    }
}
