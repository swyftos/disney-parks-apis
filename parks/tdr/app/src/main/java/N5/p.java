package N5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class p extends A.e.d.a.b.AbstractC0019d {
    private final String a;
    private final String b;
    private final long c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.java */
    static final class b extends A.e.d.a.b.AbstractC0019d.AbstractC0020a {
        private String a;
        private String b;
        private Long c;

        b() {
        }

        @Override // N5.A.e.d.a.b.AbstractC0019d.AbstractC0020a
        public A.e.d.a.b.AbstractC0019d a() {
            String str = "";
            if (this.a == null) {
                str = " name";
            }
            if (this.b == null) {
                str = str + " code";
            }
            if (this.c == null) {
                str = str + " address";
            }
            if (str.isEmpty()) {
                return new p(this.a, this.b, this.c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // N5.A.e.d.a.b.AbstractC0019d.AbstractC0020a
        public A.e.d.a.b.AbstractC0019d.AbstractC0020a b(long j) {
            this.c = Long.valueOf(j);
            return this;
        }

        @Override // N5.A.e.d.a.b.AbstractC0019d.AbstractC0020a
        public A.e.d.a.b.AbstractC0019d.AbstractC0020a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null code");
            }
            this.b = str;
            return this;
        }

        @Override // N5.A.e.d.a.b.AbstractC0019d.AbstractC0020a
        public A.e.d.a.b.AbstractC0019d.AbstractC0020a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.a = str;
            return this;
        }
    }

    @Override // N5.A.e.d.a.b.AbstractC0019d
    public long b() {
        return this.c;
    }

    @Override // N5.A.e.d.a.b.AbstractC0019d
    public String c() {
        return this.b;
    }

    @Override // N5.A.e.d.a.b.AbstractC0019d
    public String d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d.a.b.AbstractC0019d) {
            A.e.d.a.b.AbstractC0019d abstractC0019d = (A.e.d.a.b.AbstractC0019d) obj;
            if (this.a.equals(abstractC0019d.d()) && this.b.equals(abstractC0019d.c()) && this.c == abstractC0019d.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        long j = this.c;
        return ((int) (j ^ (j >>> 32))) ^ iHashCode;
    }

    public String toString() {
        return "Signal{name=" + this.a + ", code=" + this.b + ", address=" + this.c + "}";
    }

    private p(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }
}
