package androidx.media3.exoplayer.source;

import N0.C0574a;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.T;
import java.io.IOException;

/* JADX INFO: compiled from: TimeOffsetMediaPeriod.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class K implements q, q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f11186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f11187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q.a f11188c;

    /* JADX INFO: compiled from: TimeOffsetMediaPeriod.java */
    private static final class a implements Y0.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Y0.q f11189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f11190b;

        public a(Y0.q qVar, long j5) {
            this.f11189a = qVar;
            this.f11190b = j5;
        }

        public Y0.q a() {
            return this.f11189a;
        }

        @Override // Y0.q
        public boolean e() {
            return this.f11189a.e();
        }

        @Override // Y0.q
        public int f(R0.m mVar, DecoderInputBuffer decoderInputBuffer, int i5) {
            int iF = this.f11189a.f(mVar, decoderInputBuffer, i5);
            if (iF == -4) {
                decoderInputBuffer.f9968f += this.f11190b;
            }
            return iF;
        }

        @Override // Y0.q
        public void g() throws IOException {
            this.f11189a.g();
        }

        @Override // Y0.q
        public int h(long j5) {
            return this.f11189a.h(j5 - this.f11190b);
        }
    }

    public K(q qVar, long j5) {
        this.f11186a = qVar;
        this.f11187b = j5;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean a(T t5) {
        return this.f11186a.a(t5.a().f(t5.f10216a - this.f11187b).d());
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long b() {
        long jB = this.f11186a.b();
        if (jB == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jB + this.f11187b;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean c() {
        return this.f11186a.c();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long d() {
        long jD = this.f11186a.d();
        if (jD == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jD + this.f11187b;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public void e(long j5) {
        this.f11186a.e(j5 - this.f11187b);
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public void f(q qVar) {
        ((q.a) C0574a.e(this.f11188c)).f(this);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long g(long j5) {
        return this.f11186a.g(j5 - this.f11187b) + this.f11187b;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long h() {
        long jH = this.f11186a.h();
        if (jH == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jH + this.f11187b;
    }

    public q j() {
        return this.f11186a;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long k(long j5, R0.r rVar) {
        return this.f11186a.k(j5 - this.f11187b, rVar) + this.f11187b;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long l(p002a1.x[] xVarArr, boolean[] zArr, Y0.q[] qVarArr, boolean[] zArr2, long j5) {
        Y0.q[] qVarArr2 = new Y0.q[qVarArr.length];
        int i5 = 0;
        while (true) {
            Y0.q qVarA = null;
            if (i5 >= qVarArr.length) {
                break;
            }
            a aVar = (a) qVarArr[i5];
            if (aVar != null) {
                qVarA = aVar.a();
            }
            qVarArr2[i5] = qVarA;
            i5++;
        }
        long jL = this.f11186a.l(xVarArr, zArr, qVarArr2, zArr2, j5 - this.f11187b);
        for (int i6 = 0; i6 < qVarArr.length; i6++) {
            Y0.q qVar = qVarArr2[i6];
            if (qVar == null) {
                qVarArr[i6] = null;
            } else {
                Y0.q qVar2 = qVarArr[i6];
                if (qVar2 == null || ((a) qVar2).a() != qVar) {
                    qVarArr[i6] = new a(qVar, this.f11187b);
                }
            }
        }
        return jL + this.f11187b;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void m() throws IOException {
        this.f11186a.m();
    }

    @Override // androidx.media3.exoplayer.source.G.a
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void i(q qVar) {
        ((q.a) C0574a.e(this.f11188c)).i(this);
    }

    @Override // androidx.media3.exoplayer.source.q
    public void o(q.a aVar, long j5) {
        this.f11188c = aVar;
        this.f11186a.o(this, j5 - this.f11187b);
    }

    @Override // androidx.media3.exoplayer.source.q
    public Y0.v p() {
        return this.f11186a.p();
    }

    @Override // androidx.media3.exoplayer.source.q
    public void t(long j5, boolean z4) {
        this.f11186a.t(j5 - this.f11187b, z4);
    }
}
