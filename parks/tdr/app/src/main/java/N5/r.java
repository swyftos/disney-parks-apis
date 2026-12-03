package N5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class r extends A.e.d.a.b.AbstractC0021e.AbstractC0023b {
    private final long a;
    private final String b;
    private final String c;
    private final long d;
    private final int e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
    static final class b extends A.e.d.a.b.AbstractC0021e.AbstractC0023b.AbstractC0024a {
        private Long a;
        private String b;
        private String c;
        private Long d;
        private Integer e;

        b() {
        }

        @Override // N5.A.e.d.a.b.AbstractC0021e.AbstractC0023b.AbstractC0024a
        public A.e.d.a.b.AbstractC0021e.AbstractC0023b a() {
            String str = "";
            if (this.a == null) {
                str = " pc";
            }
            if (this.b == null) {
                str = str + " symbol";
            }
            if (this.d == null) {
                str = str + " offset";
            }
            if (this.e == null) {
                str = str + " importance";
            }
            if (str.isEmpty()) {
                return new r(this.a.longValue(), this.b, this.c, this.d.longValue(), this.e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // N5.A.e.d.a.b.AbstractC0021e.AbstractC0023b.AbstractC0024a
        public A.e.d.a.b.AbstractC0021e.AbstractC0023b.AbstractC0024a b(String str) {
            this.c = str;
            return this;
        }

        @Override // N5.A.e.d.a.b.AbstractC0021e.AbstractC0023b.AbstractC0024a
        public A.e.d.a.b.AbstractC0021e.AbstractC0023b.AbstractC0024a c(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        @Override // N5.A.e.d.a.b.AbstractC0021e.AbstractC0023b.AbstractC0024a
        public A.e.d.a.b.AbstractC0021e.AbstractC0023b.AbstractC0024a d(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // N5.A.e.d.a.b.AbstractC0021e.AbstractC0023b.AbstractC0024a
        public A.e.d.a.b.AbstractC0021e.AbstractC0023b.AbstractC0024a e(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // N5.A.e.d.a.b.AbstractC0021e.AbstractC0023b.AbstractC0024a
        public A.e.d.a.b.AbstractC0021e.AbstractC0023b.AbstractC0024a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            this.b = str;
            return this;
        }
    }

    @Override // N5.A.e.d.a.b.AbstractC0021e.AbstractC0023b
    public String b() {
        return this.c;
    }

    @Override // N5.A.e.d.a.b.AbstractC0021e.AbstractC0023b
    public int c() {
        return this.e;
    }

    @Override // N5.A.e.d.a.b.AbstractC0021e.AbstractC0023b
    public long d() {
        return this.d;
    }

    @Override // N5.A.e.d.a.b.AbstractC0021e.AbstractC0023b
    public long e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d.a.b.AbstractC0021e.AbstractC0023b) {
            A.e.d.a.b.AbstractC0021e.AbstractC0023b abstractC0023b = (A.e.d.a.b.AbstractC0021e.AbstractC0023b) obj;
            if (this.a == abstractC0023b.e() && this.b.equals(abstractC0023b.f()) && ((str = this.c) != null ? str.equals(abstractC0023b.b()) : abstractC0023b.b() == null) && this.d == abstractC0023b.d() && this.e == abstractC0023b.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // N5.A.e.d.a.b.AbstractC0021e.AbstractC0023b
    public String f() {
        return this.b;
    }

    public int hashCode() {
        long j = this.a;
        int iHashCode = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j2 = this.d;
        return this.e ^ ((iHashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public String toString() {
        return "Frame{pc=" + this.a + ", symbol=" + this.b + ", file=" + this.c + ", offset=" + this.d + ", importance=" + this.e + "}";
    }

    private r(long j, String str, String str2, long j2, int i) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = j2;
        this.e = i;
    }
}
