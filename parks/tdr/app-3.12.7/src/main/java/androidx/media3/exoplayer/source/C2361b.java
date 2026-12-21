package androidx.media3.exoplayer.source;

import M0.C1466a;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.T;
import java.io.IOException;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClippingMediaPeriod.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C2361b implements q, q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f20569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q.a f20570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a[] f20571c = new a[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f20572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f20573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f20574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ClippingMediaSource.IllegalClippingException f20575g;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.b$a */
    /* JADX INFO: compiled from: ClippingMediaPeriod.java */
    private final class a implements X0.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final X0.q f20576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f20577b;

        public a(X0.q qVar) {
            this.f20576a = qVar;
        }

        public void a() {
            this.f20577b = false;
        }

        @Override // X0.q
        public boolean e() {
            return !C2361b.this.l() && this.f20576a.e();
        }

        @Override // X0.q
        public void f() throws IOException {
            this.f20576a.f();
        }

        @Override // X0.q
        public int g(long j10) {
            if (C2361b.this.l()) {
                return -3;
            }
            return this.f20576a.g(j10);
        }

        @Override // X0.q
        public int h(Q0.m mVar, DecoderInputBuffer decoderInputBuffer, int i10) {
            if (C2361b.this.l()) {
                return -3;
            }
            if (this.f20577b) {
                decoderInputBuffer.r(4);
                return -4;
            }
            long jD = C2361b.this.d();
            int iH = this.f20576a.h(mVar, decoderInputBuffer, i10);
            if (iH == -5) {
                J0.r rVar = (J0.r) C1466a.e(mVar.f10027b);
                int i11 = rVar.f3442E;
                if (i11 != 0 || rVar.f3443F != 0) {
                    C2361b c2361b = C2361b.this;
                    if (c2361b.f20573e != 0) {
                        i11 = 0;
                    }
                    mVar.f10027b = rVar.a().V(i11).W(c2361b.f20574f == Long.MIN_VALUE ? rVar.f3443F : 0).K();
                }
                return -5;
            }
            long j10 = C2361b.this.f20574f;
            if (j10 == Long.MIN_VALUE || ((iH != -4 || decoderInputBuffer.f19320f < j10) && !(iH == -3 && jD == Long.MIN_VALUE && !decoderInputBuffer.f19319e))) {
                return iH;
            }
            decoderInputBuffer.k();
            decoderInputBuffer.r(4);
            this.f20577b = true;
            return -4;
        }
    }

    public C2361b(q qVar, boolean z10, long j10, long j11) {
        this.f20569a = qVar;
        this.f20572d = z10 ? j10 : -9223372036854775807L;
        this.f20573e = j10;
        this.f20574f = j11;
    }

    private Q0.r k(long j10, Q0.r rVar) {
        long jP = M0.G.p(rVar.f10036a, 0L, j10 - this.f20573e);
        long j11 = rVar.f10037b;
        long j12 = this.f20574f;
        long jP2 = M0.G.p(j11, 0L, j12 == Long.MIN_VALUE ? Long.MAX_VALUE : j12 - j10);
        return (jP == rVar.f10036a && jP2 == rVar.f10037b) ? rVar : new Q0.r(jP, jP2);
    }

    private static boolean s(long j10, Z0.x[] xVarArr) {
        if (j10 != 0) {
            for (Z0.x xVar : xVarArr) {
                if (xVar != null) {
                    J0.r rVarN = xVar.n();
                    if (!J0.y.a(rVarN.f3463n, rVarN.f3459j)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean a(T t10) {
        return this.f20569a.a(t10);
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long b() {
        long jB = this.f20569a.b();
        if (jB != Long.MIN_VALUE) {
            long j10 = this.f20574f;
            if (j10 == Long.MIN_VALUE || jB < j10) {
                return jB;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean c() {
        return this.f20569a.c();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long d() {
        long jD = this.f20569a.d();
        if (jD != Long.MIN_VALUE) {
            long j10 = this.f20574f;
            if (j10 == Long.MIN_VALUE || jD < j10) {
                return jD;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public void e(long j10) {
        this.f20569a.e(j10);
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public void f(q qVar) {
        if (this.f20575g != null) {
            return;
        }
        ((q.a) C1466a.e(this.f20570b)).f(this);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    @Override // androidx.media3.exoplayer.source.q
    public long h(long j10) {
        this.f20572d = -9223372036854775807L;
        boolean z10 = false;
        for (a aVar : this.f20571c) {
            if (aVar != null) {
                aVar.a();
            }
        }
        long jH = this.f20569a.h(j10);
        if (jH == j10) {
            z10 = true;
        } else if (jH >= this.f20573e) {
            long j11 = this.f20574f;
            if (j11 == Long.MIN_VALUE || jH <= j11) {
                z10 = true;
            }
        }
        C1466a.g(z10);
        return jH;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long i(long j10, Q0.r rVar) {
        long j11 = this.f20573e;
        if (j10 == j11) {
            return j11;
        }
        return this.f20569a.i(j10, k(j10, rVar));
    }

    @Override // androidx.media3.exoplayer.source.q
    public long j() {
        if (l()) {
            long j10 = this.f20572d;
            this.f20572d = -9223372036854775807L;
            long j11 = j();
            return j11 != -9223372036854775807L ? j11 : j10;
        }
        long j12 = this.f20569a.j();
        if (j12 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        C1466a.g(j12 >= this.f20573e);
        long j13 = this.f20574f;
        C1466a.g(j13 == Long.MIN_VALUE || j12 <= j13);
        return j12;
    }

    boolean l() {
        return this.f20572d != -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void m() throws IOException {
        ClippingMediaSource.IllegalClippingException illegalClippingException = this.f20575g;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        this.f20569a.m();
    }

    @Override // androidx.media3.exoplayer.source.G.a
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void g(q qVar) {
        ((q.a) C1466a.e(this.f20570b)).g(this);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    @Override // androidx.media3.exoplayer.source.q
    public long o(Z0.x[] xVarArr, boolean[] zArr, X0.q[] qVarArr, boolean[] zArr2, long j10) {
        long j11;
        boolean z10;
        this.f20571c = new a[qVarArr.length];
        X0.q[] qVarArr2 = new X0.q[qVarArr.length];
        int i10 = 0;
        while (true) {
            X0.q qVar = null;
            if (i10 >= qVarArr.length) {
                break;
            }
            a[] aVarArr = this.f20571c;
            a aVar = (a) qVarArr[i10];
            aVarArr[i10] = aVar;
            if (aVar != null) {
                qVar = aVar.f20576a;
            }
            qVarArr2[i10] = qVar;
            i10++;
        }
        long jO = this.f20569a.o(xVarArr, zArr, qVarArr2, zArr2, j10);
        if (l()) {
            long j12 = this.f20573e;
            if (j10 == j12 && s(j12, xVarArr)) {
                j11 = jO;
            } else {
                j11 = -9223372036854775807L;
            }
        } else {
            j11 = -9223372036854775807L;
        }
        this.f20572d = j11;
        if (jO != j10) {
            if (jO >= this.f20573e) {
                long j13 = this.f20574f;
                z10 = j13 == Long.MIN_VALUE || jO <= j13;
            }
        }
        C1466a.g(z10);
        for (int i11 = 0; i11 < qVarArr.length; i11++) {
            X0.q qVar2 = qVarArr2[i11];
            if (qVar2 == null) {
                this.f20571c[i11] = null;
            } else {
                a[] aVarArr2 = this.f20571c;
                a aVar2 = aVarArr2[i11];
                if (aVar2 == null || aVar2.f20576a != qVar2) {
                    aVarArr2[i11] = new a(qVar2);
                }
            }
            qVarArr[i11] = this.f20571c[i11];
        }
        return jO;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void p(q.a aVar, long j10) {
        this.f20570b = aVar;
        this.f20569a.p(this, j10);
    }

    @Override // androidx.media3.exoplayer.source.q
    public X0.v q() {
        return this.f20569a.q();
    }

    public void r(ClippingMediaSource.IllegalClippingException illegalClippingException) {
        this.f20575g = illegalClippingException;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void t(long j10, boolean z10) {
        this.f20569a.t(j10, z10);
    }

    public void u(long j10, long j11) {
        this.f20573e = j10;
        this.f20574f = j11;
    }
}
