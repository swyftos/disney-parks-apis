package N5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class h extends A.e.a {
    private final String a;
    private final String b;
    private final String c;
    private final A.e.a.b d;
    private final String e;
    private final String f;
    private final String g;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application.java */
    static final class b extends A.e.a.AbstractC0013a {
        private String a;
        private String b;
        private String c;
        private A.e.a.b d;
        private String e;
        private String f;
        private String g;

        b() {
        }

        @Override // N5.A.e.a.AbstractC0013a
        public A.e.a a() {
            String str = "";
            if (this.a == null) {
                str = " identifier";
            }
            if (this.b == null) {
                str = str + " version";
            }
            if (str.isEmpty()) {
                return new h(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // N5.A.e.a.AbstractC0013a
        public A.e.a.AbstractC0013a b(String str) {
            this.f = str;
            return this;
        }

        @Override // N5.A.e.a.AbstractC0013a
        public A.e.a.AbstractC0013a c(String str) {
            this.g = str;
            return this;
        }

        @Override // N5.A.e.a.AbstractC0013a
        public A.e.a.AbstractC0013a d(String str) {
            this.c = str;
            return this;
        }

        @Override // N5.A.e.a.AbstractC0013a
        public A.e.a.AbstractC0013a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.a = str;
            return this;
        }

        @Override // N5.A.e.a.AbstractC0013a
        public A.e.a.AbstractC0013a f(String str) {
            this.e = str;
            return this;
        }

        @Override // N5.A.e.a.AbstractC0013a
        public A.e.a.AbstractC0013a g(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.b = str;
            return this;
        }
    }

    @Override // N5.A.e.a
    public String b() {
        return this.f;
    }

    @Override // N5.A.e.a
    public String c() {
        return this.g;
    }

    @Override // N5.A.e.a
    public String d() {
        return this.c;
    }

    @Override // N5.A.e.a
    public String e() {
        return this.a;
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
            if (this.a.equals(aVar.e()) && this.b.equals(aVar.h()) && ((str = this.c) != null ? str.equals(aVar.d()) : aVar.d() == null) && ((bVar = this.d) != null ? bVar.equals(aVar.g()) : aVar.g() == null) && ((str2 = this.e) != null ? str2.equals(aVar.f()) : aVar.f() == null) && ((str3 = this.f) != null ? str3.equals(aVar.b()) : aVar.b() == null) && ((str4 = this.g) != null ? str4.equals(aVar.c()) : aVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // N5.A.e.a
    public String f() {
        return this.e;
    }

    @Override // N5.A.e.a
    public A.e.a.b g() {
        return this.d;
    }

    @Override // N5.A.e.a
    public String h() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        A.e.a.b bVar = this.d;
        int iHashCode3 = (iHashCode2 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        String str2 = this.e;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f;
        int iHashCode5 = (iHashCode4 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.g;
        return iHashCode5 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "Application{identifier=" + this.a + ", version=" + this.b + ", displayVersion=" + this.c + ", organization=" + this.d + ", installationUuid=" + this.e + ", developmentPlatform=" + this.f + ", developmentPlatformVersion=" + this.g + "}";
    }

    private h(String str, String str2, String str3, A.e.a.b bVar, String str4, String str5, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = bVar;
        this.e = str4;
        this.f = str5;
        this.g = str6;
    }
}
