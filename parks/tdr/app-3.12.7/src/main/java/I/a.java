package I;

/* JADX INFO: compiled from: AutoValue_GraphicDeviceInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f2625d;

    /* JADX INFO: compiled from: AutoValue_GraphicDeviceInfo.java */
    static final class b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f2628c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f2629d;

        b() {
        }

        @Override // I.e.a
        public e a() {
            String str = "";
            if (this.f2626a == null) {
                str = " glVersion";
            }
            if (this.f2627b == null) {
                str = str + " eglVersion";
            }
            if (this.f2628c == null) {
                str = str + " glExtensions";
            }
            if (this.f2629d == null) {
                str = str + " eglExtensions";
            }
            if (str.isEmpty()) {
                return new a(this.f2626a, this.f2627b, this.f2628c, this.f2629d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // I.e.a
        public e.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglExtensions");
            }
            this.f2629d = str;
            return this;
        }

        @Override // I.e.a
        public e.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglVersion");
            }
            this.f2627b = str;
            return this;
        }

        @Override // I.e.a
        public e.a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null glExtensions");
            }
            this.f2628c = str;
            return this;
        }

        @Override // I.e.a
        public e.a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null glVersion");
            }
            this.f2626a = str;
            return this;
        }
    }

    @Override // I.e
    public String b() {
        return this.f2625d;
    }

    @Override // I.e
    public String c() {
        return this.f2623b;
    }

    @Override // I.e
    public String d() {
        return this.f2624c;
    }

    @Override // I.e
    public String e() {
        return this.f2622a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f2622a.equals(eVar.e()) && this.f2623b.equals(eVar.c()) && this.f2624c.equals(eVar.d()) && this.f2625d.equals(eVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f2625d.hashCode() ^ ((((((this.f2622a.hashCode() ^ 1000003) * 1000003) ^ this.f2623b.hashCode()) * 1000003) ^ this.f2624c.hashCode()) * 1000003);
    }

    public String toString() {
        return "GraphicDeviceInfo{glVersion=" + this.f2622a + ", eglVersion=" + this.f2623b + ", glExtensions=" + this.f2624c + ", eglExtensions=" + this.f2625d + "}";
    }

    private a(String str, String str2, String str3, String str4) {
        this.f2622a = str;
        this.f2623b = str2;
        this.f2624c = str3;
        this.f2625d = str4;
    }
}
