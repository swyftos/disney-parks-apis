package p013c1;

import java.util.Arrays;

/* JADX INFO: compiled from: FixedFrameRateEstimator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f13616d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13618f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f13613a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f13614b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f13617e = -9223372036854775807L;

    /* JADX INFO: compiled from: FixedFrameRateEstimator.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f13619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f13620b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f13621c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f13622d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f13623e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f13624f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean[] f13625g = new boolean[15];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f13626h;

        private static int c(long j5) {
            return (int) (j5 % 15);
        }

        public long a() {
            long j5 = this.f13623e;
            if (j5 == 0) {
                return 0L;
            }
            return this.f13624f / j5;
        }

        public long b() {
            return this.f13624f;
        }

        public boolean d() {
            long j5 = this.f13622d;
            if (j5 == 0) {
                return false;
            }
            return this.f13625g[c(j5 - 1)];
        }

        public boolean e() {
            return this.f13622d > 15 && this.f13626h == 0;
        }

        public void f(long j5) {
            long j6 = this.f13622d;
            if (j6 == 0) {
                this.f13619a = j5;
            } else if (j6 == 1) {
                long j7 = j5 - this.f13619a;
                this.f13620b = j7;
                this.f13624f = j7;
                this.f13623e = 1L;
            } else {
                long j8 = j5 - this.f13621c;
                int iC = c(j6);
                if (Math.abs(j8 - this.f13620b) <= 1000000) {
                    this.f13623e++;
                    this.f13624f += j8;
                    boolean[] zArr = this.f13625g;
                    if (zArr[iC]) {
                        zArr[iC] = false;
                        this.f13626h--;
                    }
                } else {
                    boolean[] zArr2 = this.f13625g;
                    if (!zArr2[iC]) {
                        zArr2[iC] = true;
                        this.f13626h++;
                    }
                }
            }
            this.f13622d++;
            this.f13621c = j5;
        }

        public void g() {
            this.f13622d = 0L;
            this.f13623e = 0L;
            this.f13624f = 0L;
            this.f13626h = 0;
            Arrays.fill(this.f13625g, false);
        }
    }

    public long a() {
        if (e()) {
            return this.f13613a.a();
        }
        return -9223372036854775807L;
    }

    public float b() {
        if (e()) {
            return (float) (1.0E9d / this.f13613a.a());
        }
        return -1.0f;
    }

    public int c() {
        return this.f13618f;
    }

    public long d() {
        if (e()) {
            return this.f13613a.b();
        }
        return -9223372036854775807L;
    }

    public boolean e() {
        return this.f13613a.e();
    }

    public void f(long j5) {
        this.f13613a.f(j5);
        if (this.f13613a.e() && !this.f13616d) {
            this.f13615c = false;
        } else if (this.f13617e != -9223372036854775807L) {
            if (!this.f13615c || this.f13614b.d()) {
                this.f13614b.g();
                this.f13614b.f(this.f13617e);
            }
            this.f13615c = true;
            this.f13614b.f(j5);
        }
        if (this.f13615c && this.f13614b.e()) {
            a aVar = this.f13613a;
            this.f13613a = this.f13614b;
            this.f13614b = aVar;
            this.f13615c = false;
            this.f13616d = false;
        }
        this.f13617e = j5;
        this.f13618f = this.f13613a.e() ? 0 : this.f13618f + 1;
    }

    public void g() {
        this.f13613a.g();
        this.f13614b.g();
        this.f13615c = false;
        this.f13617e = -9223372036854775807L;
        this.f13618f = 0;
    }
}
