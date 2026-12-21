package androidx.media3.exoplayer.video;

import J0.L;
import M0.A;
import M0.C1466a;
import M0.o;
import androidx.media3.exoplayer.ExoPlaybackException;

/* JADX INFO: compiled from: VideoFrameRenderControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f20837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f20838b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private L f20843g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f20845i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g.a f20839c = new g.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A<L> f20840d = new A<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final A<Long> f20841e = new A<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o f20842f = new o();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private L f20844h = L.f3286e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f20846j = -9223372036854775807L;

    /* JADX INFO: compiled from: VideoFrameRenderControl.java */
    interface a {
        void a();

        void b(long j10, long j11, long j12, boolean z10);

        void c(L l10);
    }

    public h(a aVar, g gVar) {
        this.f20837a = aVar;
        this.f20838b = gVar;
    }

    private void a() {
        C1466a.i(Long.valueOf(this.f20842f.d()));
        this.f20837a.a();
    }

    private static <T> T c(A<T> a10) {
        C1466a.a(a10.l() > 0);
        while (a10.l() > 1) {
            a10.i();
        }
        return (T) C1466a.e(a10.i());
    }

    private boolean f(long j10) {
        Long lJ = this.f20841e.j(j10);
        if (lJ == null || lJ.longValue() == this.f20845i) {
            return false;
        }
        this.f20845i = lJ.longValue();
        return true;
    }

    private boolean g(long j10) {
        L lJ = this.f20840d.j(j10);
        if (lJ == null || lJ.equals(L.f3286e) || lJ.equals(this.f20844h)) {
            return false;
        }
        this.f20844h = lJ;
        return true;
    }

    private void j(boolean z10) {
        long jLongValue = ((Long) C1466a.i(Long.valueOf(this.f20842f.d()))).longValue();
        if (g(jLongValue)) {
            this.f20837a.c(this.f20844h);
        }
        this.f20837a.b(z10 ? -1L : this.f20839c.g(), jLongValue, this.f20845i, this.f20838b.i());
    }

    public void b() {
        this.f20842f.a();
        this.f20846j = -9223372036854775807L;
        if (this.f20841e.l() > 0) {
            Long l10 = (Long) c(this.f20841e);
            l10.longValue();
            this.f20841e.a(0L, l10);
        }
        if (this.f20843g != null) {
            this.f20840d.c();
        } else if (this.f20840d.l() > 0) {
            this.f20843g = (L) c(this.f20840d);
        }
    }

    public boolean d(long j10) {
        long j11 = this.f20846j;
        return j11 != -9223372036854775807L && j11 >= j10;
    }

    public boolean e() {
        return this.f20838b.d(true);
    }

    public void h(long j10, long j11) {
        this.f20841e.a(j10, Long.valueOf(j11));
    }

    public void i(long j10, long j11) throws ExoPlaybackException {
        while (!this.f20842f.c()) {
            long jB = this.f20842f.b();
            if (f(jB)) {
                this.f20838b.j();
            }
            int iC = this.f20838b.c(jB, j10, j11, this.f20845i, false, this.f20839c);
            if (iC == 0 || iC == 1) {
                this.f20846j = jB;
                j(iC == 0);
            } else if (iC != 2 && iC != 3 && iC != 4) {
                if (iC != 5) {
                    throw new IllegalStateException(String.valueOf(iC));
                }
                return;
            } else {
                this.f20846j = jB;
                a();
            }
        }
    }

    public void k(float f10) {
        C1466a.a(f10 > 0.0f);
        this.f20838b.r(f10);
    }
}
