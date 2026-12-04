package N5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class l extends A.e.d.a {
    private final A.e.d.a.b a;
    private final B<A.c> b;
    private final B<A.c> c;
    private final Boolean d;
    private final int e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
    static final class b extends A.e.d.a.AbstractC0014a {
        private A.e.d.a.b a;
        private B<A.c> b;
        private B<A.c> c;
        private Boolean d;
        private Integer e;

        @Override // N5.A.e.d.a.AbstractC0014a
        public A.e.d.a a() {
            String str = "";
            if (this.a == null) {
                str = " execution";
            }
            if (this.e == null) {
                str = str + " uiOrientation";
            }
            if (str.isEmpty()) {
                return new l(this.a, this.b, this.c, this.d, this.e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // N5.A.e.d.a.AbstractC0014a
        public A.e.d.a.AbstractC0014a b(Boolean bool) {
            this.d = bool;
            return this;
        }

        @Override // N5.A.e.d.a.AbstractC0014a
        public A.e.d.a.AbstractC0014a c(B<A.c> b) {
            this.b = b;
            return this;
        }

        @Override // N5.A.e.d.a.AbstractC0014a
        public A.e.d.a.AbstractC0014a d(A.e.d.a.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null execution");
            }
            this.a = bVar;
            return this;
        }

        @Override // N5.A.e.d.a.AbstractC0014a
        public A.e.d.a.AbstractC0014a e(B<A.c> b) {
            this.c = b;
            return this;
        }

        @Override // N5.A.e.d.a.AbstractC0014a
        public A.e.d.a.AbstractC0014a f(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        b() {
        }

        private b(A.e.d.a aVar) {
            this.a = aVar.d();
            this.b = aVar.c();
            this.c = aVar.e();
            this.d = aVar.b();
            this.e = Integer.valueOf(aVar.f());
        }
    }

    @Override // N5.A.e.d.a
    public Boolean b() {
        return this.d;
    }

    @Override // N5.A.e.d.a
    public B<A.c> c() {
        return this.b;
    }

    @Override // N5.A.e.d.a
    public A.e.d.a.b d() {
        return this.a;
    }

    @Override // N5.A.e.d.a
    public B<A.c> e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        B<A.c> b2;
        B<A.c> b3;
        Boolean bool;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d.a) {
            A.e.d.a aVar = (A.e.d.a) obj;
            if (this.a.equals(aVar.d()) && ((b2 = this.b) != null ? b2.equals(aVar.c()) : aVar.c() == null) && ((b3 = this.c) != null ? b3.equals(aVar.e()) : aVar.e() == null) && ((bool = this.d) != null ? bool.equals(aVar.b()) : aVar.b() == null) && this.e == aVar.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // N5.A.e.d.a
    public int f() {
        return this.e;
    }

    @Override // N5.A.e.d.a
    public A.e.d.a.AbstractC0014a g() {
        return new b(this);
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        B<A.c> b2 = this.b;
        int iHashCode2 = (iHashCode ^ (b2 == null ? 0 : b2.hashCode())) * 1000003;
        B<A.c> b3 = this.c;
        int iHashCode3 = (iHashCode2 ^ (b3 == null ? 0 : b3.hashCode())) * 1000003;
        Boolean bool = this.d;
        return this.e ^ ((iHashCode3 ^ (bool != null ? bool.hashCode() : 0)) * 1000003);
    }

    public String toString() {
        return "Application{execution=" + this.a + ", customAttributes=" + this.b + ", internalKeys=" + this.c + ", background=" + this.d + ", uiOrientation=" + this.e + "}";
    }

    private l(A.e.d.a.b bVar, B<A.c> b2, B<A.c> b3, Boolean bool, int i) {
        this.a = bVar;
        this.b = b2;
        this.c = b3;
        this.d = bool;
        this.e = i;
    }
}
