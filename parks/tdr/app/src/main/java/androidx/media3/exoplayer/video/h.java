package androidx.media3.exoplayer.video;

import K0.L;
import N0.A;
import N0.C0574a;
import N0.o;
import androidx.media3.exoplayer.ExoPlaybackException;

/* JADX INFO: compiled from: VideoFrameRenderControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f11485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f11486b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private L f11491g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11493i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g.a f11487c = new g.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A<L> f11488d = new A<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final A<Long> f11489e = new A<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o f11490f = new o();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private L f11492h = L.f1731e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f11494j = -9223372036854775807L;

    /* JADX INFO: compiled from: VideoFrameRenderControl.java */
    interface a {
        void a();

        void b(long j5, long j6, long j7, boolean z4);

        void f(L l5);
    }

    public h(a aVar, g gVar) {
        this.f11485a = aVar;
        this.f11486b = gVar;
    }

    private void a() {
        C0574a.i(Long.valueOf(this.f11490f.d()));
        this.f11485a.a();
    }

    private static <T> T c(A<T> a5) {
        C0574a.a(a5.l() > 0);
        while (a5.l() > 1) {
            a5.i();
        }
        return (T) C0574a.e(a5.i());
    }

    private boolean f(long j5) {
        Long lJ = this.f11489e.j(j5);
        if (lJ == null || lJ.longValue() == this.f11493i) {
            return false;
        }
        this.f11493i = lJ.longValue();
        return true;
    }

    private boolean g(long j5) {
        L lJ = this.f11488d.j(j5);
        if (lJ == null || lJ.equals(L.f1731e) || lJ.equals(this.f11492h)) {
            return false;
        }
        this.f11492h = lJ;
        return true;
    }

    private void j(boolean z4) {
        long jLongValue = ((Long) C0574a.i(Long.valueOf(this.f11490f.d()))).longValue();
        if (g(jLongValue)) {
            this.f11485a.f(this.f11492h);
        }
        this.f11485a.b(z4 ? -1L : this.f11487c.g(), jLongValue, this.f11493i, this.f11486b.i());
    }

    public void b() {
        this.f11490f.a();
        this.f11494j = -9223372036854775807L;
        if (this.f11489e.l() > 0) {
            Long l5 = (Long) c(this.f11489e);
            l5.longValue();
            this.f11489e.a(0L, l5);
        }
        if (this.f11491g != null) {
            this.f11488d.c();
        } else if (this.f11488d.l() > 0) {
            this.f11491g = (L) c(this.f11488d);
        }
    }

    public boolean d(long j5) {
        long j6 = this.f11494j;
        return j6 != -9223372036854775807L && j6 >= j5;
    }

    public boolean e() {
        return this.f11486b.d(true);
    }

    public void h(long j5, long j6) {
        this.f11489e.a(j5, Long.valueOf(j6));
    }

    public void i(long j5, long j6) throws ExoPlaybackException {
        while (!this.f11490f.c()) {
            long jB = this.f11490f.b();
            if (f(jB)) {
                this.f11486b.j();
            }
            int iC = this.f11486b.c(jB, j5, j6, this.f11493i, false, this.f11487c);
            if (iC == 0 || iC == 1) {
                this.f11494j = jB;
                j(iC == 0);
            } else if (iC != 2 && iC != 3 && iC != 4) {
                if (iC != 5) {
                    throw new IllegalStateException(String.valueOf(iC));
                }
                return;
            } else {
                this.f11494j = jB;
                a();
            }
        }
    }

    public void k(float f5) {
        C0574a.a(f5 > 0.0f);
        this.f11486b.r(f5);
    }
}
