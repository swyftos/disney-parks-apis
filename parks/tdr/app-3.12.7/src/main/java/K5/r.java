package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class r extends A.e.d.a.b.AbstractC0065e.AbstractC0067b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f4851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4852e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
    static final class b extends A.e.d.a.b.AbstractC0065e.AbstractC0067b.AbstractC0068a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f4853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4854b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f4855c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f4856d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f4857e;

        b() {
        }

        @Override // K5.A.e.d.a.b.AbstractC0065e.AbstractC0067b.AbstractC0068a
        public A.e.d.a.b.AbstractC0065e.AbstractC0067b a() {
            String str = "";
            if (this.f4853a == null) {
                str = " pc";
            }
            if (this.f4854b == null) {
                str = str + " symbol";
            }
            if (this.f4856d == null) {
                str = str + " offset";
            }
            if (this.f4857e == null) {
                str = str + " importance";
            }
            if (str.isEmpty()) {
                return new r(this.f4853a.longValue(), this.f4854b, this.f4855c, this.f4856d.longValue(), this.f4857e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.e.d.a.b.AbstractC0065e.AbstractC0067b.AbstractC0068a
        public A.e.d.a.b.AbstractC0065e.AbstractC0067b.AbstractC0068a b(String str) {
            this.f4855c = str;
            return this;
        }

        @Override // K5.A.e.d.a.b.AbstractC0065e.AbstractC0067b.AbstractC0068a
        public A.e.d.a.b.AbstractC0065e.AbstractC0067b.AbstractC0068a c(int i10) {
            this.f4857e = Integer.valueOf(i10);
            return this;
        }

        @Override // K5.A.e.d.a.b.AbstractC0065e.AbstractC0067b.AbstractC0068a
        public A.e.d.a.b.AbstractC0065e.AbstractC0067b.AbstractC0068a d(long j10) {
            this.f4856d = Long.valueOf(j10);
            return this;
        }

        @Override // K5.A.e.d.a.b.AbstractC0065e.AbstractC0067b.AbstractC0068a
        public A.e.d.a.b.AbstractC0065e.AbstractC0067b.AbstractC0068a e(long j10) {
            this.f4853a = Long.valueOf(j10);
            return this;
        }

        @Override // K5.A.e.d.a.b.AbstractC0065e.AbstractC0067b.AbstractC0068a
        public A.e.d.a.b.AbstractC0065e.AbstractC0067b.AbstractC0068a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            this.f4854b = str;
            return this;
        }
    }

    @Override // K5.A.e.d.a.b.AbstractC0065e.AbstractC0067b
    public String b() {
        return this.f4850c;
    }

    @Override // K5.A.e.d.a.b.AbstractC0065e.AbstractC0067b
    public int c() {
        return this.f4852e;
    }

    @Override // K5.A.e.d.a.b.AbstractC0065e.AbstractC0067b
    public long d() {
        return this.f4851d;
    }

    @Override // K5.A.e.d.a.b.AbstractC0065e.AbstractC0067b
    public long e() {
        return this.f4848a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d.a.b.AbstractC0065e.AbstractC0067b) {
            A.e.d.a.b.AbstractC0065e.AbstractC0067b abstractC0067b = (A.e.d.a.b.AbstractC0065e.AbstractC0067b) obj;
            if (this.f4848a == abstractC0067b.e() && this.f4849b.equals(abstractC0067b.f()) && ((str = this.f4850c) != null ? str.equals(abstractC0067b.b()) : abstractC0067b.b() == null) && this.f4851d == abstractC0067b.d() && this.f4852e == abstractC0067b.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // K5.A.e.d.a.b.AbstractC0065e.AbstractC0067b
    public String f() {
        return this.f4849b;
    }

    public int hashCode() {
        long j10 = this.f4848a;
        int iHashCode = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f4849b.hashCode()) * 1000003;
        String str = this.f4850c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j11 = this.f4851d;
        return this.f4852e ^ ((iHashCode2 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003);
    }

    public String toString() {
        return "Frame{pc=" + this.f4848a + ", symbol=" + this.f4849b + ", file=" + this.f4850c + ", offset=" + this.f4851d + ", importance=" + this.f4852e + "}";
    }

    private r(long j10, String str, String str2, long j11, int i10) {
        this.f4848a = j10;
        this.f4849b = str;
        this.f4850c = str2;
        this.f4851d = j11;
        this.f4852e = i10;
    }
}
