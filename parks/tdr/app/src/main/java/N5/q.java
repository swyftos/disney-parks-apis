package N5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class q extends A.e.d.a.b.AbstractC0021e {
    private final String a;
    private final int b;
    private final B<A.e.d.a.b.AbstractC0021e.AbstractC0023b> c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.java */
    static final class b extends A.e.d.a.b.AbstractC0021e.AbstractC0022a {
        private String a;
        private Integer b;
        private B<A.e.d.a.b.AbstractC0021e.AbstractC0023b> c;

        b() {
        }

        @Override // N5.A.e.d.a.b.AbstractC0021e.AbstractC0022a
        public A.e.d.a.b.AbstractC0021e a() {
            String str = "";
            if (this.a == null) {
                str = " name";
            }
            if (this.b == null) {
                str = str + " importance";
            }
            if (this.c == null) {
                str = str + " frames";
            }
            if (str.isEmpty()) {
                return new q(this.a, this.b.intValue(), this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // N5.A.e.d.a.b.AbstractC0021e.AbstractC0022a
        public A.e.d.a.b.AbstractC0021e.AbstractC0022a b(B<A.e.d.a.b.AbstractC0021e.AbstractC0023b> b) {
            if (b == null) {
                throw new NullPointerException("Null frames");
            }
            this.c = b;
            return this;
        }

        @Override // N5.A.e.d.a.b.AbstractC0021e.AbstractC0022a
        public A.e.d.a.b.AbstractC0021e.AbstractC0022a c(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        @Override // N5.A.e.d.a.b.AbstractC0021e.AbstractC0022a
        public A.e.d.a.b.AbstractC0021e.AbstractC0022a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.a = str;
            return this;
        }
    }

    @Override // N5.A.e.d.a.b.AbstractC0021e
    public B<A.e.d.a.b.AbstractC0021e.AbstractC0023b> b() {
        return this.c;
    }

    @Override // N5.A.e.d.a.b.AbstractC0021e
    public int c() {
        return this.b;
    }

    @Override // N5.A.e.d.a.b.AbstractC0021e
    public String d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d.a.b.AbstractC0021e) {
            A.e.d.a.b.AbstractC0021e abstractC0021e = (A.e.d.a.b.AbstractC0021e) obj;
            if (this.a.equals(abstractC0021e.d()) && this.b == abstractC0021e.c() && this.c.equals(abstractC0021e.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public String toString() {
        return "Thread{name=" + this.a + ", importance=" + this.b + ", frames=" + this.c + "}";
    }

    private q(String str, int i, B<A.e.d.a.b.AbstractC0021e.AbstractC0023b> b2) {
        this.a = str;
        this.b = i;
        this.c = b2;
    }
}
