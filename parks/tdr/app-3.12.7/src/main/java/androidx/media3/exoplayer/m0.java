package androidx.media3.exoplayer;

import android.os.SystemClock;
import java.util.List;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: PlaybackInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class m0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final androidx.media3.exoplayer.source.r.b f20129u = new androidx.media3.exoplayer.source.r.b(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J0.E f20130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.media3.exoplayer.source.r.b f20131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f20132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f20133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ExoPlaybackException f20135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f20136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final X0.v f20137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Z0.D f20138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<J0.x> f20139j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.media3.exoplayer.source.r.b f20140k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f20141l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f20142m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f20143n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final J0.z f20144o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f20145p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f20146q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile long f20147r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile long f20148s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile long f20149t;

    public m0(J0.E e10, androidx.media3.exoplayer.source.r.b bVar, long j10, long j11, int i10, ExoPlaybackException exoPlaybackException, boolean z10, X0.v vVar, Z0.D d10, List<J0.x> list, androidx.media3.exoplayer.source.r.b bVar2, boolean z11, int i11, int i12, J0.z zVar, long j12, long j13, long j14, long j15, boolean z12) {
        this.f20130a = e10;
        this.f20131b = bVar;
        this.f20132c = j10;
        this.f20133d = j11;
        this.f20134e = i10;
        this.f20135f = exoPlaybackException;
        this.f20136g = z10;
        this.f20137h = vVar;
        this.f20138i = d10;
        this.f20139j = list;
        this.f20140k = bVar2;
        this.f20141l = z11;
        this.f20142m = i11;
        this.f20143n = i12;
        this.f20144o = zVar;
        this.f20146q = j12;
        this.f20147r = j13;
        this.f20148s = j14;
        this.f20149t = j15;
        this.f20145p = z12;
    }

    public static m0 k(Z0.D d10) {
        J0.E e10 = J0.E.f3116a;
        androidx.media3.exoplayer.source.r.b bVar = f20129u;
        return new m0(e10, bVar, -9223372036854775807L, 0L, 1, null, false, X0.v.f13081d, d10, AbstractC5173t.B(), bVar, false, 1, 0, J0.z.f3777d, 0L, 0L, 0L, 0L, false);
    }

    public static androidx.media3.exoplayer.source.r.b l() {
        return f20129u;
    }

    public m0 a() {
        return new m0(this.f20130a, this.f20131b, this.f20132c, this.f20133d, this.f20134e, this.f20135f, this.f20136g, this.f20137h, this.f20138i, this.f20139j, this.f20140k, this.f20141l, this.f20142m, this.f20143n, this.f20144o, this.f20146q, this.f20147r, m(), SystemClock.elapsedRealtime(), this.f20145p);
    }

    public m0 b(boolean z10) {
        return new m0(this.f20130a, this.f20131b, this.f20132c, this.f20133d, this.f20134e, this.f20135f, z10, this.f20137h, this.f20138i, this.f20139j, this.f20140k, this.f20141l, this.f20142m, this.f20143n, this.f20144o, this.f20146q, this.f20147r, this.f20148s, this.f20149t, this.f20145p);
    }

    public m0 c(androidx.media3.exoplayer.source.r.b bVar) {
        return new m0(this.f20130a, this.f20131b, this.f20132c, this.f20133d, this.f20134e, this.f20135f, this.f20136g, this.f20137h, this.f20138i, this.f20139j, bVar, this.f20141l, this.f20142m, this.f20143n, this.f20144o, this.f20146q, this.f20147r, this.f20148s, this.f20149t, this.f20145p);
    }

    public m0 d(androidx.media3.exoplayer.source.r.b bVar, long j10, long j11, long j12, long j13, X0.v vVar, Z0.D d10, List<J0.x> list) {
        return new m0(this.f20130a, bVar, j11, j12, this.f20134e, this.f20135f, this.f20136g, vVar, d10, list, this.f20140k, this.f20141l, this.f20142m, this.f20143n, this.f20144o, this.f20146q, j13, j10, SystemClock.elapsedRealtime(), this.f20145p);
    }

    public m0 e(boolean z10, int i10, int i11) {
        return new m0(this.f20130a, this.f20131b, this.f20132c, this.f20133d, this.f20134e, this.f20135f, this.f20136g, this.f20137h, this.f20138i, this.f20139j, this.f20140k, z10, i10, i11, this.f20144o, this.f20146q, this.f20147r, this.f20148s, this.f20149t, this.f20145p);
    }

    public m0 f(ExoPlaybackException exoPlaybackException) {
        return new m0(this.f20130a, this.f20131b, this.f20132c, this.f20133d, this.f20134e, exoPlaybackException, this.f20136g, this.f20137h, this.f20138i, this.f20139j, this.f20140k, this.f20141l, this.f20142m, this.f20143n, this.f20144o, this.f20146q, this.f20147r, this.f20148s, this.f20149t, this.f20145p);
    }

    public m0 g(J0.z zVar) {
        return new m0(this.f20130a, this.f20131b, this.f20132c, this.f20133d, this.f20134e, this.f20135f, this.f20136g, this.f20137h, this.f20138i, this.f20139j, this.f20140k, this.f20141l, this.f20142m, this.f20143n, zVar, this.f20146q, this.f20147r, this.f20148s, this.f20149t, this.f20145p);
    }

    public m0 h(int i10) {
        return new m0(this.f20130a, this.f20131b, this.f20132c, this.f20133d, i10, this.f20135f, this.f20136g, this.f20137h, this.f20138i, this.f20139j, this.f20140k, this.f20141l, this.f20142m, this.f20143n, this.f20144o, this.f20146q, this.f20147r, this.f20148s, this.f20149t, this.f20145p);
    }

    public m0 i(boolean z10) {
        return new m0(this.f20130a, this.f20131b, this.f20132c, this.f20133d, this.f20134e, this.f20135f, this.f20136g, this.f20137h, this.f20138i, this.f20139j, this.f20140k, this.f20141l, this.f20142m, this.f20143n, this.f20144o, this.f20146q, this.f20147r, this.f20148s, this.f20149t, z10);
    }

    public m0 j(J0.E e10) {
        return new m0(e10, this.f20131b, this.f20132c, this.f20133d, this.f20134e, this.f20135f, this.f20136g, this.f20137h, this.f20138i, this.f20139j, this.f20140k, this.f20141l, this.f20142m, this.f20143n, this.f20144o, this.f20146q, this.f20147r, this.f20148s, this.f20149t, this.f20145p);
    }

    public long m() {
        long j10;
        long j11;
        if (!n()) {
            return this.f20148s;
        }
        do {
            j10 = this.f20149t;
            j11 = this.f20148s;
        } while (j10 != this.f20149t);
        return M0.G.L0(M0.G.h1(j11) + ((long) ((SystemClock.elapsedRealtime() - j10) * this.f20144o.f3780a)));
    }

    public boolean n() {
        return this.f20134e == 3 && this.f20141l && this.f20143n == 0;
    }

    public void o(long j10) {
        this.f20148s = j10;
        this.f20149t = SystemClock.elapsedRealtime();
    }
}
