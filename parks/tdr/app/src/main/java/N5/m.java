package N5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class m extends A.e.d.a.b {
    private final B<A.e.d.a.b.AbstractC0021e> a;
    private final A.e.d.a.b.c b;
    private final A.a c;
    private final A.e.d.a.b.AbstractC0019d d;
    private final B<A.e.d.a.b.AbstractC0015a> e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution.java */
    static final class b extends A.e.d.a.b.AbstractC0017b {
        private B<A.e.d.a.b.AbstractC0021e> a;
        private A.e.d.a.b.c b;
        private A.a c;
        private A.e.d.a.b.AbstractC0019d d;
        private B<A.e.d.a.b.AbstractC0015a> e;

        b() {
        }

        @Override // N5.A.e.d.a.b.AbstractC0017b
        public A.e.d.a.b a() {
            String str = "";
            if (this.d == null) {
                str = " signal";
            }
            if (this.e == null) {
                str = str + " binaries";
            }
            if (str.isEmpty()) {
                return new m(this.a, this.b, this.c, this.d, this.e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // N5.A.e.d.a.b.AbstractC0017b
        public A.e.d.a.b.AbstractC0017b b(A.a aVar) {
            this.c = aVar;
            return this;
        }

        @Override // N5.A.e.d.a.b.AbstractC0017b
        public A.e.d.a.b.AbstractC0017b c(B<A.e.d.a.b.AbstractC0015a> b) {
            if (b == null) {
                throw new NullPointerException("Null binaries");
            }
            this.e = b;
            return this;
        }

        @Override // N5.A.e.d.a.b.AbstractC0017b
        public A.e.d.a.b.AbstractC0017b d(A.e.d.a.b.c cVar) {
            this.b = cVar;
            return this;
        }

        @Override // N5.A.e.d.a.b.AbstractC0017b
        public A.e.d.a.b.AbstractC0017b e(A.e.d.a.b.AbstractC0019d abstractC0019d) {
            if (abstractC0019d == null) {
                throw new NullPointerException("Null signal");
            }
            this.d = abstractC0019d;
            return this;
        }

        @Override // N5.A.e.d.a.b.AbstractC0017b
        public A.e.d.a.b.AbstractC0017b f(B<A.e.d.a.b.AbstractC0021e> b) {
            this.a = b;
            return this;
        }
    }

    @Override // N5.A.e.d.a.b
    public A.a b() {
        return this.c;
    }

    @Override // N5.A.e.d.a.b
    public B<A.e.d.a.b.AbstractC0015a> c() {
        return this.e;
    }

    @Override // N5.A.e.d.a.b
    public A.e.d.a.b.c d() {
        return this.b;
    }

    @Override // N5.A.e.d.a.b
    public A.e.d.a.b.AbstractC0019d e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d.a.b) {
            A.e.d.a.b bVar = (A.e.d.a.b) obj;
            B<A.e.d.a.b.AbstractC0021e> b2 = this.a;
            if (b2 != null ? b2.equals(bVar.f()) : bVar.f() == null) {
                A.e.d.a.b.c cVar = this.b;
                if (cVar != null ? cVar.equals(bVar.d()) : bVar.d() == null) {
                    A.a aVar = this.c;
                    if (aVar != null ? aVar.equals(bVar.b()) : bVar.b() == null) {
                        if (this.d.equals(bVar.e()) && this.e.equals(bVar.c())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // N5.A.e.d.a.b
    public B<A.e.d.a.b.AbstractC0021e> f() {
        return this.a;
    }

    public int hashCode() {
        B<A.e.d.a.b.AbstractC0021e> b2 = this.a;
        int iHashCode = ((b2 == null ? 0 : b2.hashCode()) ^ 1000003) * 1000003;
        A.e.d.a.b.c cVar = this.b;
        int iHashCode2 = (iHashCode ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        A.a aVar = this.c;
        return this.e.hashCode() ^ ((((iHashCode2 ^ (aVar != null ? aVar.hashCode() : 0)) * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", signal=" + this.d + ", binaries=" + this.e + "}";
    }

    private m(B<A.e.d.a.b.AbstractC0021e> b2, A.e.d.a.b.c cVar, A.a aVar, A.e.d.a.b.AbstractC0019d abstractC0019d, B<A.e.d.a.b.AbstractC0015a> b3) {
        this.a = b2;
        this.b = cVar;
        this.c = aVar;
        this.d = abstractC0019d;
        this.e = b3;
    }
}
