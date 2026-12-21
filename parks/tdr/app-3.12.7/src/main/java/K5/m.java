package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class m extends A.e.d.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B<A.e.d.a.b.AbstractC0065e> f4808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A.e.d.a.b.c f4809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A.a f4810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A.e.d.a.b.AbstractC0063d f4811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B<A.e.d.a.b.AbstractC0059a> f4812e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution.java */
    static final class b extends A.e.d.a.b.AbstractC0061b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private B<A.e.d.a.b.AbstractC0065e> f4813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private A.e.d.a.b.c f4814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private A.a f4815c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private A.e.d.a.b.AbstractC0063d f4816d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private B<A.e.d.a.b.AbstractC0059a> f4817e;

        b() {
        }

        @Override // K5.A.e.d.a.b.AbstractC0061b
        public A.e.d.a.b a() {
            String str = "";
            if (this.f4816d == null) {
                str = " signal";
            }
            if (this.f4817e == null) {
                str = str + " binaries";
            }
            if (str.isEmpty()) {
                return new m(this.f4813a, this.f4814b, this.f4815c, this.f4816d, this.f4817e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // K5.A.e.d.a.b.AbstractC0061b
        public A.e.d.a.b.AbstractC0061b b(A.a aVar) {
            this.f4815c = aVar;
            return this;
        }

        @Override // K5.A.e.d.a.b.AbstractC0061b
        public A.e.d.a.b.AbstractC0061b c(B<A.e.d.a.b.AbstractC0059a> b10) {
            if (b10 == null) {
                throw new NullPointerException("Null binaries");
            }
            this.f4817e = b10;
            return this;
        }

        @Override // K5.A.e.d.a.b.AbstractC0061b
        public A.e.d.a.b.AbstractC0061b d(A.e.d.a.b.c cVar) {
            this.f4814b = cVar;
            return this;
        }

        @Override // K5.A.e.d.a.b.AbstractC0061b
        public A.e.d.a.b.AbstractC0061b e(A.e.d.a.b.AbstractC0063d abstractC0063d) {
            if (abstractC0063d == null) {
                throw new NullPointerException("Null signal");
            }
            this.f4816d = abstractC0063d;
            return this;
        }

        @Override // K5.A.e.d.a.b.AbstractC0061b
        public A.e.d.a.b.AbstractC0061b f(B<A.e.d.a.b.AbstractC0065e> b10) {
            this.f4813a = b10;
            return this;
        }
    }

    @Override // K5.A.e.d.a.b
    public A.a b() {
        return this.f4810c;
    }

    @Override // K5.A.e.d.a.b
    public B<A.e.d.a.b.AbstractC0059a> c() {
        return this.f4812e;
    }

    @Override // K5.A.e.d.a.b
    public A.e.d.a.b.c d() {
        return this.f4809b;
    }

    @Override // K5.A.e.d.a.b
    public A.e.d.a.b.AbstractC0063d e() {
        return this.f4811d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.d.a.b) {
            A.e.d.a.b bVar = (A.e.d.a.b) obj;
            B<A.e.d.a.b.AbstractC0065e> b10 = this.f4808a;
            if (b10 != null ? b10.equals(bVar.f()) : bVar.f() == null) {
                A.e.d.a.b.c cVar = this.f4809b;
                if (cVar != null ? cVar.equals(bVar.d()) : bVar.d() == null) {
                    A.a aVar = this.f4810c;
                    if (aVar != null ? aVar.equals(bVar.b()) : bVar.b() == null) {
                        if (this.f4811d.equals(bVar.e()) && this.f4812e.equals(bVar.c())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // K5.A.e.d.a.b
    public B<A.e.d.a.b.AbstractC0065e> f() {
        return this.f4808a;
    }

    public int hashCode() {
        B<A.e.d.a.b.AbstractC0065e> b10 = this.f4808a;
        int iHashCode = ((b10 == null ? 0 : b10.hashCode()) ^ 1000003) * 1000003;
        A.e.d.a.b.c cVar = this.f4809b;
        int iHashCode2 = (iHashCode ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        A.a aVar = this.f4810c;
        return this.f4812e.hashCode() ^ ((((iHashCode2 ^ (aVar != null ? aVar.hashCode() : 0)) * 1000003) ^ this.f4811d.hashCode()) * 1000003);
    }

    public String toString() {
        return "Execution{threads=" + this.f4808a + ", exception=" + this.f4809b + ", appExitInfo=" + this.f4810c + ", signal=" + this.f4811d + ", binaries=" + this.f4812e + "}";
    }

    private m(B<A.e.d.a.b.AbstractC0065e> b10, A.e.d.a.b.c cVar, A.a aVar, A.e.d.a.b.AbstractC0063d abstractC0063d, B<A.e.d.a.b.AbstractC0059a> b11) {
        this.f4808a = b10;
        this.f4809b = cVar;
        this.f4810c = aVar;
        this.f4811d = abstractC0063d;
        this.f4812e = b11;
    }
}
