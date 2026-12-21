package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class n extends A.e.d.a.b.AbstractC0059a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4821d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.java */
    static final class b extends A.e.d.a.b.AbstractC0059a.AbstractC0060a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f4822a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f4823b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f4824c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f4825d;

        b() {
        }

        @Override // K5.A.e.d.a.b.AbstractC0059a.AbstractC0060a
        public A.e.d.a.b.AbstractC0059a a() {
            String str = "";
            if (this.f4822a == null) {
                str = " baseAddress";
            }
            if (this.f4823b == null) {
                str = str + " size";
            }
            if (this.f4824c == null) {
                str = str + " name";
            }
            if (str.isEmpty()) {
                return new n(this.f4822a.longValue(), this.f4823b.longValue(), this.f4824c, this.f4825d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.e.d.a.b.AbstractC0059a.AbstractC0060a
        public A.e.d.a.b.AbstractC0059a.AbstractC0060a b(long j10) {
            this.f4822a = Long.valueOf(j10);
            return this;
        }

        @Override // K5.A.e.d.a.b.AbstractC0059a.AbstractC0060a
        public A.e.d.a.b.AbstractC0059a.AbstractC0060a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f4824c = str;
            return this;
        }

        @Override // K5.A.e.d.a.b.AbstractC0059a.AbstractC0060a
        public A.e.d.a.b.AbstractC0059a.AbstractC0060a d(long j10) {
            this.f4823b = Long.valueOf(j10);
            return this;
        }

        @Override // K5.A.e.d.a.b.AbstractC0059a.AbstractC0060a
        public A.e.d.a.b.AbstractC0059a.AbstractC0060a e(String str) {
            this.f4825d = str;
            return this;
        }
    }

    @Override // K5.A.e.d.a.b.AbstractC0059a
    public long b() {
        return this.f4818a;
    }

    @Override // K5.A.e.d.a.b.AbstractC0059a
    public String c() {
        return this.f4820c;
    }

    @Override // K5.A.e.d.a.b.AbstractC0059a
    public long d() {
        return this.f4819b;
    }

    @Override // K5.A.e.d.a.b.AbstractC0059a
    public String e() {
        return this.f4821d;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d.a.b.AbstractC0059a) {
            A.e.d.a.b.AbstractC0059a abstractC0059a = (A.e.d.a.b.AbstractC0059a) obj;
            if (this.f4818a == abstractC0059a.b() && this.f4819b == abstractC0059a.d() && this.f4820c.equals(abstractC0059a.c()) && ((str = this.f4821d) != null ? str.equals(abstractC0059a.e()) : abstractC0059a.e() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f4818a;
        long j11 = this.f4819b;
        int iHashCode = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f4820c.hashCode()) * 1000003;
        String str = this.f4821d;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.f4818a + ", size=" + this.f4819b + ", name=" + this.f4820c + ", uuid=" + this.f4821d + "}";
    }

    private n(long j10, long j11, String str, String str2) {
        this.f4818a = j10;
        this.f4819b = j11;
        this.f4820c = str;
        this.f4821d = str2;
    }
}
