package p136k4;

import W5.d;

/* JADX INFO: compiled from: TimeWindow.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f47151c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f47152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f47153b;

    /* JADX INFO: compiled from: TimeWindow.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f47154a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f47155b = 0;

        a() {
        }

        public f a() {
            return new f(this.f47154a, this.f47155b);
        }

        public a b(long j10) {
            this.f47155b = j10;
            return this;
        }

        public a c(long j10) {
            this.f47154a = j10;
            return this;
        }
    }

    f(long j10, long j11) {
        this.f47152a = j10;
        this.f47153b = j11;
    }

    public static a c() {
        return new a();
    }

    @d(tag = 2)
    public long a() {
        return this.f47153b;
    }

    @d(tag = 1)
    public long b() {
        return this.f47152a;
    }
}
