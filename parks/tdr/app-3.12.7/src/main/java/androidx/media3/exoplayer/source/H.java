package androidx.media3.exoplayer.source;

import M0.C1466a;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.T;
import androidx.media3.exoplayer.upstream.Loader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: SingleSampleMediaPeriod.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class H implements q, Loader.b<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O0.g f20500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O0.d.a f20501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O0.o f20502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f20503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s.a f20504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final X0.v f20505f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f20507h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final J0.r f20509j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f20510k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f20511l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    byte[] f20512m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f20513n;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayList<b> f20506g = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Loader f20508i = new Loader("SingleSampleMediaPeriod");

    /* JADX INFO: compiled from: SingleSampleMediaPeriod.java */
    private final class b implements X0.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f20514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f20515b;

        private b() {
        }

        private void a() {
            if (this.f20515b) {
                return;
            }
            H.this.f20504e.g(J0.y.i(H.this.f20509j.f3463n), H.this.f20509j, 0, null, 0L);
            this.f20515b = true;
        }

        public void b() {
            if (this.f20514a == 2) {
                this.f20514a = 1;
            }
        }

        @Override // X0.q
        public boolean e() {
            return H.this.f20511l;
        }

        @Override // X0.q
        public void f() throws IOException {
            H h10 = H.this;
            if (h10.f20510k) {
                return;
            }
            h10.f20508i.j();
        }

        @Override // X0.q
        public int g(long j10) {
            a();
            if (j10 <= 0 || this.f20514a == 2) {
                return 0;
            }
            this.f20514a = 2;
            return 1;
        }

        @Override // X0.q
        public int h(Q0.m mVar, DecoderInputBuffer decoderInputBuffer, int i10) {
            a();
            H h10 = H.this;
            boolean z10 = h10.f20511l;
            if (z10 && h10.f20512m == null) {
                this.f20514a = 2;
            }
            int i11 = this.f20514a;
            if (i11 == 2) {
                decoderInputBuffer.j(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                mVar.f10027b = h10.f20509j;
                this.f20514a = 1;
                return -5;
            }
            if (!z10) {
                return -3;
            }
            C1466a.e(h10.f20512m);
            decoderInputBuffer.j(1);
            decoderInputBuffer.f19320f = 0L;
            if ((i10 & 4) == 0) {
                decoderInputBuffer.t(H.this.f20513n);
                ByteBuffer byteBuffer = decoderInputBuffer.f19318d;
                H h11 = H.this;
                byteBuffer.put(h11.f20512m, 0, h11.f20513n);
            }
            if ((i10 & 1) == 0) {
                this.f20514a = 2;
            }
            return -4;
        }
    }

    public H(O0.g gVar, O0.d.a aVar, O0.o oVar, J0.r rVar, long j10, androidx.media3.exoplayer.upstream.b bVar, s.a aVar2, boolean z10) {
        this.f20500a = gVar;
        this.f20501b = aVar;
        this.f20502c = oVar;
        this.f20509j = rVar;
        this.f20507h = j10;
        this.f20503d = bVar;
        this.f20504e = aVar2;
        this.f20510k = z10;
        this.f20505f = new X0.v(new J0.F(rVar));
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean a(T t10) {
        if (this.f20511l || this.f20508i.i() || this.f20508i.h()) {
            return false;
        }
        O0.d dVarA = this.f20501b.a();
        O0.o oVar = this.f20502c;
        if (oVar != null) {
            dVarA.h(oVar);
        }
        c cVar = new c(this.f20500a, dVarA);
        this.f20504e.o(new X0.i(cVar.f20517a, this.f20500a, this.f20508i.n(cVar, this, this.f20503d.b(1))), 1, -1, this.f20509j, 0, null, 0L, this.f20507h);
        return true;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long b() {
        return (this.f20511l || this.f20508i.i()) ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean c() {
        return this.f20508i.i();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long d() {
        return this.f20511l ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long h(long j10) {
        for (int i10 = 0; i10 < this.f20506g.size(); i10++) {
            this.f20506g.get(i10).b();
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long j() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void u(c cVar, long j10, long j11, boolean z10) {
        O0.n nVar = cVar.f20519c;
        X0.i iVar = new X0.i(cVar.f20517a, cVar.f20518b, nVar.q(), nVar.r(), j10, j11, nVar.p());
        this.f20503d.c(cVar.f20517a);
        this.f20504e.i(iVar, 1, -1, null, 0, null, 0L, this.f20507h);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void r(c cVar, long j10, long j11) {
        this.f20513n = (int) cVar.f20519c.p();
        this.f20512m = (byte[]) C1466a.e(cVar.f20520d);
        this.f20511l = true;
        O0.n nVar = cVar.f20519c;
        X0.i iVar = new X0.i(cVar.f20517a, cVar.f20518b, nVar.q(), nVar.r(), j10, j11, this.f20513n);
        this.f20503d.c(cVar.f20517a);
        this.f20504e.k(iVar, 1, -1, this.f20509j, 0, null, 0L, this.f20507h);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Loader.c g(c cVar, long j10, long j11, IOException iOException, int i10) {
        Loader.c cVarG;
        O0.n nVar = cVar.f20519c;
        X0.i iVar = new X0.i(cVar.f20517a, cVar.f20518b, nVar.q(), nVar.r(), j10, j11, nVar.p());
        long jA = this.f20503d.a(new androidx.media3.exoplayer.upstream.b.a(iVar, new X0.j(1, -1, this.f20509j, 0, null, 0L, M0.G.h1(this.f20507h)), iOException, i10));
        boolean z10 = jA == -9223372036854775807L || i10 >= this.f20503d.b(1);
        if (this.f20510k && z10) {
            M0.m.i("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f20511l = true;
            cVarG = Loader.f20701f;
        } else {
            cVarG = jA != -9223372036854775807L ? Loader.g(false, jA) : Loader.f20702g;
        }
        Loader.c cVar2 = cVarG;
        boolean zC = cVar2.c();
        this.f20504e.m(iVar, 1, -1, this.f20509j, 0, null, 0L, this.f20507h, iOException, !zC);
        if (!zC) {
            this.f20503d.c(cVar.f20517a);
        }
        return cVar2;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long o(Z0.x[] xVarArr, boolean[] zArr, X0.q[] qVarArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < xVarArr.length; i10++) {
            X0.q qVar = qVarArr[i10];
            if (qVar != null && (xVarArr[i10] == null || !zArr[i10])) {
                this.f20506g.remove(qVar);
                qVarArr[i10] = null;
            }
            if (qVarArr[i10] == null && xVarArr[i10] != null) {
                b bVar = new b();
                this.f20506g.add(bVar);
                qVarArr[i10] = bVar;
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void p(q.a aVar, long j10) {
        aVar.f(this);
    }

    @Override // androidx.media3.exoplayer.source.q
    public X0.v q() {
        return this.f20505f;
    }

    public void s() {
        this.f20508i.l();
    }

    /* JADX INFO: compiled from: SingleSampleMediaPeriod.java */
    static final class c implements Loader.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f20517a = X0.i.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final O0.g f20518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final O0.n f20519c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f20520d;

        public c(O0.g gVar, O0.d dVar) {
            this.f20518b = gVar;
            this.f20519c = new O0.n(dVar);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.e
        public void a() throws IOException {
            this.f20519c.s();
            try {
                this.f20519c.i(this.f20518b);
                int iC = 0;
                while (iC != -1) {
                    int iP = (int) this.f20519c.p();
                    byte[] bArr = this.f20520d;
                    if (bArr == null) {
                        this.f20520d = new byte[1024];
                    } else if (iP == bArr.length) {
                        this.f20520d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    O0.n nVar = this.f20519c;
                    byte[] bArr2 = this.f20520d;
                    iC = nVar.c(bArr2, iP, bArr2.length - iP);
                }
            } finally {
                O0.f.a(this.f20519c);
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.e
        public void c() {
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public void m() {
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public void e(long j10) {
    }

    @Override // androidx.media3.exoplayer.source.q
    public long i(long j10, Q0.r rVar) {
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void t(long j10, boolean z10) {
    }
}
