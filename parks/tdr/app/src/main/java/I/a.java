package I;

/* JADX INFO: compiled from: AutoValue_GraphicDeviceInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f1261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f1262d;

    /* JADX INFO: compiled from: AutoValue_GraphicDeviceInfo.java */
    static final class b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f1264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f1265c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f1266d;

        b() {
        }

        @Override // I.e.a
        public e a() {
            String str = "";
            if (this.f1263a == null) {
                str = " glVersion";
            }
            if (this.f1264b == null) {
                str = str + " eglVersion";
            }
            if (this.f1265c == null) {
                str = str + " glExtensions";
            }
            if (this.f1266d == null) {
                str = str + " eglExtensions";
            }
            if (str.isEmpty()) {
                return new a(this.f1263a, this.f1264b, this.f1265c, this.f1266d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // I.e.a
        public e.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglExtensions");
            }
            this.f1266d = str;
            return this;
        }

        @Override // I.e.a
        public e.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglVersion");
            }
            this.f1264b = str;
            return this;
        }

        @Override // I.e.a
        public e.a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null glExtensions");
            }
            this.f1265c = str;
            return this;
        }

        @Override // I.e.a
        public e.a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null glVersion");
            }
            this.f1263a = str;
            return this;
        }
    }

    @Override // I.e
    public String b() {
        return this.f1262d;
    }

    @Override // I.e
    public String c() {
        return this.f1260b;
    }

    @Override // I.e
    public String d() {
        return this.f1261c;
    }

    @Override // I.e
    public String e() {
        return this.f1259a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f1259a.equals(eVar.e()) && this.f1260b.equals(eVar.c()) && this.f1261c.equals(eVar.d()) && this.f1262d.equals(eVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f1262d.hashCode() ^ ((((((this.f1259a.hashCode() ^ 1000003) * 1000003) ^ this.f1260b.hashCode()) * 1000003) ^ this.f1261c.hashCode()) * 1000003);
    }

    public String toString() {
        return "GraphicDeviceInfo{glVersion=" + this.f1259a + ", eglVersion=" + this.f1260b + ", glExtensions=" + this.f1261c + ", eglExtensions=" + this.f1262d + "}";
    }

    private a(String str, String str2, String str3, String str4) {
        this.f1259a = str;
        this.f1260b = str2;
        this.f1261c = str3;
        this.f1262d = str4;
    }
}
