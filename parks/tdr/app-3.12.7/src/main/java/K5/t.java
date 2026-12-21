package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Log.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class t extends A.e.d.AbstractC0069d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4870a;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Log.java */
    static final class b extends A.e.d.AbstractC0069d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4871a;

        b() {
        }

        @Override // K5.A.e.d.AbstractC0069d.a
        public A.e.d.AbstractC0069d a() {
            String str = "";
            if (this.f4871a == null) {
                str = " content";
            }
            if (str.isEmpty()) {
                return new t(this.f4871a);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.e.d.AbstractC0069d.a
        public A.e.d.AbstractC0069d.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null content");
            }
            this.f4871a = str;
            return this;
        }
    }

    @Override // K5.A.e.d.AbstractC0069d
    public String b() {
        return this.f4870a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d.AbstractC0069d) {
            return this.f4870a.equals(((A.e.d.AbstractC0069d) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f4870a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Log{content=" + this.f4870a + "}";
    }

    private t(String str) {
        this.f4870a = str;
    }
}
