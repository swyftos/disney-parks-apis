package androidx.media3.exoplayer;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: compiled from: PlaybackInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class m0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final androidx.media3.exoplayer.source.r.b f10777u = new androidx.media3.exoplayer.source.r.b(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K0.E f10778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.media3.exoplayer.source.r.b f10779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ExoPlaybackException f10783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f10784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Y0.v f10785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p002a1.D f10786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<K0.x> f10787j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.media3.exoplayer.source.r.b f10788k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f10789l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f10790m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f10791n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final K0.z f10792o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f10793p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f10794q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile long f10795r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile long f10796s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile long f10797t;

    public m0(K0.E e5, androidx.media3.exoplayer.source.r.b bVar, long j5, long j6, int i5, ExoPlaybackException exoPlaybackException, boolean z4, Y0.v vVar, p002a1.D d5, List<K0.x> list, androidx.media3.exoplayer.source.r.b bVar2, boolean z5, int i6, int i7, K0.z zVar, long j7, long j8, long j9, long j10, boolean z6) {
        this.f10778a = e5;
        this.f10779b = bVar;
        this.f10780c = j5;
        this.f10781d = j6;
        this.f10782e = i5;
        this.f10783f = exoPlaybackException;
        this.f10784g = z4;
        this.f10785h = vVar;
        this.f10786i = d5;
        this.f10787j = list;
        this.f10788k = bVar2;
        this.f10789l = z5;
        this.f10790m = i6;
        this.f10791n = i7;
        this.f10792o = zVar;
        this.f10794q = j7;
        this.f10795r = j8;
        this.f10796s = j9;
        this.f10797t = j10;
        this.f10793p = z6;
    }

    public static m0 k(p002a1.D d5) {
        K0.E e5 = K0.E.f1561a;
        androidx.media3.exoplayer.source.r.b bVar = f10777u;
        return new m0(e5, bVar, -9223372036854775807L, 0L, 1, null, false, Y0.v.f5324d, d5, v5.t.z(), bVar, false, 1, 0, K0.z.f2222d, 0L, 0L, 0L, 0L, false);
    }

    public static androidx.media3.exoplayer.source.r.b l() {
        return f10777u;
    }

    public m0 a() {
        return new m0(this.f10778a, this.f10779b, this.f10780c, this.f10781d, this.f10782e, this.f10783f, this.f10784g, this.f10785h, this.f10786i, this.f10787j, this.f10788k, this.f10789l, this.f10790m, this.f10791n, this.f10792o, this.f10794q, this.f10795r, m(), SystemClock.elapsedRealtime(), this.f10793p);
    }

    public m0 b(boolean z4) {
        return new m0(this.f10778a, this.f10779b, this.f10780c, this.f10781d, this.f10782e, this.f10783f, z4, this.f10785h, this.f10786i, this.f10787j, this.f10788k, this.f10789l, this.f10790m, this.f10791n, this.f10792o, this.f10794q, this.f10795r, this.f10796s, this.f10797t, this.f10793p);
    }

    public m0 c(androidx.media3.exoplayer.source.r.b bVar) {
        return new m0(this.f10778a, this.f10779b, this.f10780c, this.f10781d, this.f10782e, this.f10783f, this.f10784g, this.f10785h, this.f10786i, this.f10787j, bVar, this.f10789l, this.f10790m, this.f10791n, this.f10792o, this.f10794q, this.f10795r, this.f10796s, this.f10797t, this.f10793p);
    }

    public m0 d(androidx.media3.exoplayer.source.r.b bVar, long j5, long j6, long j7, long j8, Y0.v vVar, p002a1.D d5, List<K0.x> list) {
        return new m0(this.f10778a, bVar, j6, j7, this.f10782e, this.f10783f, this.f10784g, vVar, d5, list, this.f10788k, this.f10789l, this.f10790m, this.f10791n, this.f10792o, this.f10794q, j8, j5, SystemClock.elapsedRealtime(), this.f10793p);
    }

    public m0 e(boolean z4, int i5, int i6) {
        return new m0(this.f10778a, this.f10779b, this.f10780c, this.f10781d, this.f10782e, this.f10783f, this.f10784g, this.f10785h, this.f10786i, this.f10787j, this.f10788k, z4, i5, i6, this.f10792o, this.f10794q, this.f10795r, this.f10796s, this.f10797t, this.f10793p);
    }

    public m0 f(ExoPlaybackException exoPlaybackException) {
        return new m0(this.f10778a, this.f10779b, this.f10780c, this.f10781d, this.f10782e, exoPlaybackException, this.f10784g, this.f10785h, this.f10786i, this.f10787j, this.f10788k, this.f10789l, this.f10790m, this.f10791n, this.f10792o, this.f10794q, this.f10795r, this.f10796s, this.f10797t, this.f10793p);
    }

    public m0 g(K0.z zVar) {
        return new m0(this.f10778a, this.f10779b, this.f10780c, this.f10781d, this.f10782e, this.f10783f, this.f10784g, this.f10785h, this.f10786i, this.f10787j, this.f10788k, this.f10789l, this.f10790m, this.f10791n, zVar, this.f10794q, this.f10795r, this.f10796s, this.f10797t, this.f10793p);
    }

    public m0 h(int i5) {
        return new m0(this.f10778a, this.f10779b, this.f10780c, this.f10781d, i5, this.f10783f, this.f10784g, this.f10785h, this.f10786i, this.f10787j, this.f10788k, this.f10789l, this.f10790m, this.f10791n, this.f10792o, this.f10794q, this.f10795r, this.f10796s, this.f10797t, this.f10793p);
    }

    public m0 i(boolean z4) {
        return new m0(this.f10778a, this.f10779b, this.f10780c, this.f10781d, this.f10782e, this.f10783f, this.f10784g, this.f10785h, this.f10786i, this.f10787j, this.f10788k, this.f10789l, this.f10790m, this.f10791n, this.f10792o, this.f10794q, this.f10795r, this.f10796s, this.f10797t, z4);
    }

    public m0 j(K0.E e5) {
        return new m0(e5, this.f10779b, this.f10780c, this.f10781d, this.f10782e, this.f10783f, this.f10784g, this.f10785h, this.f10786i, this.f10787j, this.f10788k, this.f10789l, this.f10790m, this.f10791n, this.f10792o, this.f10794q, this.f10795r, this.f10796s, this.f10797t, this.f10793p);
    }

    public long m() {
        long j5;
        long j6;
        if (!n()) {
            return this.f10796s;
        }
        do {
            j5 = this.f10797t;
            j6 = this.f10796s;
        } while (j5 != this.f10797t);
        return N0.G.L0(N0.G.h1(j6) + ((long) ((SystemClock.elapsedRealtime() - j5) * this.f10792o.f2225a)));
    }

    public boolean n() {
        return this.f10782e == 3 && this.f10789l && this.f10791n == 0;
    }

    public void o(long j5) {
        this.f10796s = j5;
        this.f10797t = SystemClock.elapsedRealtime();
    }
}
