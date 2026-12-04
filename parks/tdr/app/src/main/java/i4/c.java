package i4;

/* JADX INFO: compiled from: AutoValue_SendRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class c extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f17768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g4.d<?> f17770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g4.g<?, byte[]> f17771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g4.c f17772e;

    /* JADX INFO: compiled from: AutoValue_SendRequest.java */
    static final class b extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o f17773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f17774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private g4.d<?> f17775c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private g4.g<?, byte[]> f17776d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private g4.c f17777e;

        b() {
        }

        @Override // i4.n.a
        public n a() {
            String str = "";
            if (this.f17773a == null) {
                str = " transportContext";
            }
            if (this.f17774b == null) {
                str = str + " transportName";
            }
            if (this.f17775c == null) {
                str = str + " event";
            }
            if (this.f17776d == null) {
                str = str + " transformer";
            }
            if (this.f17777e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new c(this.f17773a, this.f17774b, this.f17775c, this.f17776d, this.f17777e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // i4.n.a
        n.a b(g4.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f17777e = cVar;
            return this;
        }

        @Override // i4.n.a
        n.a c(g4.d<?> dVar) {
            if (dVar == null) {
                throw new NullPointerException("Null event");
            }
            this.f17775c = dVar;
            return this;
        }

        @Override // i4.n.a
        n.a d(g4.g<?, byte[]> gVar) {
            if (gVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f17776d = gVar;
            return this;
        }

        @Override // i4.n.a
        public n.a e(o oVar) {
            if (oVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f17773a = oVar;
            return this;
        }

        @Override // i4.n.a
        public n.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f17774b = str;
            return this;
        }
    }

    @Override // i4.n
    public g4.c b() {
        return this.f17772e;
    }

    @Override // i4.n
    g4.d<?> c() {
        return this.f17770c;
    }

    @Override // i4.n
    g4.g<?, byte[]> e() {
        return this.f17771d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f17768a.equals(nVar.f()) && this.f17769b.equals(nVar.g()) && this.f17770c.equals(nVar.c()) && this.f17771d.equals(nVar.e()) && this.f17772e.equals(nVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // i4.n
    public o f() {
        return this.f17768a;
    }

    @Override // i4.n
    public String g() {
        return this.f17769b;
    }

    public int hashCode() {
        return this.f17772e.hashCode() ^ ((((((((this.f17768a.hashCode() ^ 1000003) * 1000003) ^ this.f17769b.hashCode()) * 1000003) ^ this.f17770c.hashCode()) * 1000003) ^ this.f17771d.hashCode()) * 1000003);
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f17768a + ", transportName=" + this.f17769b + ", event=" + this.f17770c + ", transformer=" + this.f17771d + ", encoding=" + this.f17772e + "}";
    }

    private c(o oVar, String str, g4.d<?> dVar, g4.g<?, byte[]> gVar, g4.c cVar) {
        this.f17768a = oVar;
        this.f17769b = str;
        this.f17770c = dVar;
        this.f17771d = gVar;
        this.f17772e = cVar;
    }
}
