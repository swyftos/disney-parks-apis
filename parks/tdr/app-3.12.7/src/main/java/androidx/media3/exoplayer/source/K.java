package androidx.media3.exoplayer.source;

import M0.C1466a;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.T;
import java.io.IOException;

/* JADX INFO: compiled from: TimeOffsetMediaPeriod.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class K implements q, q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f20538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f20539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q.a f20540c;

    /* JADX INFO: compiled from: TimeOffsetMediaPeriod.java */
    private static final class a implements X0.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final X0.q f20541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f20542b;

        public a(X0.q qVar, long j10) {
            this.f20541a = qVar;
            this.f20542b = j10;
        }

        public X0.q a() {
            return this.f20541a;
        }

        @Override // X0.q
        public boolean e() {
            return this.f20541a.e();
        }

        @Override // X0.q
        public void f() throws IOException {
            this.f20541a.f();
        }

        @Override // X0.q
        public int g(long j10) {
            return this.f20541a.g(j10 - this.f20542b);
        }

        @Override // X0.q
        public int h(Q0.m mVar, DecoderInputBuffer decoderInputBuffer, int i10) {
            int iH = this.f20541a.h(mVar, decoderInputBuffer, i10);
            if (iH == -4) {
                decoderInputBuffer.f19320f += this.f20542b;
            }
            return iH;
        }
    }

    public K(q qVar, long j10) {
        this.f20538a = qVar;
        this.f20539b = j10;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean a(T t10) {
        return this.f20538a.a(t10.a().f(t10.f19568a - this.f20539b).d());
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long b() {
        long jB = this.f20538a.b();
        if (jB == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jB + this.f20539b;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean c() {
        return this.f20538a.c();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long d() {
        long jD = this.f20538a.d();
        if (jD == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jD + this.f20539b;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public void e(long j10) {
        this.f20538a.e(j10 - this.f20539b);
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public void f(q qVar) {
        ((q.a) C1466a.e(this.f20540c)).f(this);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long h(long j10) {
        return this.f20538a.h(j10 - this.f20539b) + this.f20539b;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long i(long j10, Q0.r rVar) {
        return this.f20538a.i(j10 - this.f20539b, rVar) + this.f20539b;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long j() {
        long j10 = this.f20538a.j();
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j10 + this.f20539b;
    }

    public q k() {
        return this.f20538a;
    }

    @Override // androidx.media3.exoplayer.source.G.a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void g(q qVar) {
        ((q.a) C1466a.e(this.f20540c)).g(this);
    }

    @Override // androidx.media3.exoplayer.source.q
    public void m() throws IOException {
        this.f20538a.m();
    }

    @Override // androidx.media3.exoplayer.source.q
    public long o(Z0.x[] xVarArr, boolean[] zArr, X0.q[] qVarArr, boolean[] zArr2, long j10) {
        X0.q[] qVarArr2 = new X0.q[qVarArr.length];
        int i10 = 0;
        while (true) {
            X0.q qVarA = null;
            if (i10 >= qVarArr.length) {
                break;
            }
            a aVar = (a) qVarArr[i10];
            if (aVar != null) {
                qVarA = aVar.a();
            }
            qVarArr2[i10] = qVarA;
            i10++;
        }
        long jO = this.f20538a.o(xVarArr, zArr, qVarArr2, zArr2, j10 - this.f20539b);
        for (int i11 = 0; i11 < qVarArr.length; i11++) {
            X0.q qVar = qVarArr2[i11];
            if (qVar == null) {
                qVarArr[i11] = null;
            } else {
                X0.q qVar2 = qVarArr[i11];
                if (qVar2 == null || ((a) qVar2).a() != qVar) {
                    qVarArr[i11] = new a(qVar, this.f20539b);
                }
            }
        }
        return jO + this.f20539b;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void p(q.a aVar, long j10) {
        this.f20540c = aVar;
        this.f20538a.p(this, j10 - this.f20539b);
    }

    @Override // androidx.media3.exoplayer.source.q
    public X0.v q() {
        return this.f20538a.q();
    }

    @Override // androidx.media3.exoplayer.source.q
    public void t(long j10, boolean z10) {
        this.f20538a.t(j10 - this.f20539b, z10);
    }
}
