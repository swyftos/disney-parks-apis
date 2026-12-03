package androidx.media3.exoplayer;

import android.os.SystemClock;

/* JADX INFO: renamed from: androidx.media3.exoplayer.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultLivePlaybackSpeedControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0873e implements R0.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f10679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f10680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f10681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f10682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f10683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f10684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f10685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f10686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f10687i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f10688j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f10689k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f10690l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f10691m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f10692n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f10693o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f10694p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f10695q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f10696r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f10697s;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.e$b */
    /* JADX INFO: compiled from: DefaultLivePlaybackSpeedControl.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f10698a = 0.97f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f10699b = 1.03f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f10700c = 1000;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f10701d = 1.0E-7f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f10702e = N0.G.L0(20);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f10703f = N0.G.L0(500);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f10704g = 0.999f;

        public C0873e a() {
            return new C0873e(this.f10698a, this.f10699b, this.f10700c, this.f10701d, this.f10702e, this.f10703f, this.f10704g);
        }
    }

    private void f(long j5) {
        long j6 = this.f10696r + (this.f10697s * 3);
        if (this.f10691m > j6) {
            float fL0 = N0.G.L0(this.f10681c);
            this.f10691m = y5.h.c(new long[]{j6, this.f10688j, this.f10691m - (((long) ((this.f10694p - 1.0f) * fL0)) + ((long) ((this.f10692n - 1.0f) * fL0)))});
            return;
        }
        long jP = N0.G.p(j5 - ((long) (Math.max(0.0f, this.f10694p - 1.0f) / this.f10682d)), this.f10691m, j6);
        this.f10691m = jP;
        long j7 = this.f10690l;
        if (j7 == -9223372036854775807L || jP <= j7) {
            return;
        }
        this.f10691m = j7;
    }

    private void g() {
        long j5;
        long j6 = this.f10686h;
        if (j6 != -9223372036854775807L) {
            j5 = this.f10687i;
            if (j5 == -9223372036854775807L) {
                long j7 = this.f10689k;
                if (j7 != -9223372036854775807L && j6 < j7) {
                    j6 = j7;
                }
                j5 = this.f10690l;
                if (j5 == -9223372036854775807L || j6 <= j5) {
                    j5 = j6;
                }
            }
        } else {
            j5 = -9223372036854775807L;
        }
        if (this.f10688j == j5) {
            return;
        }
        this.f10688j = j5;
        this.f10691m = j5;
        this.f10696r = -9223372036854775807L;
        this.f10697s = -9223372036854775807L;
        this.f10695q = -9223372036854775807L;
    }

    private static long h(long j5, long j6, float f5) {
        return (long) ((j5 * f5) + ((1.0f - f5) * j6));
    }

    private void i(long j5, long j6) {
        long j7 = j5 - j6;
        long j8 = this.f10696r;
        if (j8 == -9223372036854775807L) {
            this.f10696r = j7;
            this.f10697s = 0L;
        } else {
            long jMax = Math.max(j7, h(j8, j7, this.f10685g));
            this.f10696r = jMax;
            this.f10697s = h(this.f10697s, Math.abs(j7 - jMax), this.f10685g);
        }
    }

    @Override // R0.n
    public void a(K0.u.g gVar) {
        this.f10686h = N0.G.L0(gVar.f2053a);
        this.f10689k = N0.G.L0(gVar.f2054b);
        this.f10690l = N0.G.L0(gVar.f2055c);
        float f5 = gVar.f2056d;
        if (f5 == -3.4028235E38f) {
            f5 = this.f10679a;
        }
        this.f10693o = f5;
        float f6 = gVar.f2057e;
        if (f6 == -3.4028235E38f) {
            f6 = this.f10680b;
        }
        this.f10692n = f6;
        if (f5 == 1.0f && f6 == 1.0f) {
            this.f10686h = -9223372036854775807L;
        }
        g();
    }

    @Override // R0.n
    public float b(long j5, long j6) {
        if (this.f10686h == -9223372036854775807L) {
            return 1.0f;
        }
        i(j5, j6);
        if (this.f10695q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f10695q < this.f10681c) {
            return this.f10694p;
        }
        this.f10695q = SystemClock.elapsedRealtime();
        f(j5);
        long j7 = j5 - this.f10691m;
        if (Math.abs(j7) < this.f10683e) {
            this.f10694p = 1.0f;
        } else {
            this.f10694p = N0.G.n((this.f10682d * j7) + 1.0f, this.f10693o, this.f10692n);
        }
        return this.f10694p;
    }

    @Override // R0.n
    public long c() {
        return this.f10691m;
    }

    @Override // R0.n
    public void d() {
        long j5 = this.f10691m;
        if (j5 == -9223372036854775807L) {
            return;
        }
        long j6 = j5 + this.f10684f;
        this.f10691m = j6;
        long j7 = this.f10690l;
        if (j7 != -9223372036854775807L && j6 > j7) {
            this.f10691m = j7;
        }
        this.f10695q = -9223372036854775807L;
    }

    @Override // R0.n
    public void e(long j5) {
        this.f10687i = j5;
        g();
    }

    private C0873e(float f5, float f6, long j5, float f7, long j6, long j7, float f8) {
        this.f10679a = f5;
        this.f10680b = f6;
        this.f10681c = j5;
        this.f10682d = f7;
        this.f10683e = j6;
        this.f10684f = j7;
        this.f10685g = f8;
        this.f10686h = -9223372036854775807L;
        this.f10687i = -9223372036854775807L;
        this.f10689k = -9223372036854775807L;
        this.f10690l = -9223372036854775807L;
        this.f10693o = f5;
        this.f10692n = f6;
        this.f10694p = 1.0f;
        this.f10695q = -9223372036854775807L;
        this.f10688j = -9223372036854775807L;
        this.f10691m = -9223372036854775807L;
        this.f10696r = -9223372036854775807L;
        this.f10697s = -9223372036854775807L;
    }
}
