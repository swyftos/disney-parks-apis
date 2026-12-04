package N5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class o extends A.e.d.a.b.c {
    private final String a;
    private final String b;
    private final B<A.e.d.a.b.AbstractC0021e.AbstractC0023b> c;
    private final A.e.d.a.b.c d;
    private final int e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.java */
    static final class b extends A.e.d.a.b.c.AbstractC0018a {
        private String a;
        private String b;
        private B<A.e.d.a.b.AbstractC0021e.AbstractC0023b> c;
        private A.e.d.a.b.c d;
        private Integer e;

        b() {
        }

        @Override // N5.A.e.d.a.b.c.AbstractC0018a
        public A.e.d.a.b.c a() {
            String str = "";
            if (this.a == null) {
                str = " type";
            }
            if (this.c == null) {
                str = str + " frames";
            }
            if (this.e == null) {
                str = str + " overflowCount";
            }
            if (str.isEmpty()) {
                return new o(this.a, this.b, this.c, this.d, this.e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // N5.A.e.d.a.b.c.AbstractC0018a
        public A.e.d.a.b.c.AbstractC0018a b(A.e.d.a.b.c cVar) {
            this.d = cVar;
            return this;
        }

        @Override // N5.A.e.d.a.b.c.AbstractC0018a
        public A.e.d.a.b.c.AbstractC0018a c(B<A.e.d.a.b.AbstractC0021e.AbstractC0023b> b) {
            if (b == null) {
                throw new NullPointerException("Null frames");
            }
            this.c = b;
            return this;
        }

        @Override // N5.A.e.d.a.b.c.AbstractC0018a
        public A.e.d.a.b.c.AbstractC0018a d(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        @Override // N5.A.e.d.a.b.c.AbstractC0018a
        public A.e.d.a.b.c.AbstractC0018a e(String str) {
            this.b = str;
            return this;
        }

        @Override // N5.A.e.d.a.b.c.AbstractC0018a
        public A.e.d.a.b.c.AbstractC0018a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.a = str;
            return this;
        }
    }

    @Override // N5.A.e.d.a.b.c
    public A.e.d.a.b.c b() {
        return this.d;
    }

    @Override // N5.A.e.d.a.b.c
    public B<A.e.d.a.b.AbstractC0021e.AbstractC0023b> c() {
        return this.c;
    }

    @Override // N5.A.e.d.a.b.c
    public int d() {
        return this.e;
    }

    @Override // N5.A.e.d.a.b.c
    public String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        String str;
        A.e.d.a.b.c cVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d.a.b.c) {
            A.e.d.a.b.c cVar2 = (A.e.d.a.b.c) obj;
            if (this.a.equals(cVar2.f()) && ((str = this.b) != null ? str.equals(cVar2.e()) : cVar2.e() == null) && this.c.equals(cVar2.c()) && ((cVar = this.d) != null ? cVar.equals(cVar2.b()) : cVar2.b() == null) && this.e == cVar2.d()) {
                return true;
            }
        }
        return false;
    }

    @Override // N5.A.e.d.a.b.c
    public String f() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        A.e.d.a.b.c cVar = this.d;
        return this.e ^ ((iHashCode2 ^ (cVar != null ? cVar.hashCode() : 0)) * 1000003);
    }

    public String toString() {
        return "Exception{type=" + this.a + ", reason=" + this.b + ", frames=" + this.c + ", causedBy=" + this.d + ", overflowCount=" + this.e + "}";
    }

    private o(String str, String str2, B<A.e.d.a.b.AbstractC0021e.AbstractC0023b> b2, A.e.d.a.b.c cVar, int i) {
        this.a = str;
        this.b = str2;
        this.c = b2;
        this.d = cVar;
        this.e = i;
    }
}
