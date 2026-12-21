package p136k4;

import W5.d;

/* JADX INFO: compiled from: StorageMetrics.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e f47146c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f47147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f47148b;

    /* JADX INFO: compiled from: StorageMetrics.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f47149a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f47150b = 0;

        a() {
        }

        public e a() {
            return new e(this.f47149a, this.f47150b);
        }

        public a b(long j10) {
            this.f47149a = j10;
            return this;
        }

        public a c(long j10) {
            this.f47150b = j10;
            return this;
        }
    }

    e(long j10, long j11) {
        this.f47147a = j10;
        this.f47148b = j11;
    }

    public static a c() {
        return new a();
    }

    @d(tag = 1)
    public long a() {
        return this.f47147a;
    }

    @d(tag = 2)
    public long b() {
        return this.f47148b;
    }
}
