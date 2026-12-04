package q4;

/* JADX INFO: renamed from: q4.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1357a extends AbstractC1361e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f19587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f19589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f19590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f19591f;

    /* JADX INFO: renamed from: q4.a$b */
    /* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
    static final class b extends AbstractC1361e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f19592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f19593b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f19594c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f19595d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f19596e;

        b() {
        }

        @Override // q4.AbstractC1361e.a
        AbstractC1361e a() {
            String str = "";
            if (this.f19592a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f19593b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f19594c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f19595d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f19596e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new C1357a(this.f19592a.longValue(), this.f19593b.intValue(), this.f19594c.intValue(), this.f19595d.longValue(), this.f19596e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // q4.AbstractC1361e.a
        AbstractC1361e.a b(int i5) {
            this.f19594c = Integer.valueOf(i5);
            return this;
        }

        @Override // q4.AbstractC1361e.a
        AbstractC1361e.a c(long j5) {
            this.f19595d = Long.valueOf(j5);
            return this;
        }

        @Override // q4.AbstractC1361e.a
        AbstractC1361e.a d(int i5) {
            this.f19593b = Integer.valueOf(i5);
            return this;
        }

        @Override // q4.AbstractC1361e.a
        AbstractC1361e.a e(int i5) {
            this.f19596e = Integer.valueOf(i5);
            return this;
        }

        @Override // q4.AbstractC1361e.a
        AbstractC1361e.a f(long j5) {
            this.f19592a = Long.valueOf(j5);
            return this;
        }
    }

    @Override // q4.AbstractC1361e
    int b() {
        return this.f19589d;
    }

    @Override // q4.AbstractC1361e
    long c() {
        return this.f19590e;
    }

    @Override // q4.AbstractC1361e
    int d() {
        return this.f19588c;
    }

    @Override // q4.AbstractC1361e
    int e() {
        return this.f19591f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1361e) {
            AbstractC1361e abstractC1361e = (AbstractC1361e) obj;
            if (this.f19587b == abstractC1361e.f() && this.f19588c == abstractC1361e.d() && this.f19589d == abstractC1361e.b() && this.f19590e == abstractC1361e.c() && this.f19591f == abstractC1361e.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // q4.AbstractC1361e
    long f() {
        return this.f19587b;
    }

    public int hashCode() {
        long j5 = this.f19587b;
        int i5 = (((((((int) (j5 ^ (j5 >>> 32))) ^ 1000003) * 1000003) ^ this.f19588c) * 1000003) ^ this.f19589d) * 1000003;
        long j6 = this.f19590e;
        return this.f19591f ^ ((i5 ^ ((int) ((j6 >>> 32) ^ j6))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f19587b + ", loadBatchSize=" + this.f19588c + ", criticalSectionEnterTimeoutMs=" + this.f19589d + ", eventCleanUpAge=" + this.f19590e + ", maxBlobByteSizePerRow=" + this.f19591f + "}";
    }

    private C1357a(long j5, int i5, int i6, long j6, int i7) {
        this.f19587b = j5;
        this.f19588c = i5;
        this.f19589d = i6;
        this.f19590e = j6;
        this.f19591f = i7;
    }
}
