package androidx.media3.exoplayer.source;

import M0.C1466a;
import androidx.media3.exoplayer.T;
import java.io.IOException;

/* JADX INFO: compiled from: MaskingMediaPeriod.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o implements q, q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r.b f20642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f20643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p002a1.b f20644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private r f20645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q f20646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private q.a f20647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f20648g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f20649h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f20650i = -9223372036854775807L;

    /* JADX INFO: compiled from: MaskingMediaPeriod.java */
    public interface a {
        void a(r.b bVar, IOException iOException);

        void b(r.b bVar);
    }

    public o(r.b bVar, p002a1.b bVar2, long j10) {
        this.f20642a = bVar;
        this.f20644c = bVar2;
        this.f20643b = j10;
    }

    private long r(long j10) {
        long j11 = this.f20650i;
        return j11 != -9223372036854775807L ? j11 : j10;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean a(T t10) {
        q qVar = this.f20646e;
        return qVar != null && qVar.a(t10);
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long b() {
        return ((q) M0.G.h(this.f20646e)).b();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean c() {
        q qVar = this.f20646e;
        return qVar != null && qVar.c();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long d() {
        return ((q) M0.G.h(this.f20646e)).d();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public void e(long j10) {
        ((q) M0.G.h(this.f20646e)).e(j10);
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public void f(q qVar) {
        ((q.a) M0.G.h(this.f20647f)).f(this);
        a aVar = this.f20648g;
        if (aVar != null) {
            aVar.b(this.f20642a);
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public long h(long j10) {
        return ((q) M0.G.h(this.f20646e)).h(j10);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long i(long j10, Q0.r rVar) {
        return ((q) M0.G.h(this.f20646e)).i(j10, rVar);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long j() {
        return ((q) M0.G.h(this.f20646e)).j();
    }

    public void k(r.b bVar) {
        long jR = r(this.f20643b);
        q qVarH = ((r) C1466a.e(this.f20645d)).h(bVar, this.f20644c, jR);
        this.f20646e = qVarH;
        if (this.f20647f != null) {
            qVarH.p(this, jR);
        }
    }

    public long l() {
        return this.f20650i;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void m() throws IOException {
        try {
            q qVar = this.f20646e;
            if (qVar != null) {
                qVar.m();
                return;
            }
            r rVar = this.f20645d;
            if (rVar != null) {
                rVar.n();
            }
        } catch (IOException e10) {
            a aVar = this.f20648g;
            if (aVar == null) {
                throw e10;
            }
            if (this.f20649h) {
                return;
            }
            this.f20649h = true;
            aVar.a(this.f20642a, e10);
        }
    }

    public long n() {
        return this.f20643b;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long o(Z0.x[] xVarArr, boolean[] zArr, X0.q[] qVarArr, boolean[] zArr2, long j10) {
        long j11 = this.f20650i;
        if (j11 != -9223372036854775807L && j10 == this.f20643b) {
            j10 = j11;
        }
        this.f20650i = -9223372036854775807L;
        return ((q) M0.G.h(this.f20646e)).o(xVarArr, zArr, qVarArr, zArr2, j10);
    }

    @Override // androidx.media3.exoplayer.source.q
    public void p(q.a aVar, long j10) {
        this.f20647f = aVar;
        q qVar = this.f20646e;
        if (qVar != null) {
            qVar.p(this, r(this.f20643b));
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public X0.v q() {
        return ((q) M0.G.h(this.f20646e)).q();
    }

    @Override // androidx.media3.exoplayer.source.G.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void g(q qVar) {
        ((q.a) M0.G.h(this.f20647f)).g(this);
    }

    @Override // androidx.media3.exoplayer.source.q
    public void t(long j10, boolean z10) {
        ((q) M0.G.h(this.f20646e)).t(j10, z10);
    }

    public void u(long j10) {
        this.f20650i = j10;
    }

    public void v() {
        if (this.f20646e != null) {
            ((r) C1466a.e(this.f20645d)).g(this.f20646e);
        }
    }

    public void w(r rVar) {
        C1466a.g(this.f20645d == null);
        this.f20645d = rVar;
    }
}
