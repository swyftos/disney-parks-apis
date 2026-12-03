package androidx.media3.exoplayer.source;

import N0.C0574a;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.T;
import androidx.media3.exoplayer.upstream.Loader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: SingleSampleMediaPeriod.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class H implements q, Loader.b<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final P0.g f11148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final P0.d.a f11149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final P0.o f11150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f11151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s.a f11152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Y0.v f11153f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f11155h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final K0.r f11157j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f11158k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f11159l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    byte[] f11160m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f11161n;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayList<b> f11154g = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Loader f11156i = new Loader("SingleSampleMediaPeriod");

    /* JADX INFO: compiled from: SingleSampleMediaPeriod.java */
    private final class b implements Y0.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f11162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f11163b;

        private b() {
        }

        private void a() {
            if (this.f11163b) {
                return;
            }
            H.this.f11152e.g(K0.y.i(H.this.f11157j.f1908n), H.this.f11157j, 0, null, 0L);
            this.f11163b = true;
        }

        public void b() {
            if (this.f11162a == 2) {
                this.f11162a = 1;
            }
        }

        @Override // Y0.q
        public boolean e() {
            return H.this.f11159l;
        }

        @Override // Y0.q
        public int f(R0.m mVar, DecoderInputBuffer decoderInputBuffer, int i5) {
            a();
            H h5 = H.this;
            boolean z4 = h5.f11159l;
            if (z4 && h5.f11160m == null) {
                this.f11162a = 2;
            }
            int i6 = this.f11162a;
            if (i6 == 2) {
                decoderInputBuffer.j(4);
                return -4;
            }
            if ((i5 & 2) != 0 || i6 == 0) {
                mVar.f3814b = h5.f11157j;
                this.f11162a = 1;
                return -5;
            }
            if (!z4) {
                return -3;
            }
            C0574a.e(h5.f11160m);
            decoderInputBuffer.j(1);
            decoderInputBuffer.f9968f = 0L;
            if ((i5 & 4) == 0) {
                decoderInputBuffer.t(H.this.f11161n);
                ByteBuffer byteBuffer = decoderInputBuffer.f9966d;
                H h6 = H.this;
                byteBuffer.put(h6.f11160m, 0, h6.f11161n);
            }
            if ((i5 & 1) == 0) {
                this.f11162a = 2;
            }
            return -4;
        }

        @Override // Y0.q
        public void g() throws IOException {
            H h5 = H.this;
            if (h5.f11158k) {
                return;
            }
            h5.f11156i.j();
        }

        @Override // Y0.q
        public int h(long j5) {
            a();
            if (j5 <= 0 || this.f11162a == 2) {
                return 0;
            }
            this.f11162a = 2;
            return 1;
        }
    }

    public H(P0.g gVar, P0.d.a aVar, P0.o oVar, K0.r rVar, long j5, androidx.media3.exoplayer.upstream.b bVar, s.a aVar2, boolean z4) {
        this.f11148a = gVar;
        this.f11149b = aVar;
        this.f11150c = oVar;
        this.f11157j = rVar;
        this.f11155h = j5;
        this.f11151d = bVar;
        this.f11152e = aVar2;
        this.f11158k = z4;
        this.f11153f = new Y0.v(new K0.F(rVar));
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean a(T t5) {
        if (this.f11159l || this.f11156i.i() || this.f11156i.h()) {
            return false;
        }
        P0.d dVarA = this.f11149b.a();
        P0.o oVar = this.f11150c;
        if (oVar != null) {
            dVarA.d(oVar);
        }
        c cVar = new c(this.f11148a, dVarA);
        this.f11152e.o(new Y0.i(cVar.f11165a, this.f11148a, this.f11156i.n(cVar, this, this.f11151d.b(1))), 1, -1, this.f11157j, 0, null, 0L, this.f11155h);
        return true;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long b() {
        return (this.f11159l || this.f11156i.i()) ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean c() {
        return this.f11156i.i();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long d() {
        return this.f11159l ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long g(long j5) {
        for (int i5 = 0; i5 < this.f11154g.size(); i5++) {
            this.f11154g.get(i5).b();
        }
        return j5;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long h() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void u(c cVar, long j5, long j6, boolean z4) {
        P0.n nVar = cVar.f11167c;
        Y0.i iVar = new Y0.i(cVar.f11165a, cVar.f11166b, nVar.q(), nVar.r(), j5, j6, nVar.p());
        this.f11151d.c(cVar.f11165a);
        this.f11152e.i(iVar, 1, -1, null, 0, null, 0L, this.f11155h);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long l(p002a1.x[] xVarArr, boolean[] zArr, Y0.q[] qVarArr, boolean[] zArr2, long j5) {
        for (int i5 = 0; i5 < xVarArr.length; i5++) {
            Y0.q qVar = qVarArr[i5];
            if (qVar != null && (xVarArr[i5] == null || !zArr[i5])) {
                this.f11154g.remove(qVar);
                qVarArr[i5] = null;
            }
            if (qVarArr[i5] == null && xVarArr[i5] != null) {
                b bVar = new b();
                this.f11154g.add(bVar);
                qVarArr[i5] = bVar;
                zArr2[i5] = true;
            }
        }
        return j5;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void r(c cVar, long j5, long j6) {
        this.f11161n = (int) cVar.f11167c.p();
        this.f11160m = (byte[]) C0574a.e(cVar.f11168d);
        this.f11159l = true;
        P0.n nVar = cVar.f11167c;
        Y0.i iVar = new Y0.i(cVar.f11165a, cVar.f11166b, nVar.q(), nVar.r(), j5, j6, this.f11161n);
        this.f11151d.c(cVar.f11165a);
        this.f11152e.k(iVar, 1, -1, this.f11157j, 0, null, 0L, this.f11155h);
    }

    @Override // androidx.media3.exoplayer.source.q
    public void o(q.a aVar, long j5) {
        aVar.f(this);
    }

    @Override // androidx.media3.exoplayer.source.q
    public Y0.v p() {
        return this.f11153f;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Loader.c f(c cVar, long j5, long j6, IOException iOException, int i5) {
        Loader.c cVarG;
        P0.n nVar = cVar.f11167c;
        Y0.i iVar = new Y0.i(cVar.f11165a, cVar.f11166b, nVar.q(), nVar.r(), j5, j6, nVar.p());
        long jA = this.f11151d.a(new androidx.media3.exoplayer.upstream.b.a(iVar, new Y0.j(1, -1, this.f11157j, 0, null, 0L, N0.G.h1(this.f11155h)), iOException, i5));
        boolean z4 = jA == -9223372036854775807L || i5 >= this.f11151d.b(1);
        if (this.f11158k && z4) {
            N0.m.i("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f11159l = true;
            cVarG = Loader.f11349f;
        } else {
            cVarG = jA != -9223372036854775807L ? Loader.g(false, jA) : Loader.f11350g;
        }
        Loader.c cVar2 = cVarG;
        boolean zC = cVar2.c();
        this.f11152e.m(iVar, 1, -1, this.f11157j, 0, null, 0L, this.f11155h, iOException, !zC);
        if (!zC) {
            this.f11151d.c(cVar.f11165a);
        }
        return cVar2;
    }

    public void s() {
        this.f11156i.l();
    }

    /* JADX INFO: compiled from: SingleSampleMediaPeriod.java */
    static final class c implements Loader.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f11165a = Y0.i.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final P0.g f11166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final P0.n f11167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f11168d;

        public c(P0.g gVar, P0.d dVar) {
            this.f11166b = gVar;
            this.f11167c = new P0.n(dVar);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.e
        public void b() throws IOException {
            this.f11167c.s();
            try {
                this.f11167c.h(this.f11166b);
                int iC = 0;
                while (iC != -1) {
                    int iP = (int) this.f11167c.p();
                    byte[] bArr = this.f11168d;
                    if (bArr == null) {
                        this.f11168d = new byte[1024];
                    } else if (iP == bArr.length) {
                        this.f11168d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    P0.n nVar = this.f11167c;
                    byte[] bArr2 = this.f11168d;
                    iC = nVar.c(bArr2, iP, bArr2.length - iP);
                }
            } finally {
                P0.f.a(this.f11167c);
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
    public void e(long j5) {
    }

    @Override // androidx.media3.exoplayer.source.q
    public long k(long j5, R0.r rVar) {
        return j5;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void t(long j5, boolean z4) {
    }
}
