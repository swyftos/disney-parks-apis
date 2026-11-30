package y80;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class e {
    private static final e c = new a().a();
    private final long a;
    private final long b;

    public static final class a {
        private long a = 0;
        private long b = 0;

        a() {
        }

        public e a() {
            return new e(this.a, this.b);
        }

        public a b(long j) {
            this.a = j;
            return this;
        }

        public a c(long j) {
            this.b = j;
            return this;
        }
    }

    e(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public static a c() {
        return new a();
    }

    @nb0.d(tag = 1)
    public long a() {
        return this.a;
    }

    @nb0.d(tag = 2)
    public long b() {
        return this.b;
    }
}
