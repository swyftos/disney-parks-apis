package v80;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
final class c extends n {
    private final o a;
    private final String b;
    private final t80.d<?> c;
    private final t80.g<?, byte[]> d;
    private final t80.c e;

    static final class b extends n.a {
        private o a;
        private String b;
        private t80.d<?> c;
        private t80.g<?, byte[]> d;
        private t80.c e;

        b() {
        }

        @Override // v80.n.a
        public n a() {
            String str = "";
            if (this.a == null) {
                str = " transportContext";
            }
            if (this.b == null) {
                str = str + " transportName";
            }
            if (this.c == null) {
                str = str + " event";
            }
            if (this.d == null) {
                str = str + " transformer";
            }
            if (this.e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new c(this.a, this.b, this.c, this.d, this.e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // v80.n.a
        n.a b(t80.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null encoding");
            }
            this.e = cVar;
            return this;
        }

        @Override // v80.n.a
        n.a c(t80.d<?> dVar) {
            if (dVar == null) {
                throw new NullPointerException("Null event");
            }
            this.c = dVar;
            return this;
        }

        @Override // v80.n.a
        n.a d(t80.g<?, byte[]> gVar) {
            if (gVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.d = gVar;
            return this;
        }

        @Override // v80.n.a
        public n.a e(o oVar) {
            if (oVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.a = oVar;
            return this;
        }

        @Override // v80.n.a
        public n.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.b = str;
            return this;
        }
    }

    @Override // v80.n
    public t80.c b() {
        return this.e;
    }

    @Override // v80.n
    t80.d<?> c() {
        return this.c;
    }

    @Override // v80.n
    t80.g<?, byte[]> e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.a.equals(nVar.f()) && this.b.equals(nVar.g()) && this.c.equals(nVar.c()) && this.d.equals(nVar.e()) && this.e.equals(nVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // v80.n
    public o f() {
        return this.a;
    }

    @Override // v80.n
    public String g() {
        return this.b;
    }

    public int hashCode() {
        return this.e.hashCode() ^ ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.a + ", transportName=" + this.b + ", event=" + this.c + ", transformer=" + this.d + ", encoding=" + this.e + "}";
    }

    private c(o oVar, String str, t80.d<?> dVar, t80.g<?, byte[]> gVar, t80.c cVar) {
        this.a = oVar;
        this.b = str;
        this.c = dVar;
        this.d = gVar;
        this.e = cVar;
    }
}
