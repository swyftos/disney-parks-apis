package androidx.media3.exoplayer.source;

import N0.C0574a;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.T;
import java.io.IOException;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClippingMediaPeriod.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0888b implements q, q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f11217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q.a f11218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a[] f11219c = new a[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f11220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f11221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f11222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ClippingMediaSource.IllegalClippingException f11223g;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.b$a */
    /* JADX INFO: compiled from: ClippingMediaPeriod.java */
    private final class a implements Y0.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y0.q f11224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f11225b;

        public a(Y0.q qVar) {
            this.f11224a = qVar;
        }

        public void a() {
            this.f11225b = false;
        }

        @Override // Y0.q
        public boolean e() {
            return !C0888b.this.n() && this.f11224a.e();
        }

        @Override // Y0.q
        public int f(R0.m mVar, DecoderInputBuffer decoderInputBuffer, int i5) {
            if (C0888b.this.n()) {
                return -3;
            }
            if (this.f11225b) {
                decoderInputBuffer.r(4);
                return -4;
            }
            long jD = C0888b.this.d();
            int iF = this.f11224a.f(mVar, decoderInputBuffer, i5);
            if (iF == -5) {
                K0.r rVar = (K0.r) C0574a.e(mVar.f3814b);
                int i6 = rVar.f1887E;
                if (i6 != 0 || rVar.f1888F != 0) {
                    C0888b c0888b = C0888b.this;
                    if (c0888b.f11221e != 0) {
                        i6 = 0;
                    }
                    mVar.f3814b = rVar.a().V(i6).W(c0888b.f11222f == Long.MIN_VALUE ? rVar.f1888F : 0).K();
                }
                return -5;
            }
            long j5 = C0888b.this.f11222f;
            if (j5 == Long.MIN_VALUE || ((iF != -4 || decoderInputBuffer.f9968f < j5) && !(iF == -3 && jD == Long.MIN_VALUE && !decoderInputBuffer.f9967e))) {
                return iF;
            }
            decoderInputBuffer.k();
            decoderInputBuffer.r(4);
            this.f11225b = true;
            return -4;
        }

        @Override // Y0.q
        public void g() throws IOException {
            this.f11224a.g();
        }

        @Override // Y0.q
        public int h(long j5) {
            if (C0888b.this.n()) {
                return -3;
            }
            return this.f11224a.h(j5);
        }
    }

    public C0888b(q qVar, boolean z4, long j5, long j6) {
        this.f11217a = qVar;
        this.f11220d = z4 ? j5 : -9223372036854775807L;
        this.f11221e = j5;
        this.f11222f = j6;
    }

    private R0.r j(long j5, R0.r rVar) {
        long jP = N0.G.p(rVar.f3823a, 0L, j5 - this.f11221e);
        long j6 = rVar.f3824b;
        long j7 = this.f11222f;
        long jP2 = N0.G.p(j6, 0L, j7 == Long.MIN_VALUE ? Long.MAX_VALUE : j7 - j5);
        return (jP == rVar.f3823a && jP2 == rVar.f3824b) ? rVar : new R0.r(jP, jP2);
    }

    private static boolean s(long j5, p002a1.x[] xVarArr) {
        if (j5 != 0) {
            for (p002a1.x xVar : xVarArr) {
                if (xVar != null) {
                    K0.r rVarN = xVar.n();
                    if (!K0.y.a(rVarN.f1908n, rVarN.f1904j)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean a(T t5) {
        return this.f11217a.a(t5);
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long b() {
        long jB = this.f11217a.b();
        if (jB != Long.MIN_VALUE) {
            long j5 = this.f11222f;
            if (j5 == Long.MIN_VALUE || jB < j5) {
                return jB;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean c() {
        return this.f11217a.c();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long d() {
        long jD = this.f11217a.d();
        if (jD != Long.MIN_VALUE) {
            long j5 = this.f11222f;
            if (j5 == Long.MIN_VALUE || jD < j5) {
                return jD;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public void e(long j5) {
        this.f11217a.e(j5);
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public void f(q qVar) {
        if (this.f11223g != null) {
            return;
        }
        ((q.a) C0574a.e(this.f11218b)).f(this);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    @Override // androidx.media3.exoplayer.source.q
    public long g(long j5) {
        this.f11220d = -9223372036854775807L;
        boolean z4 = false;
        for (a aVar : this.f11219c) {
            if (aVar != null) {
                aVar.a();
            }
        }
        long jG = this.f11217a.g(j5);
        if (jG == j5) {
            z4 = true;
        } else if (jG >= this.f11221e) {
            long j6 = this.f11222f;
            if (j6 == Long.MIN_VALUE || jG <= j6) {
                z4 = true;
            }
        }
        C0574a.g(z4);
        return jG;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long h() {
        if (n()) {
            long j5 = this.f11220d;
            this.f11220d = -9223372036854775807L;
            long jH = h();
            return jH != -9223372036854775807L ? jH : j5;
        }
        long jH2 = this.f11217a.h();
        if (jH2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        C0574a.g(jH2 >= this.f11221e);
        long j6 = this.f11222f;
        C0574a.g(j6 == Long.MIN_VALUE || jH2 <= j6);
        return jH2;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long k(long j5, R0.r rVar) {
        long j6 = this.f11221e;
        if (j5 == j6) {
            return j6;
        }
        return this.f11217a.k(j5, j(j5, rVar));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    @Override // androidx.media3.exoplayer.source.q
    public long l(p002a1.x[] xVarArr, boolean[] zArr, Y0.q[] qVarArr, boolean[] zArr2, long j5) {
        long j6;
        boolean z4;
        this.f11219c = new a[qVarArr.length];
        Y0.q[] qVarArr2 = new Y0.q[qVarArr.length];
        int i5 = 0;
        while (true) {
            Y0.q qVar = null;
            if (i5 >= qVarArr.length) {
                break;
            }
            a[] aVarArr = this.f11219c;
            a aVar = (a) qVarArr[i5];
            aVarArr[i5] = aVar;
            if (aVar != null) {
                qVar = aVar.f11224a;
            }
            qVarArr2[i5] = qVar;
            i5++;
        }
        long jL = this.f11217a.l(xVarArr, zArr, qVarArr2, zArr2, j5);
        if (n()) {
            long j7 = this.f11221e;
            if (j5 == j7 && s(j7, xVarArr)) {
                j6 = jL;
            } else {
                j6 = -9223372036854775807L;
            }
        } else {
            j6 = -9223372036854775807L;
        }
        this.f11220d = j6;
        if (jL != j5) {
            if (jL >= this.f11221e) {
                long j8 = this.f11222f;
                z4 = j8 == Long.MIN_VALUE || jL <= j8;
            }
        }
        C0574a.g(z4);
        for (int i6 = 0; i6 < qVarArr.length; i6++) {
            Y0.q qVar2 = qVarArr2[i6];
            if (qVar2 == null) {
                this.f11219c[i6] = null;
            } else {
                a[] aVarArr2 = this.f11219c;
                a aVar2 = aVarArr2[i6];
                if (aVar2 == null || aVar2.f11224a != qVar2) {
                    aVarArr2[i6] = new a(qVar2);
                }
            }
            qVarArr[i6] = this.f11219c[i6];
        }
        return jL;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void m() throws IOException {
        ClippingMediaSource.IllegalClippingException illegalClippingException = this.f11223g;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        this.f11217a.m();
    }

    boolean n() {
        return this.f11220d != -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void o(q.a aVar, long j5) {
        this.f11218b = aVar;
        this.f11217a.o(this, j5);
    }

    @Override // androidx.media3.exoplayer.source.q
    public Y0.v p() {
        return this.f11217a.p();
    }

    @Override // androidx.media3.exoplayer.source.G.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void i(q qVar) {
        ((q.a) C0574a.e(this.f11218b)).i(this);
    }

    public void r(ClippingMediaSource.IllegalClippingException illegalClippingException) {
        this.f11223g = illegalClippingException;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void t(long j5, boolean z4) {
        this.f11217a.t(j5, z4);
    }

    public void u(long j5, long j6) {
        this.f11221e = j5;
        this.f11222f = j6;
    }
}
