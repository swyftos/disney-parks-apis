package l90;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
final class e extends k {
    private final k.b a;
    private final l90.a b;

    static final class b extends k.a {
        private k.b a;
        private l90.a b;

        b() {
        }

        @Override // l90.k.a
        public k a() {
            return new e(this.a, this.b);
        }

        @Override // l90.k.a
        public k.a b(l90.a aVar) {
            this.b = aVar;
            return this;
        }

        @Override // l90.k.a
        public k.a c(k.b bVar) {
            this.a = bVar;
            return this;
        }
    }

    @Override // l90.k
    public l90.a b() {
        return this.b;
    }

    @Override // l90.k
    public k.b c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            k.b bVar = this.a;
            if (bVar != null ? bVar.equals(kVar.c()) : kVar.c() == null) {
                l90.a aVar = this.b;
                if (aVar != null ? aVar.equals(kVar.b()) : kVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        k.b bVar = this.a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        l90.a aVar = this.b;
        return iHashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.a + ", androidClientInfo=" + this.b + "}";
    }

    private e(k.b bVar, l90.a aVar) {
        this.a = bVar;
        this.b = aVar;
    }
}
