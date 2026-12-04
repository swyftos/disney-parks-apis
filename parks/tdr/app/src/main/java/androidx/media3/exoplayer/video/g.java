package androidx.media3.exoplayer.video;

import N0.G;
import N0.InterfaceC0576c;
import android.content.Context;
import android.view.Surface;
import androidx.media3.exoplayer.ExoPlaybackException;

/* JADX INFO: compiled from: VideoFrameReleaseControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f11471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p013c1.i f11472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f11473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11474d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f11477g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f11480j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11475e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f11476f = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11478h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11479i = -9223372036854775807L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f11481k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private InterfaceC0576c f11482l = InterfaceC0576c.f3069a;

    /* JADX INFO: compiled from: VideoFrameReleaseControl.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f11483a = -9223372036854775807L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f11484b = -9223372036854775807L;

        /* JADX INFO: Access modifiers changed from: private */
        public void h() {
            this.f11483a = -9223372036854775807L;
            this.f11484b = -9223372036854775807L;
        }

        public long f() {
            return this.f11483a;
        }

        public long g() {
            return this.f11484b;
        }
    }

    /* JADX INFO: compiled from: VideoFrameReleaseControl.java */
    public interface b {
        boolean C(long j5, long j6);

        boolean F(long j5, long j6, long j7, boolean z4, boolean z5) throws ExoPlaybackException;

        boolean N(long j5, long j6, boolean z4);
    }

    public g(Context context, b bVar, long j5) {
        this.f11471a = bVar;
        this.f11473c = j5;
        this.f11472b = new p013c1.i(context);
    }

    private long b(long j5, long j6, long j7) {
        long j8 = (long) ((j7 - j5) / ((double) this.f11481k));
        return this.f11474d ? j8 - (G.L0(this.f11482l.c()) - j6) : j8;
    }

    private void f(int i5) {
        this.f11475e = Math.min(this.f11475e, i5);
    }

    private boolean s(long j5, long j6, long j7) {
        if (this.f11479i != -9223372036854775807L && !this.f11480j) {
            return false;
        }
        int i5 = this.f11475e;
        if (i5 == 0) {
            return this.f11474d;
        }
        if (i5 == 1) {
            return true;
        }
        if (i5 == 2) {
            return j5 >= j7;
        }
        if (i5 == 3) {
            return this.f11474d && this.f11471a.C(j6, G.L0(this.f11482l.c()) - this.f11477g);
        }
        throw new IllegalStateException();
    }

    public void a() {
        if (this.f11475e == 0) {
            this.f11475e = 1;
        }
    }

    public int c(long j5, long j6, long j7, long j8, boolean z4, a aVar) throws ExoPlaybackException {
        aVar.h();
        if (this.f11476f == -9223372036854775807L) {
            this.f11476f = j6;
        }
        if (this.f11478h != j5) {
            this.f11472b.h(j5);
            this.f11478h = j5;
        }
        aVar.f11483a = b(j6, j7, j5);
        if (s(j6, aVar.f11483a, j8)) {
            return 0;
        }
        if (!this.f11474d || j6 == this.f11476f) {
            return 5;
        }
        long jB = this.f11482l.b();
        aVar.f11484b = this.f11472b.b((aVar.f11483a * 1000) + jB);
        aVar.f11483a = (aVar.f11484b - jB) / 1000;
        boolean z5 = (this.f11479i == -9223372036854775807L || this.f11480j) ? false : true;
        if (this.f11471a.F(aVar.f11483a, j6, j7, z4, z5)) {
            return 4;
        }
        if (this.f11471a.N(aVar.f11483a, j7, z4)) {
            return z5 ? 3 : 2;
        }
        return aVar.f11483a > 50000 ? 5 : 1;
    }

    public boolean d(boolean z4) {
        if (z4 && this.f11475e == 3) {
            this.f11479i = -9223372036854775807L;
            return true;
        }
        if (this.f11479i == -9223372036854775807L) {
            return false;
        }
        if (this.f11482l.c() < this.f11479i) {
            return true;
        }
        this.f11479i = -9223372036854775807L;
        return false;
    }

    public void e(boolean z4) {
        this.f11480j = z4;
        this.f11479i = this.f11473c > 0 ? this.f11482l.c() + this.f11473c : -9223372036854775807L;
    }

    public void g() {
        f(0);
    }

    public void h(boolean z4) {
        this.f11475e = z4 ? 1 : 0;
    }

    public boolean i() {
        boolean z4 = this.f11475e != 3;
        this.f11475e = 3;
        this.f11477g = G.L0(this.f11482l.c());
        return z4;
    }

    public void j() {
        f(2);
    }

    public void k() {
        this.f11474d = true;
        this.f11477g = G.L0(this.f11482l.c());
        this.f11472b.k();
    }

    public void l() {
        this.f11474d = false;
        this.f11479i = -9223372036854775807L;
        this.f11472b.l();
    }

    public void m() {
        this.f11472b.j();
        this.f11478h = -9223372036854775807L;
        this.f11476f = -9223372036854775807L;
        f(1);
        this.f11479i = -9223372036854775807L;
    }

    public void n(int i5) {
        this.f11472b.o(i5);
    }

    public void o(InterfaceC0576c interfaceC0576c) {
        this.f11482l = interfaceC0576c;
    }

    public void p(float f5) {
        this.f11472b.g(f5);
    }

    public void q(Surface surface) {
        this.f11472b.m(surface);
        f(1);
    }

    public void r(float f5) {
        if (f5 == this.f11481k) {
            return;
        }
        this.f11481k = f5;
        this.f11472b.i(f5);
    }
}
