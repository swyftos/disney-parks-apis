package N5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class e extends A.d {
    private final B<A.d.b> a;
    private final String b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload.java */
    static final class b extends A.d.a {
        private B<A.d.b> a;
        private String b;

        b() {
        }

        @Override // N5.A.d.a
        public A.d a() {
            String str = "";
            if (this.a == null) {
                str = " files";
            }
            if (str.isEmpty()) {
                return new e(this.a, this.b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // N5.A.d.a
        public A.d.a b(B<A.d.b> b) {
            if (b == null) {
                throw new NullPointerException("Null files");
            }
            this.a = b;
            return this;
        }

        @Override // N5.A.d.a
        public A.d.a c(String str) {
            this.b = str;
            return this;
        }
    }

    @Override // N5.A.d
    public B<A.d.b> b() {
        return this.a;
    }

    @Override // N5.A.d
    public String c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.d) {
            A.d dVar = (A.d) obj;
            if (this.a.equals(dVar.b()) && ((str = this.b) != null ? str.equals(dVar.c()) : dVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "FilesPayload{files=" + this.a + ", orgId=" + this.b + "}";
    }

    private e(B<A.d.b> b2, String str) {
        this.a = b2;
        this.b = str;
    }
}
