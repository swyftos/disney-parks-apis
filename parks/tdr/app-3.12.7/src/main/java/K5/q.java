package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class q extends A.e.d.a.b.AbstractC0065e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B<A.e.d.a.b.AbstractC0065e.AbstractC0067b> f4844c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.java */
    static final class b extends A.e.d.a.b.AbstractC0065e.AbstractC0066a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f4846b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private B<A.e.d.a.b.AbstractC0065e.AbstractC0067b> f4847c;

        b() {
        }

        @Override // K5.A.e.d.a.b.AbstractC0065e.AbstractC0066a
        public A.e.d.a.b.AbstractC0065e a() {
            String str = "";
            if (this.f4845a == null) {
                str = " name";
            }
            if (this.f4846b == null) {
                str = str + " importance";
            }
            if (this.f4847c == null) {
                str = str + " frames";
            }
            if (str.isEmpty()) {
                return new q(this.f4845a, this.f4846b.intValue(), this.f4847c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.e.d.a.b.AbstractC0065e.AbstractC0066a
        public A.e.d.a.b.AbstractC0065e.AbstractC0066a b(B<A.e.d.a.b.AbstractC0065e.AbstractC0067b> b10) {
            if (b10 == null) {
                throw new NullPointerException("Null frames");
            }
            this.f4847c = b10;
            return this;
        }

        @Override // K5.A.e.d.a.b.AbstractC0065e.AbstractC0066a
        public A.e.d.a.b.AbstractC0065e.AbstractC0066a c(int i10) {
            this.f4846b = Integer.valueOf(i10);
            return this;
        }

        @Override // K5.A.e.d.a.b.AbstractC0065e.AbstractC0066a
        public A.e.d.a.b.AbstractC0065e.AbstractC0066a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f4845a = str;
            return this;
        }
    }

    @Override // K5.A.e.d.a.b.AbstractC0065e
    public B<A.e.d.a.b.AbstractC0065e.AbstractC0067b> b() {
        return this.f4844c;
    }

    @Override // K5.A.e.d.a.b.AbstractC0065e
    public int c() {
        return this.f4843b;
    }

    @Override // K5.A.e.d.a.b.AbstractC0065e
    public String d() {
        return this.f4842a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d.a.b.AbstractC0065e) {
            A.e.d.a.b.AbstractC0065e abstractC0065e = (A.e.d.a.b.AbstractC0065e) obj;
            if (this.f4842a.equals(abstractC0065e.d()) && this.f4843b == abstractC0065e.c() && this.f4844c.equals(abstractC0065e.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f4844c.hashCode() ^ ((((this.f4842a.hashCode() ^ 1000003) * 1000003) ^ this.f4843b) * 1000003);
    }

    public String toString() {
        return "Thread{name=" + this.f4842a + ", importance=" + this.f4843b + ", frames=" + this.f4844c + "}";
    }

    private q(String str, int i10, B<A.e.d.a.b.AbstractC0065e.AbstractC0067b> b10) {
        this.f4842a = str;
        this.f4843b = i10;
        this.f4844c = b10;
    }
}
