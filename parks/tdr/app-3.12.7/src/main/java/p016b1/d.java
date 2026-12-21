package p016b1;

import java.util.Arrays;

/* JADX INFO: compiled from: FixedFrameRateEstimator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22499d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22501f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f22496a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f22497b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f22500e = -9223372036854775807L;

    /* JADX INFO: compiled from: FixedFrameRateEstimator.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f22502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f22503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f22504c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f22505d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f22506e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f22507f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean[] f22508g = new boolean[15];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f22509h;

        private static int c(long j10) {
            return (int) (j10 % 15);
        }

        public long a() {
            long j10 = this.f22506e;
            if (j10 == 0) {
                return 0L;
            }
            return this.f22507f / j10;
        }

        public long b() {
            return this.f22507f;
        }

        public boolean d() {
            long j10 = this.f22505d;
            if (j10 == 0) {
                return false;
            }
            return this.f22508g[c(j10 - 1)];
        }

        public boolean e() {
            return this.f22505d > 15 && this.f22509h == 0;
        }

        public void f(long j10) {
            long j11 = this.f22505d;
            if (j11 == 0) {
                this.f22502a = j10;
            } else if (j11 == 1) {
                long j12 = j10 - this.f22502a;
                this.f22503b = j12;
                this.f22507f = j12;
                this.f22506e = 1L;
            } else {
                long j13 = j10 - this.f22504c;
                int iC = c(j11);
                if (Math.abs(j13 - this.f22503b) <= 1000000) {
                    this.f22506e++;
                    this.f22507f += j13;
                    boolean[] zArr = this.f22508g;
                    if (zArr[iC]) {
                        zArr[iC] = false;
                        this.f22509h--;
                    }
                } else {
                    boolean[] zArr2 = this.f22508g;
                    if (!zArr2[iC]) {
                        zArr2[iC] = true;
                        this.f22509h++;
                    }
                }
            }
            this.f22505d++;
            this.f22504c = j10;
        }

        public void g() {
            this.f22505d = 0L;
            this.f22506e = 0L;
            this.f22507f = 0L;
            this.f22509h = 0;
            Arrays.fill(this.f22508g, false);
        }
    }

    public long a() {
        if (e()) {
            return this.f22496a.a();
        }
        return -9223372036854775807L;
    }

    public float b() {
        if (e()) {
            return (float) (1.0E9d / this.f22496a.a());
        }
        return -1.0f;
    }

    public int c() {
        return this.f22501f;
    }

    public long d() {
        if (e()) {
            return this.f22496a.b();
        }
        return -9223372036854775807L;
    }

    public boolean e() {
        return this.f22496a.e();
    }

    public void f(long j10) {
        this.f22496a.f(j10);
        if (this.f22496a.e() && !this.f22499d) {
            this.f22498c = false;
        } else if (this.f22500e != -9223372036854775807L) {
            if (!this.f22498c || this.f22497b.d()) {
                this.f22497b.g();
                this.f22497b.f(this.f22500e);
            }
            this.f22498c = true;
            this.f22497b.f(j10);
        }
        if (this.f22498c && this.f22497b.e()) {
            a aVar = this.f22496a;
            this.f22496a = this.f22497b;
            this.f22497b = aVar;
            this.f22498c = false;
            this.f22499d = false;
        }
        this.f22500e = j10;
        this.f22501f = this.f22496a.e() ? 0 : this.f22501f + 1;
    }

    public void g() {
        this.f22496a.g();
        this.f22497b.g();
        this.f22498c = false;
        this.f22500e = -9223372036854775807L;
        this.f22501f = 0;
    }
}
