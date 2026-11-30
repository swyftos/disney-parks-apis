package y80;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class c {
    private static final c c = new a().a();
    private final long a;
    private final b b;

    public static final class a {
        private long a = 0;
        private b b = b.REASON_UNKNOWN;

        a() {
        }

        public c a() {
            return new c(this.a, this.b);
        }

        public a b(long j) {
            this.a = j;
            return this;
        }

        public a c(b bVar) {
            this.b = bVar;
            return this;
        }
    }

    public enum b implements nb0.c {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        private final int number_;

        b(int i) {
            this.number_ = i;
        }

        public int getNumber() {
            return this.number_;
        }
    }

    c(long j, b bVar) {
        this.a = j;
        this.b = bVar;
    }

    public static a c() {
        return new a();
    }

    @nb0.d(tag = 1)
    public long a() {
        return this.a;
    }

    @nb0.d(tag = 3)
    public b b() {
        return this.b;
    }
}
