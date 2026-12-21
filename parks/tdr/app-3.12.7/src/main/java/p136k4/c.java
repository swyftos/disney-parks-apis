package p136k4;

import W5.d;

/* JADX INFO: compiled from: LogEventDropped.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f47127c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f47128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f47129b;

    /* JADX INFO: compiled from: LogEventDropped.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f47130a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f47131b = b.REASON_UNKNOWN;

        a() {
        }

        public c a() {
            return new c(this.f47130a, this.f47131b);
        }

        public a b(long j10) {
            this.f47130a = j10;
            return this;
        }

        public a c(b bVar) {
            this.f47131b = bVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: LogEventDropped.java */
    public enum b implements W5.c {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f47140a;

        b(int i10) {
            this.f47140a = i10;
        }

        @Override // W5.c
        public int getNumber() {
            return this.f47140a;
        }
    }

    c(long j10, b bVar) {
        this.f47128a = j10;
        this.f47129b = bVar;
    }

    public static a c() {
        return new a();
    }

    @d(tag = 1)
    public long a() {
        return this.f47128a;
    }

    @d(tag = 3)
    public b b() {
        return this.f47129b;
    }
}
