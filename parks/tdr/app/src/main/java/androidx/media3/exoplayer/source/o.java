package androidx.media3.exoplayer.source;

import N0.C0574a;
import androidx.media3.exoplayer.T;
import java.io.IOException;

/* JADX INFO: compiled from: MaskingMediaPeriod.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o implements q, q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r.b f11290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f11291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p008b1.b f11292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private r f11293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q f11294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private q.a f11295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f11296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f11297h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11298i = -9223372036854775807L;

    /* JADX INFO: compiled from: MaskingMediaPeriod.java */
    public interface a {
        void a(r.b bVar, IOException iOException);

        void b(r.b bVar);
    }

    public o(r.b bVar, p008b1.b bVar2, long j5) {
        this.f11290a = bVar;
        this.f11292c = bVar2;
        this.f11291b = j5;
    }

    private long r(long j5) {
        long j6 = this.f11298i;
        return j6 != -9223372036854775807L ? j6 : j5;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean a(T t5) {
        q qVar = this.f11294e;
        return qVar != null && qVar.a(t5);
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long b() {
        return ((q) N0.G.h(this.f11294e)).b();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean c() {
        q qVar = this.f11294e;
        return qVar != null && qVar.c();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long d() {
        return ((q) N0.G.h(this.f11294e)).d();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public void e(long j5) {
        ((q) N0.G.h(this.f11294e)).e(j5);
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public void f(q qVar) {
        ((q.a) N0.G.h(this.f11295f)).f(this);
        a aVar = this.f11296g;
        if (aVar != null) {
            aVar.b(this.f11290a);
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public long g(long j5) {
        return ((q) N0.G.h(this.f11294e)).g(j5);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long h() {
        return ((q) N0.G.h(this.f11294e)).h();
    }

    public void j(r.b bVar) {
        long jR = r(this.f11291b);
        q qVarD = ((r) C0574a.e(this.f11293d)).d(bVar, this.f11292c, jR);
        this.f11294e = qVarD;
        if (this.f11295f != null) {
            qVarD.o(this, jR);
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public long k(long j5, R0.r rVar) {
        return ((q) N0.G.h(this.f11294e)).k(j5, rVar);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long l(p002a1.x[] xVarArr, boolean[] zArr, Y0.q[] qVarArr, boolean[] zArr2, long j5) {
        long j6 = this.f11298i;
        if (j6 != -9223372036854775807L && j5 == this.f11291b) {
            j5 = j6;
        }
        this.f11298i = -9223372036854775807L;
        return ((q) N0.G.h(this.f11294e)).l(xVarArr, zArr, qVarArr, zArr2, j5);
    }

    @Override // androidx.media3.exoplayer.source.q
    public void m() throws IOException {
        try {
            q qVar = this.f11294e;
            if (qVar != null) {
                qVar.m();
                return;
            }
            r rVar = this.f11293d;
            if (rVar != null) {
                rVar.n();
            }
        } catch (IOException e5) {
            a aVar = this.f11296g;
            if (aVar == null) {
                throw e5;
            }
            if (this.f11297h) {
                return;
            }
            this.f11297h = true;
            aVar.a(this.f11290a, e5);
        }
    }

    public long n() {
        return this.f11298i;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void o(q.a aVar, long j5) {
        this.f11295f = aVar;
        q qVar = this.f11294e;
        if (qVar != null) {
            qVar.o(this, r(this.f11291b));
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public Y0.v p() {
        return ((q) N0.G.h(this.f11294e)).p();
    }

    public long q() {
        return this.f11291b;
    }

    @Override // androidx.media3.exoplayer.source.G.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void i(q qVar) {
        ((q.a) N0.G.h(this.f11295f)).i(this);
    }

    @Override // androidx.media3.exoplayer.source.q
    public void t(long j5, boolean z4) {
        ((q) N0.G.h(this.f11294e)).t(j5, z4);
    }

    public void u(long j5) {
        this.f11298i = j5;
    }

    public void v() {
        if (this.f11294e != null) {
            ((r) C0574a.e(this.f11293d)).h(this.f11294e);
        }
    }

    public void w(r rVar) {
        C0574a.g(this.f11293d == null);
        this.f11293d = rVar;
    }
}
