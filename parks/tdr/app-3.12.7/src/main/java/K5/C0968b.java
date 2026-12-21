package K5;

/* JADX INFO: renamed from: K5.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CrashlyticsReport.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C0968b extends A {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f4692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f4693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f4694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final A.e f4695h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final A.d f4696i;

    /* JADX INFO: renamed from: K5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport.java */
    static final class C0072b extends A.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f4699c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f4700d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f4701e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f4702f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private A.e f4703g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private A.d f4704h;

        @Override // K5.A.b
        public A a() {
            String str = "";
            if (this.f4697a == null) {
                str = " sdkVersion";
            }
            if (this.f4698b == null) {
                str = str + " gmpAppId";
            }
            if (this.f4699c == null) {
                str = str + " platform";
            }
            if (this.f4700d == null) {
                str = str + " installationUuid";
            }
            if (this.f4701e == null) {
                str = str + " buildVersion";
            }
            if (this.f4702f == null) {
                str = str + " displayVersion";
            }
            if (str.isEmpty()) {
                return new C0968b(this.f4697a, this.f4698b, this.f4699c.intValue(), this.f4700d, this.f4701e, this.f4702f, this.f4703g, this.f4704h);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.b
        public A.b b(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f4701e = str;
            return this;
        }

        @Override // K5.A.b
        public A.b c(String str) {
            if (str == null) {
                throw new NullPointerException("Null displayVersion");
            }
            this.f4702f = str;
            return this;
        }

        @Override // K5.A.b
        public A.b d(String str) {
            if (str == null) {
                throw new NullPointerException("Null gmpAppId");
            }
            this.f4698b = str;
            return this;
        }

        @Override // K5.A.b
        public A.b e(String str) {
            if (str == null) {
                throw new NullPointerException("Null installationUuid");
            }
            this.f4700d = str;
            return this;
        }

        @Override // K5.A.b
        public A.b f(A.d dVar) {
            this.f4704h = dVar;
            return this;
        }

        @Override // K5.A.b
        public A.b g(int i10) {
            this.f4699c = Integer.valueOf(i10);
            return this;
        }

        @Override // K5.A.b
        public A.b h(String str) {
            if (str == null) {
                throw new NullPointerException("Null sdkVersion");
            }
            this.f4697a = str;
            return this;
        }

        @Override // K5.A.b
        public A.b i(A.e eVar) {
            this.f4703g = eVar;
            return this;
        }

        C0072b() {
        }

        private C0072b(A a10) {
            this.f4697a = a10.i();
            this.f4698b = a10.e();
            this.f4699c = Integer.valueOf(a10.h());
            this.f4700d = a10.f();
            this.f4701e = a10.c();
            this.f4702f = a10.d();
            this.f4703g = a10.j();
            this.f4704h = a10.g();
        }
    }

    @Override // K5.A
    public String c() {
        return this.f4693f;
    }

    @Override // K5.A
    public String d() {
        return this.f4694g;
    }

    @Override // K5.A
    public String e() {
        return this.f4690c;
    }

    public boolean equals(Object obj) {
        A.e eVar;
        A.d dVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A) {
            A a10 = (A) obj;
            if (this.f4689b.equals(a10.i()) && this.f4690c.equals(a10.e()) && this.f4691d == a10.h() && this.f4692e.equals(a10.f()) && this.f4693f.equals(a10.c()) && this.f4694g.equals(a10.d()) && ((eVar = this.f4695h) != null ? eVar.equals(a10.j()) : a10.j() == null) && ((dVar = this.f4696i) != null ? dVar.equals(a10.g()) : a10.g() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // K5.A
    public String f() {
        return this.f4692e;
    }

    @Override // K5.A
    public A.d g() {
        return this.f4696i;
    }

    @Override // K5.A
    public int h() {
        return this.f4691d;
    }

    public int hashCode() {
        int iHashCode = (((((((((((this.f4689b.hashCode() ^ 1000003) * 1000003) ^ this.f4690c.hashCode()) * 1000003) ^ this.f4691d) * 1000003) ^ this.f4692e.hashCode()) * 1000003) ^ this.f4693f.hashCode()) * 1000003) ^ this.f4694g.hashCode()) * 1000003;
        A.e eVar = this.f4695h;
        int iHashCode2 = (iHashCode ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        A.d dVar = this.f4696i;
        return iHashCode2 ^ (dVar != null ? dVar.hashCode() : 0);
    }

    @Override // K5.A
    public String i() {
        return this.f4689b;
    }

    @Override // K5.A
    public A.e j() {
        return this.f4695h;
    }

    @Override // K5.A
    protected A.b k() {
        return new C0072b(this);
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f4689b + ", gmpAppId=" + this.f4690c + ", platform=" + this.f4691d + ", installationUuid=" + this.f4692e + ", buildVersion=" + this.f4693f + ", displayVersion=" + this.f4694g + ", session=" + this.f4695h + ", ndkPayload=" + this.f4696i + "}";
    }

    private C0968b(String str, String str2, int i10, String str3, String str4, String str5, A.e eVar, A.d dVar) {
        this.f4689b = str;
        this.f4690c = str2;
        this.f4691d = i10;
        this.f4692e = str3;
        this.f4693f = str4;
        this.f4694g = str5;
        this.f4695h = eVar;
        this.f4696i = dVar;
    }
}
