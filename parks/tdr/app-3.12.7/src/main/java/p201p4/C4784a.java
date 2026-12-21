package p201p4;

/* JADX INFO: renamed from: p4.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C4784a extends AbstractC4788e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f50024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f50025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f50026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f50027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f50028f;

    /* JADX INFO: renamed from: p4.a$b */
    /* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
    static final class b extends AbstractC4788e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f50029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f50030b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f50031c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f50032d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f50033e;

        b() {
        }

        @Override // p201p4.AbstractC4788e.a
        AbstractC4788e a() {
            String str = "";
            if (this.f50029a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f50030b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f50031c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f50032d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f50033e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new C4784a(this.f50029a.longValue(), this.f50030b.intValue(), this.f50031c.intValue(), this.f50032d.longValue(), this.f50033e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p201p4.AbstractC4788e.a
        AbstractC4788e.a b(int i10) {
            this.f50031c = Integer.valueOf(i10);
            return this;
        }

        @Override // p201p4.AbstractC4788e.a
        AbstractC4788e.a c(long j10) {
            this.f50032d = Long.valueOf(j10);
            return this;
        }

        @Override // p201p4.AbstractC4788e.a
        AbstractC4788e.a d(int i10) {
            this.f50030b = Integer.valueOf(i10);
            return this;
        }

        @Override // p201p4.AbstractC4788e.a
        AbstractC4788e.a e(int i10) {
            this.f50033e = Integer.valueOf(i10);
            return this;
        }

        @Override // p201p4.AbstractC4788e.a
        AbstractC4788e.a f(long j10) {
            this.f50029a = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p201p4.AbstractC4788e
    int b() {
        return this.f50026d;
    }

    @Override // p201p4.AbstractC4788e
    long c() {
        return this.f50027e;
    }

    @Override // p201p4.AbstractC4788e
    int d() {
        return this.f50025c;
    }

    @Override // p201p4.AbstractC4788e
    int e() {
        return this.f50028f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC4788e) {
            AbstractC4788e abstractC4788e = (AbstractC4788e) obj;
            if (this.f50024b == abstractC4788e.f() && this.f50025c == abstractC4788e.d() && this.f50026d == abstractC4788e.b() && this.f50027e == abstractC4788e.c() && this.f50028f == abstractC4788e.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // p201p4.AbstractC4788e
    long f() {
        return this.f50024b;
    }

    public int hashCode() {
        long j10 = this.f50024b;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f50025c) * 1000003) ^ this.f50026d) * 1000003;
        long j11 = this.f50027e;
        return this.f50028f ^ ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f50024b + ", loadBatchSize=" + this.f50025c + ", criticalSectionEnterTimeoutMs=" + this.f50026d + ", eventCleanUpAge=" + this.f50027e + ", maxBlobByteSizePerRow=" + this.f50028f + "}";
    }

    private C4784a(long j10, int i10, int i11, long j11, int i12) {
        this.f50024b = j10;
        this.f50025c = i10;
        this.f50026d = i11;
        this.f50027e = j11;
        this.f50028f = i12;
    }
}
