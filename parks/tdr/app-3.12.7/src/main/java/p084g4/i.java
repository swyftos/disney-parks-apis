package p084g4;

/* JADX INFO: compiled from: AutoValue_NetworkConnectionInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class i extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o.c f33558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o.b f33559b;

    /* JADX INFO: compiled from: AutoValue_NetworkConnectionInfo.java */
    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o.c f33560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private o.b f33561b;

        b() {
        }

        @Override // g4.o.a
        public o a() {
            return new i(this.f33560a, this.f33561b);
        }

        @Override // g4.o.a
        public o.a b(o.b bVar) {
            this.f33561b = bVar;
            return this;
        }

        @Override // g4.o.a
        public o.a c(o.c cVar) {
            this.f33560a = cVar;
            return this;
        }
    }

    @Override // p084g4.o
    public o.b b() {
        return this.f33559b;
    }

    @Override // p084g4.o
    public o.c c() {
        return this.f33558a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            o.c cVar = this.f33558a;
            if (cVar != null ? cVar.equals(oVar.c()) : oVar.c() == null) {
                o.b bVar = this.f33559b;
                if (bVar != null ? bVar.equals(oVar.b()) : oVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        o.c cVar = this.f33558a;
        int iHashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        o.b bVar = this.f33559b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f33558a + ", mobileSubtype=" + this.f33559b + "}";
    }

    private i(o.c cVar, o.b bVar) {
        this.f33558a = cVar;
        this.f33559b = bVar;
    }
}
