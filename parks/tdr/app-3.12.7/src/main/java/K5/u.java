package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class u extends A.e.AbstractC0070e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f4875d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
    static final class b extends A.e.AbstractC0070e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f4876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f4878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f4879d;

        b() {
        }

        @Override // K5.A.e.AbstractC0070e.a
        public A.e.AbstractC0070e a() {
            String str = "";
            if (this.f4876a == null) {
                str = " platform";
            }
            if (this.f4877b == null) {
                str = str + " version";
            }
            if (this.f4878c == null) {
                str = str + " buildVersion";
            }
            if (this.f4879d == null) {
                str = str + " jailbroken";
            }
            if (str.isEmpty()) {
                return new u(this.f4876a.intValue(), this.f4877b, this.f4878c, this.f4879d.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.e.AbstractC0070e.a
        public A.e.AbstractC0070e.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f4878c = str;
            return this;
        }

        @Override // K5.A.e.AbstractC0070e.a
        public A.e.AbstractC0070e.a c(boolean z10) {
            this.f4879d = Boolean.valueOf(z10);
            return this;
        }

        @Override // K5.A.e.AbstractC0070e.a
        public A.e.AbstractC0070e.a d(int i10) {
            this.f4876a = Integer.valueOf(i10);
            return this;
        }

        @Override // K5.A.e.AbstractC0070e.a
        public A.e.AbstractC0070e.a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f4877b = str;
            return this;
        }
    }

    @Override // K5.A.e.AbstractC0070e
    public String b() {
        return this.f4874c;
    }

    @Override // K5.A.e.AbstractC0070e
    public int c() {
        return this.f4872a;
    }

    @Override // K5.A.e.AbstractC0070e
    public String d() {
        return this.f4873b;
    }

    @Override // K5.A.e.AbstractC0070e
    public boolean e() {
        return this.f4875d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.AbstractC0070e) {
            A.e.AbstractC0070e abstractC0070e = (A.e.AbstractC0070e) obj;
            if (this.f4872a == abstractC0070e.c() && this.f4873b.equals(abstractC0070e.d()) && this.f4874c.equals(abstractC0070e.b()) && this.f4875d == abstractC0070e.e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f4875d ? 1231 : 1237) ^ ((((((this.f4872a ^ 1000003) * 1000003) ^ this.f4873b.hashCode()) * 1000003) ^ this.f4874c.hashCode()) * 1000003);
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.f4872a + ", version=" + this.f4873b + ", buildVersion=" + this.f4874c + ", jailbroken=" + this.f4875d + "}";
    }

    private u(int i10, String str, String str2, boolean z10) {
        this.f4872a = i10;
        this.f4873b = str;
        this.f4874c = str2;
        this.f4875d = z10;
    }
}
