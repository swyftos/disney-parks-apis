package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_User.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class v extends A.e.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4880a;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_User.java */
    static final class b extends A.e.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4881a;

        b() {
        }

        @Override // K5.A.e.f.a
        public A.e.f a() {
            String str = "";
            if (this.f4881a == null) {
                str = " identifier";
            }
            if (str.isEmpty()) {
                return new v(this.f4881a);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.e.f.a
        public A.e.f.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f4881a = str;
            return this;
        }
    }

    @Override // K5.A.e.f
    public String b() {
        return this.f4880a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.f) {
            return this.f4880a.equals(((A.e.f) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f4880a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "User{identifier=" + this.f4880a + "}";
    }

    private v(String str) {
        this.f4880a = str;
    }
}
