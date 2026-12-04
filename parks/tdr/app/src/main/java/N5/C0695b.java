package N5;

/* JADX INFO: renamed from: N5.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CrashlyticsReport.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0695b extends A {
    private final String b;
    private final String c;
    private final int d;
    private final String e;
    private final String f;
    private final String g;
    private final A.e h;
    private final A.d i;

    /* JADX INFO: renamed from: N5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport.java */
    static final class C0028b extends A.b {
        private String a;
        private String b;
        private Integer c;
        private String d;
        private String e;
        private String f;
        private A.e g;
        private A.d h;

        @Override // N5.A.b
        public A a() {
            String str = "";
            if (this.a == null) {
                str = " sdkVersion";
            }
            if (this.b == null) {
                str = str + " gmpAppId";
            }
            if (this.c == null) {
                str = str + " platform";
            }
            if (this.d == null) {
                str = str + " installationUuid";
            }
            if (this.e == null) {
                str = str + " buildVersion";
            }
            if (this.f == null) {
                str = str + " displayVersion";
            }
            if (str.isEmpty()) {
                return new C0695b(this.a, this.b, this.c.intValue(), this.d, this.e, this.f, this.g, this.h);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // N5.A.b
        public A.b b(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.e = str;
            return this;
        }

        @Override // N5.A.b
        public A.b c(String str) {
            if (str == null) {
                throw new NullPointerException("Null displayVersion");
            }
            this.f = str;
            return this;
        }

        @Override // N5.A.b
        public A.b d(String str) {
            if (str == null) {
                throw new NullPointerException("Null gmpAppId");
            }
            this.b = str;
            return this;
        }

        @Override // N5.A.b
        public A.b e(String str) {
            if (str == null) {
                throw new NullPointerException("Null installationUuid");
            }
            this.d = str;
            return this;
        }

        @Override // N5.A.b
        public A.b f(A.d dVar) {
            this.h = dVar;
            return this;
        }

        @Override // N5.A.b
        public A.b g(int i) {
            this.c = Integer.valueOf(i);
            return this;
        }

        @Override // N5.A.b
        public A.b h(String str) {
            if (str == null) {
                throw new NullPointerException("Null sdkVersion");
            }
            this.a = str;
            return this;
        }

        @Override // N5.A.b
        public A.b i(A.e eVar) {
            this.g = eVar;
            return this;
        }

        C0028b() {
        }

        private C0028b(A a) {
            this.a = a.i();
            this.b = a.e();
            this.c = Integer.valueOf(a.h());
            this.d = a.f();
            this.e = a.c();
            this.f = a.d();
            this.g = a.j();
            this.h = a.g();
        }
    }

    @Override // N5.A
    public String c() {
        return this.f;
    }

    @Override // N5.A
    public String d() {
        return this.g;
    }

    @Override // N5.A
    public String e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        A.e eVar;
        A.d dVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A) {
            A a2 = (A) obj;
            if (this.b.equals(a2.i()) && this.c.equals(a2.e()) && this.d == a2.h() && this.e.equals(a2.f()) && this.f.equals(a2.c()) && this.g.equals(a2.d()) && ((eVar = this.h) != null ? eVar.equals(a2.j()) : a2.j() == null) && ((dVar = this.i) != null ? dVar.equals(a2.g()) : a2.g() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // N5.A
    public String f() {
        return this.e;
    }

    @Override // N5.A
    public A.d g() {
        return this.i;
    }

    @Override // N5.A
    public int h() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = (((((((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g.hashCode()) * 1000003;
        A.e eVar = this.h;
        int iHashCode2 = (iHashCode ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        A.d dVar = this.i;
        return iHashCode2 ^ (dVar != null ? dVar.hashCode() : 0);
    }

    @Override // N5.A
    public String i() {
        return this.b;
    }

    @Override // N5.A
    public A.e j() {
        return this.h;
    }

    @Override // N5.A
    protected A.b k() {
        return new C0028b(this);
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", buildVersion=" + this.f + ", displayVersion=" + this.g + ", session=" + this.h + ", ndkPayload=" + this.i + "}";
    }

    private C0695b(String str, String str2, int i, String str3, String str4, String str5, A.e eVar, A.d dVar) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = eVar;
        this.i = dVar;
    }
}
