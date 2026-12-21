package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class h extends A.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A.e.a.b f4758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f4759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f4760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f4761g;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application.java */
    static final class b extends A.e.a.AbstractC0057a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f4764c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private A.e.a.b f4765d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f4766e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f4767f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f4768g;

        b() {
        }

        @Override // K5.A.e.a.AbstractC0057a
        public A.e.a a() {
            String str = "";
            if (this.f4762a == null) {
                str = " identifier";
            }
            if (this.f4763b == null) {
                str = str + " version";
            }
            if (str.isEmpty()) {
                return new h(this.f4762a, this.f4763b, this.f4764c, this.f4765d, this.f4766e, this.f4767f, this.f4768g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.e.a.AbstractC0057a
        public A.e.a.AbstractC0057a b(String str) {
            this.f4767f = str;
            return this;
        }

        @Override // K5.A.e.a.AbstractC0057a
        public A.e.a.AbstractC0057a c(String str) {
            this.f4768g = str;
            return this;
        }

        @Override // K5.A.e.a.AbstractC0057a
        public A.e.a.AbstractC0057a d(String str) {
            this.f4764c = str;
            return this;
        }

        @Override // K5.A.e.a.AbstractC0057a
        public A.e.a.AbstractC0057a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f4762a = str;
            return this;
        }

        @Override // K5.A.e.a.AbstractC0057a
        public A.e.a.AbstractC0057a f(String str) {
            this.f4766e = str;
            return this;
        }

        @Override // K5.A.e.a.AbstractC0057a
        public A.e.a.AbstractC0057a g(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f4763b = str;
            return this;
        }
    }

    @Override // K5.A.e.a
    public String b() {
        return this.f4760f;
    }

    @Override // K5.A.e.a
    public String c() {
        return this.f4761g;
    }

    @Override // K5.A.e.a
    public String d() {
        return this.f4757c;
    }

    @Override // K5.A.e.a
    public String e() {
        return this.f4755a;
    }

    public boolean equals(Object obj) {
        String str;
        A.e.a.b bVar;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.a) {
            A.e.a aVar = (A.e.a) obj;
            if (this.f4755a.equals(aVar.e()) && this.f4756b.equals(aVar.h()) && ((str = this.f4757c) != null ? str.equals(aVar.d()) : aVar.d() == null) && ((bVar = this.f4758d) != null ? bVar.equals(aVar.g()) : aVar.g() == null) && ((str2 = this.f4759e) != null ? str2.equals(aVar.f()) : aVar.f() == null) && ((str3 = this.f4760f) != null ? str3.equals(aVar.b()) : aVar.b() == null) && ((str4 = this.f4761g) != null ? str4.equals(aVar.c()) : aVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // K5.A.e.a
    public String f() {
        return this.f4759e;
    }

    @Override // K5.A.e.a
    public A.e.a.b g() {
        return this.f4758d;
    }

    @Override // K5.A.e.a
    public String h() {
        return this.f4756b;
    }

    public int hashCode() {
        int iHashCode = (((this.f4755a.hashCode() ^ 1000003) * 1000003) ^ this.f4756b.hashCode()) * 1000003;
        String str = this.f4757c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        A.e.a.b bVar = this.f4758d;
        int iHashCode3 = (iHashCode2 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        String str2 = this.f4759e;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f4760f;
        int iHashCode5 = (iHashCode4 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f4761g;
        return iHashCode5 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "Application{identifier=" + this.f4755a + ", version=" + this.f4756b + ", displayVersion=" + this.f4757c + ", organization=" + this.f4758d + ", installationUuid=" + this.f4759e + ", developmentPlatform=" + this.f4760f + ", developmentPlatformVersion=" + this.f4761g + "}";
    }

    private h(String str, String str2, String str3, A.e.a.b bVar, String str4, String str5, String str6) {
        this.f4755a = str;
        this.f4756b = str2;
        this.f4757c = str3;
        this.f4758d = bVar;
        this.f4759e = str4;
        this.f4760f = str5;
        this.f4761g = str6;
    }
}
