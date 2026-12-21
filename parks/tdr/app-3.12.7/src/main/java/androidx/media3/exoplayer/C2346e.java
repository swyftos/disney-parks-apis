package androidx.media3.exoplayer;

import android.os.SystemClock;

/* JADX INFO: renamed from: androidx.media3.exoplayer.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultLivePlaybackSpeedControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C2346e implements Q0.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f20031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f20032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f20033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f20034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f20035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f20036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f20037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f20038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f20039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f20040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f20041k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f20042l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f20043m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f20044n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f20045o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f20046p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f20047q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f20048r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f20049s;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.e$b */
    /* JADX INFO: compiled from: DefaultLivePlaybackSpeedControl.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f20050a = 0.97f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f20051b = 1.03f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f20052c = 1000;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f20053d = 1.0E-7f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f20054e = M0.G.L0(20);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f20055f = M0.G.L0(500);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f20056g = 0.999f;

        public C2346e a() {
            return new C2346e(this.f20050a, this.f20051b, this.f20052c, this.f20053d, this.f20054e, this.f20055f, this.f20056g);
        }
    }

    private void f(long j10) {
        long j11 = this.f20048r + (this.f20049s * 3);
        if (this.f20043m > j11) {
            float fL0 = M0.G.L0(this.f20033c);
            this.f20043m = p306x5.h.c(j11, this.f20040j, this.f20043m - (((long) ((this.f20046p - 1.0f) * fL0)) + ((long) ((this.f20044n - 1.0f) * fL0))));
            return;
        }
        long jP = M0.G.p(j10 - ((long) (Math.max(0.0f, this.f20046p - 1.0f) / this.f20034d)), this.f20043m, j11);
        this.f20043m = jP;
        long j12 = this.f20042l;
        if (j12 == -9223372036854775807L || jP <= j12) {
            return;
        }
        this.f20043m = j12;
    }

    private void g() {
        long j10;
        long j11 = this.f20038h;
        if (j11 != -9223372036854775807L) {
            j10 = this.f20039i;
            if (j10 == -9223372036854775807L) {
                long j12 = this.f20041k;
                if (j12 != -9223372036854775807L && j11 < j12) {
                    j11 = j12;
                }
                j10 = this.f20042l;
                if (j10 == -9223372036854775807L || j11 <= j10) {
                    j10 = j11;
                }
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.f20040j == j10) {
            return;
        }
        this.f20040j = j10;
        this.f20043m = j10;
        this.f20048r = -9223372036854775807L;
        this.f20049s = -9223372036854775807L;
        this.f20047q = -9223372036854775807L;
    }

    private static long h(long j10, long j11, float f10) {
        return (long) ((j10 * f10) + ((1.0f - f10) * j11));
    }

    private void i(long j10, long j11) {
        long j12 = j10 - j11;
        long j13 = this.f20048r;
        if (j13 == -9223372036854775807L) {
            this.f20048r = j12;
            this.f20049s = 0L;
        } else {
            long jMax = Math.max(j12, h(j13, j12, this.f20037g));
            this.f20048r = jMax;
            this.f20049s = h(this.f20049s, Math.abs(j12 - jMax), this.f20037g);
        }
    }

    @Override // Q0.n
    public void a(J0.u.g gVar) {
        this.f20038h = M0.G.L0(gVar.f3608a);
        this.f20041k = M0.G.L0(gVar.f3609b);
        this.f20042l = M0.G.L0(gVar.f3610c);
        float f10 = gVar.f3611d;
        if (f10 == -3.4028235E38f) {
            f10 = this.f20031a;
        }
        this.f20045o = f10;
        float f11 = gVar.f3612e;
        if (f11 == -3.4028235E38f) {
            f11 = this.f20032b;
        }
        this.f20044n = f11;
        if (f10 == 1.0f && f11 == 1.0f) {
            this.f20038h = -9223372036854775807L;
        }
        g();
    }

    @Override // Q0.n
    public float b(long j10, long j11) {
        if (this.f20038h == -9223372036854775807L) {
            return 1.0f;
        }
        i(j10, j11);
        if (this.f20047q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f20047q < this.f20033c) {
            return this.f20046p;
        }
        this.f20047q = SystemClock.elapsedRealtime();
        f(j10);
        long j12 = j10 - this.f20043m;
        if (Math.abs(j12) < this.f20035e) {
            this.f20046p = 1.0f;
        } else {
            this.f20046p = M0.G.n((this.f20034d * j12) + 1.0f, this.f20045o, this.f20044n);
        }
        return this.f20046p;
    }

    @Override // Q0.n
    public long c() {
        return this.f20043m;
    }

    @Override // Q0.n
    public void d() {
        long j10 = this.f20043m;
        if (j10 == -9223372036854775807L) {
            return;
        }
        long j11 = j10 + this.f20036f;
        this.f20043m = j11;
        long j12 = this.f20042l;
        if (j12 != -9223372036854775807L && j11 > j12) {
            this.f20043m = j12;
        }
        this.f20047q = -9223372036854775807L;
    }

    @Override // Q0.n
    public void e(long j10) {
        this.f20039i = j10;
        g();
    }

    private C2346e(float f10, float f11, long j10, float f12, long j11, long j12, float f13) {
        this.f20031a = f10;
        this.f20032b = f11;
        this.f20033c = j10;
        this.f20034d = f12;
        this.f20035e = j11;
        this.f20036f = j12;
        this.f20037g = f13;
        this.f20038h = -9223372036854775807L;
        this.f20039i = -9223372036854775807L;
        this.f20041k = -9223372036854775807L;
        this.f20042l = -9223372036854775807L;
        this.f20045o = f10;
        this.f20044n = f11;
        this.f20046p = 1.0f;
        this.f20047q = -9223372036854775807L;
        this.f20040j = -9223372036854775807L;
        this.f20043m = -9223372036854775807L;
        this.f20048r = -9223372036854775807L;
        this.f20049s = -9223372036854775807L;
    }
}
