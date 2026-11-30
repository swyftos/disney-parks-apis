package androidx.media3.exoplayer;

import android.os.SystemClock;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c implements l6.x {
    private final float a;
    private final float b;
    private final long c;
    private final float d;
    private final long e;
    private final long f;
    private final float g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;
    private long m;
    private float n;
    private float o;
    private float p;
    private long q;
    private long r;
    private long s;

    public static final class b {
        private float a = 0.97f;
        private float b = 1.03f;
        private long c = 1000;
        private float d = 1.0E-7f;
        private long e = h6.q0.U0(20);
        private long f = h6.q0.U0(500);
        private float g = 0.999f;

        public c a() {
            return new c(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        }
    }

    private void b(long j) {
        long j2 = this.r + (this.s * 3);
        if (this.m > j2) {
            float fU0 = h6.q0.U0(this.c);
            this.m = com.google.common.primitives.i.d(new long[]{j2, this.j, this.m - (((long) ((this.p - 1.0f) * fU0)) + ((long) ((this.n - 1.0f) * fU0)))});
            return;
        }
        long jP = h6.q0.p(j - ((long) (Math.max(0.0f, this.p - 1.0f) / this.d)), this.m, j2);
        this.m = jP;
        long j3 = this.l;
        if (j3 == -9223372036854775807L || jP <= j3) {
            return;
        }
        this.m = j3;
    }

    private void c() {
        long j;
        long j2 = this.h;
        if (j2 != -9223372036854775807L) {
            j = this.i;
            if (j == -9223372036854775807L) {
                long j3 = this.k;
                if (j3 != -9223372036854775807L && j2 < j3) {
                    j2 = j3;
                }
                j = this.l;
                if (j == -9223372036854775807L || j2 <= j) {
                    j = j2;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.j == j) {
            return;
        }
        this.j = j;
        this.m = j;
        this.r = -9223372036854775807L;
        this.s = -9223372036854775807L;
        this.q = -9223372036854775807L;
    }

    private static long d(long j, long j2, float f) {
        return (long) ((j * f) + ((1.0f - f) * j2));
    }

    private void e(long j, long j2) {
        long j3 = j - j2;
        long j4 = this.r;
        if (j4 == -9223372036854775807L) {
            this.r = j3;
            this.s = 0L;
        } else {
            long jMax = Math.max(j3, d(j4, j3, this.g));
            this.r = jMax;
            this.s = d(this.s, Math.abs(j3 - jMax), this.g);
        }
    }

    @Override // l6.x
    public void a(e6.r.g gVar) {
        this.h = h6.q0.U0(gVar.a);
        this.k = h6.q0.U0(gVar.b);
        this.l = h6.q0.U0(gVar.c);
        float f = gVar.d;
        if (f == -3.4028235E38f) {
            f = this.a;
        }
        this.o = f;
        float f2 = gVar.e;
        if (f2 == -3.4028235E38f) {
            f2 = this.b;
        }
        this.n = f2;
        if (f == 1.0f && f2 == 1.0f) {
            this.h = -9223372036854775807L;
        }
        c();
    }

    @Override // l6.x
    public float getAdjustedPlaybackSpeed(long j, long j2) {
        if (this.h == -9223372036854775807L) {
            return 1.0f;
        }
        e(j, j2);
        if (this.q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.q < this.c) {
            return this.p;
        }
        this.q = SystemClock.elapsedRealtime();
        b(j);
        long j3 = j - this.m;
        if (Math.abs(j3) < this.e) {
            this.p = 1.0f;
        } else {
            this.p = h6.q0.n((this.d * j3) + 1.0f, this.o, this.n);
        }
        return this.p;
    }

    @Override // l6.x
    public long getTargetLiveOffsetUs() {
        return this.m;
    }

    @Override // l6.x
    public void notifyRebuffer() {
        long j = this.m;
        if (j == -9223372036854775807L) {
            return;
        }
        long j2 = j + this.f;
        this.m = j2;
        long j3 = this.l;
        if (j3 != -9223372036854775807L && j2 > j3) {
            this.m = j3;
        }
        this.q = -9223372036854775807L;
    }

    @Override // l6.x
    public void setTargetLiveOffsetOverrideUs(long j) {
        this.i = j;
        c();
    }

    private c(float f, float f2, long j, float f3, long j2, long j3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = j;
        this.d = f3;
        this.e = j2;
        this.f = j3;
        this.g = f4;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        this.k = -9223372036854775807L;
        this.l = -9223372036854775807L;
        this.o = f;
        this.n = f2;
        this.p = 1.0f;
        this.q = -9223372036854775807L;
        this.j = -9223372036854775807L;
        this.m = -9223372036854775807L;
        this.r = -9223372036854775807L;
        this.s = -9223372036854775807L;
    }
}
