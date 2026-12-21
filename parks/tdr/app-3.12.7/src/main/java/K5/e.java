package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class e extends A.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B<A.d.b> f4725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4726b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload.java */
    static final class b extends A.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private B<A.d.b> f4727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4728b;

        b() {
        }

        @Override // K5.A.d.a
        public A.d a() {
            String str = "";
            if (this.f4727a == null) {
                str = " files";
            }
            if (str.isEmpty()) {
                return new e(this.f4727a, this.f4728b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.d.a
        public A.d.a b(B<A.d.b> b10) {
            if (b10 == null) {
                throw new NullPointerException("Null files");
            }
            this.f4727a = b10;
            return this;
        }

        @Override // K5.A.d.a
        public A.d.a c(String str) {
            this.f4728b = str;
            return this;
        }
    }

    @Override // K5.A.d
    public B<A.d.b> b() {
        return this.f4725a;
    }

    @Override // K5.A.d
    public String c() {
        return this.f4726b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.d) {
            A.d dVar = (A.d) obj;
            if (this.f4725a.equals(dVar.b()) && ((str = this.f4726b) != null ? str.equals(dVar.c()) : dVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f4725a.hashCode() ^ 1000003) * 1000003;
        String str = this.f4726b;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "FilesPayload{files=" + this.f4725a + ", orgId=" + this.f4726b + "}";
    }

    private e(B<A.d.b> b10, String str) {
        this.f4725a = b10;
        this.f4726b = str;
    }
}
