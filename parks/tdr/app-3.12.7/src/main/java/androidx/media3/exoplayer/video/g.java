package androidx.media3.exoplayer.video;

import M0.G;
import M0.InterfaceC1468c;
import android.content.Context;
import android.view.Surface;
import androidx.media3.exoplayer.ExoPlaybackException;

/* JADX INFO: compiled from: VideoFrameReleaseControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f20823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p016b1.i f20824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f20825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f20826d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f20829g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f20832j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f20827e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f20828f = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f20830h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f20831i = -9223372036854775807L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f20833k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private InterfaceC1468c f20834l = InterfaceC1468c.f7416a;

    /* JADX INFO: compiled from: VideoFrameReleaseControl.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f20835a = -9223372036854775807L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f20836b = -9223372036854775807L;

        /* JADX INFO: Access modifiers changed from: private */
        public void h() {
            this.f20835a = -9223372036854775807L;
            this.f20836b = -9223372036854775807L;
        }

        public long f() {
            return this.f20835a;
        }

        public long g() {
            return this.f20836b;
        }
    }

    /* JADX INFO: compiled from: VideoFrameReleaseControl.java */
    public interface b {
        boolean D(long j10, long j11);

        boolean F(long j10, long j11, long j12, boolean z10, boolean z11) throws ExoPlaybackException;

        boolean O(long j10, long j11, boolean z10);
    }

    public g(Context context, b bVar, long j10) {
        this.f20823a = bVar;
        this.f20825c = j10;
        this.f20824b = new p016b1.i(context);
    }

    private long b(long j10, long j11, long j12) {
        long j13 = (long) ((j12 - j10) / ((double) this.f20833k));
        return this.f20826d ? j13 - (G.L0(this.f20834l.c()) - j11) : j13;
    }

    private void f(int i10) {
        this.f20827e = Math.min(this.f20827e, i10);
    }

    private boolean s(long j10, long j11, long j12) {
        if (this.f20831i != -9223372036854775807L && !this.f20832j) {
            return false;
        }
        int i10 = this.f20827e;
        if (i10 == 0) {
            return this.f20826d;
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return j10 >= j12;
        }
        if (i10 == 3) {
            return this.f20826d && this.f20823a.D(j11, G.L0(this.f20834l.c()) - this.f20829g);
        }
        throw new IllegalStateException();
    }

    public void a() {
        if (this.f20827e == 0) {
            this.f20827e = 1;
        }
    }

    public int c(long j10, long j11, long j12, long j13, boolean z10, a aVar) throws ExoPlaybackException {
        aVar.h();
        if (this.f20828f == -9223372036854775807L) {
            this.f20828f = j11;
        }
        if (this.f20830h != j10) {
            this.f20824b.h(j10);
            this.f20830h = j10;
        }
        aVar.f20835a = b(j11, j12, j10);
        if (s(j11, aVar.f20835a, j13)) {
            return 0;
        }
        if (!this.f20826d || j11 == this.f20828f) {
            return 5;
        }
        long jB = this.f20834l.b();
        aVar.f20836b = this.f20824b.b((aVar.f20835a * 1000) + jB);
        aVar.f20835a = (aVar.f20836b - jB) / 1000;
        boolean z11 = (this.f20831i == -9223372036854775807L || this.f20832j) ? false : true;
        if (this.f20823a.F(aVar.f20835a, j11, j12, z10, z11)) {
            return 4;
        }
        if (this.f20823a.O(aVar.f20835a, j12, z10)) {
            return z11 ? 3 : 2;
        }
        return aVar.f20835a > 50000 ? 5 : 1;
    }

    public boolean d(boolean z10) {
        if (z10 && this.f20827e == 3) {
            this.f20831i = -9223372036854775807L;
            return true;
        }
        if (this.f20831i == -9223372036854775807L) {
            return false;
        }
        if (this.f20834l.c() < this.f20831i) {
            return true;
        }
        this.f20831i = -9223372036854775807L;
        return false;
    }

    public void e(boolean z10) {
        this.f20832j = z10;
        this.f20831i = this.f20825c > 0 ? this.f20834l.c() + this.f20825c : -9223372036854775807L;
    }

    public void g() {
        f(0);
    }

    public void h(boolean z10) {
        this.f20827e = z10 ? 1 : 0;
    }

    public boolean i() {
        boolean z10 = this.f20827e != 3;
        this.f20827e = 3;
        this.f20829g = G.L0(this.f20834l.c());
        return z10;
    }

    public void j() {
        f(2);
    }

    public void k() {
        this.f20826d = true;
        this.f20829g = G.L0(this.f20834l.c());
        this.f20824b.k();
    }

    public void l() {
        this.f20826d = false;
        this.f20831i = -9223372036854775807L;
        this.f20824b.l();
    }

    public void m() {
        this.f20824b.j();
        this.f20830h = -9223372036854775807L;
        this.f20828f = -9223372036854775807L;
        f(1);
        this.f20831i = -9223372036854775807L;
    }

    public void n(int i10) {
        this.f20824b.o(i10);
    }

    public void o(InterfaceC1468c interfaceC1468c) {
        this.f20834l = interfaceC1468c;
    }

    public void p(float f10) {
        this.f20824b.g(f10);
    }

    public void q(Surface surface) {
        this.f20824b.m(surface);
        f(1);
    }

    public void r(float f10) {
        if (f10 == this.f20833k) {
            return;
        }
        this.f20833k = f10;
        this.f20824b.i(f10);
    }
}
