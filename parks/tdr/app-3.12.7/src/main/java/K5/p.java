package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class p extends A.e.d.a.b.AbstractC0063d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4838c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.java */
    static final class b extends A.e.d.a.b.AbstractC0063d.AbstractC0064a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f4841c;

        b() {
        }

        @Override // K5.A.e.d.a.b.AbstractC0063d.AbstractC0064a
        public A.e.d.a.b.AbstractC0063d a() {
            String str = "";
            if (this.f4839a == null) {
                str = " name";
            }
            if (this.f4840b == null) {
                str = str + " code";
            }
            if (this.f4841c == null) {
                str = str + " address";
            }
            if (str.isEmpty()) {
                return new p(this.f4839a, this.f4840b, this.f4841c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.e.d.a.b.AbstractC0063d.AbstractC0064a
        public A.e.d.a.b.AbstractC0063d.AbstractC0064a b(long j10) {
            this.f4841c = Long.valueOf(j10);
            return this;
        }

        @Override // K5.A.e.d.a.b.AbstractC0063d.AbstractC0064a
        public A.e.d.a.b.AbstractC0063d.AbstractC0064a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null code");
            }
            this.f4840b = str;
            return this;
        }

        @Override // K5.A.e.d.a.b.AbstractC0063d.AbstractC0064a
        public A.e.d.a.b.AbstractC0063d.AbstractC0064a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f4839a = str;
            return this;
        }
    }

    @Override // K5.A.e.d.a.b.AbstractC0063d
    public long b() {
        return this.f4838c;
    }

    @Override // K5.A.e.d.a.b.AbstractC0063d
    public String c() {
        return this.f4837b;
    }

    @Override // K5.A.e.d.a.b.AbstractC0063d
    public String d() {
        return this.f4836a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d.a.b.AbstractC0063d) {
            A.e.d.a.b.AbstractC0063d abstractC0063d = (A.e.d.a.b.AbstractC0063d) obj;
            if (this.f4836a.equals(abstractC0063d.d()) && this.f4837b.equals(abstractC0063d.c()) && this.f4838c == abstractC0063d.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f4836a.hashCode() ^ 1000003) * 1000003) ^ this.f4837b.hashCode()) * 1000003;
        long j10 = this.f4838c;
        return ((int) (j10 ^ (j10 >>> 32))) ^ iHashCode;
    }

    public String toString() {
        return "Signal{name=" + this.f4836a + ", code=" + this.f4837b + ", address=" + this.f4838c + "}";
    }

    private p(String str, String str2, long j10) {
        this.f4836a = str;
        this.f4837b = str2;
        this.f4838c = j10;
    }
}
