package p084g4;

/* JADX INFO: compiled from: AutoValue_ClientInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class e extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k.b f33525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p084g4.a f33526b;

    /* JADX INFO: compiled from: AutoValue_ClientInfo.java */
    static final class b extends k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private k.b f33527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p084g4.a f33528b;

        b() {
        }

        @Override // g4.k.a
        public k a() {
            return new e(this.f33527a, this.f33528b);
        }

        @Override // g4.k.a
        public k.a b(p084g4.a aVar) {
            this.f33528b = aVar;
            return this;
        }

        @Override // g4.k.a
        public k.a c(k.b bVar) {
            this.f33527a = bVar;
            return this;
        }
    }

    @Override // p084g4.k
    public p084g4.a b() {
        return this.f33526b;
    }

    @Override // p084g4.k
    public k.b c() {
        return this.f33525a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            k.b bVar = this.f33525a;
            if (bVar != null ? bVar.equals(kVar.c()) : kVar.c() == null) {
                p084g4.a aVar = this.f33526b;
                if (aVar != null ? aVar.equals(kVar.b()) : kVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        k.b bVar = this.f33525a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        p084g4.a aVar = this.f33526b;
        return iHashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f33525a + ", androidClientInfo=" + this.f33526b + "}";
    }

    private e(k.b bVar, p084g4.a aVar) {
        this.f33525a = bVar;
        this.f33526b = aVar;
    }
}
