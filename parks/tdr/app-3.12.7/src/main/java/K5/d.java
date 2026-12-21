package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_CustomAttribute.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class d extends A.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4722b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_CustomAttribute.java */
    static final class b extends A.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4724b;

        b() {
        }

        @Override // K5.A.c.a
        public A.c a() {
            String str = "";
            if (this.f4723a == null) {
                str = " key";
            }
            if (this.f4724b == null) {
                str = str + " value";
            }
            if (str.isEmpty()) {
                return new d(this.f4723a, this.f4724b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.c.a
        public A.c.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null key");
            }
            this.f4723a = str;
            return this;
        }

        @Override // K5.A.c.a
        public A.c.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null value");
            }
            this.f4724b = str;
            return this;
        }
    }

    @Override // K5.A.c
    public String b() {
        return this.f4721a;
    }

    @Override // K5.A.c
    public String c() {
        return this.f4722b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.c) {
            A.c cVar = (A.c) obj;
            if (this.f4721a.equals(cVar.b()) && this.f4722b.equals(cVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f4722b.hashCode() ^ ((this.f4721a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "CustomAttribute{key=" + this.f4721a + ", value=" + this.f4722b + "}";
    }

    private d(String str, String str2) {
        this.f4721a = str;
        this.f4722b = str2;
    }
}
