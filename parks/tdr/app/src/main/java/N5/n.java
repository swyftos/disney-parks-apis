package N5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class n extends A.e.d.a.b.AbstractC0015a {
    private final long a;
    private final long b;
    private final String c;
    private final String d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.java */
    static final class b extends A.e.d.a.b.AbstractC0015a.AbstractC0016a {
        private Long a;
        private Long b;
        private String c;
        private String d;

        b() {
        }

        @Override // N5.A.e.d.a.b.AbstractC0015a.AbstractC0016a
        public A.e.d.a.b.AbstractC0015a a() {
            String str = "";
            if (this.a == null) {
                str = " baseAddress";
            }
            if (this.b == null) {
                str = str + " size";
            }
            if (this.c == null) {
                str = str + " name";
            }
            if (str.isEmpty()) {
                return new n(this.a.longValue(), this.b.longValue(), this.c, this.d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // N5.A.e.d.a.b.AbstractC0015a.AbstractC0016a
        public A.e.d.a.b.AbstractC0015a.AbstractC0016a b(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // N5.A.e.d.a.b.AbstractC0015a.AbstractC0016a
        public A.e.d.a.b.AbstractC0015a.AbstractC0016a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.c = str;
            return this;
        }

        @Override // N5.A.e.d.a.b.AbstractC0015a.AbstractC0016a
        public A.e.d.a.b.AbstractC0015a.AbstractC0016a d(long j) {
            this.b = Long.valueOf(j);
            return this;
        }

        @Override // N5.A.e.d.a.b.AbstractC0015a.AbstractC0016a
        public A.e.d.a.b.AbstractC0015a.AbstractC0016a e(String str) {
            this.d = str;
            return this;
        }
    }

    @Override // N5.A.e.d.a.b.AbstractC0015a
    public long b() {
        return this.a;
    }

    @Override // N5.A.e.d.a.b.AbstractC0015a
    public String c() {
        return this.c;
    }

    @Override // N5.A.e.d.a.b.AbstractC0015a
    public long d() {
        return this.b;
    }

    @Override // N5.A.e.d.a.b.AbstractC0015a
    public String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d.a.b.AbstractC0015a) {
            A.e.d.a.b.AbstractC0015a abstractC0015a = (A.e.d.a.b.AbstractC0015a) obj;
            if (this.a == abstractC0015a.b() && this.b == abstractC0015a.d() && this.c.equals(abstractC0015a.c()) && ((str = this.d) != null ? str.equals(abstractC0015a.e()) : abstractC0015a.e() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int iHashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.c.hashCode()) * 1000003;
        String str = this.d;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.a + ", size=" + this.b + ", name=" + this.c + ", uuid=" + this.d + "}";
    }

    private n(long j, long j2, String str, String str2) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
    }
}
