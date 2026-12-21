package p060e6;

/* JADX INFO: compiled from: AutoValue_InstallationResponse.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f33025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f33027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f33028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d.b f33029e;

    /* JADX INFO: compiled from: AutoValue_InstallationResponse.java */
    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f33030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f33031b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f33032c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f33033d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d.b f33034e;

        b() {
        }

        @Override // e6.d.a
        public d a() {
            return new a(this.f33030a, this.f33031b, this.f33032c, this.f33033d, this.f33034e);
        }

        @Override // e6.d.a
        public d.a b(f fVar) {
            this.f33033d = fVar;
            return this;
        }

        @Override // e6.d.a
        public d.a c(String str) {
            this.f33031b = str;
            return this;
        }

        @Override // e6.d.a
        public d.a d(String str) {
            this.f33032c = str;
            return this;
        }

        @Override // e6.d.a
        public d.a e(d.b bVar) {
            this.f33034e = bVar;
            return this;
        }

        @Override // e6.d.a
        public d.a f(String str) {
            this.f33030a = str;
            return this;
        }
    }

    @Override // p060e6.d
    public f b() {
        return this.f33028d;
    }

    @Override // p060e6.d
    public String c() {
        return this.f33026b;
    }

    @Override // p060e6.d
    public String d() {
        return this.f33027c;
    }

    @Override // p060e6.d
    public d.b e() {
        return this.f33029e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str = this.f33025a;
            if (str != null ? str.equals(dVar.f()) : dVar.f() == null) {
                String str2 = this.f33026b;
                if (str2 != null ? str2.equals(dVar.c()) : dVar.c() == null) {
                    String str3 = this.f33027c;
                    if (str3 != null ? str3.equals(dVar.d()) : dVar.d() == null) {
                        f fVar = this.f33028d;
                        if (fVar != null ? fVar.equals(dVar.b()) : dVar.b() == null) {
                            d.b bVar = this.f33029e;
                            if (bVar != null ? bVar.equals(dVar.e()) : dVar.e() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p060e6.d
    public String f() {
        return this.f33025a;
    }

    public int hashCode() {
        String str = this.f33025a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f33026b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f33027c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        f fVar = this.f33028d;
        int iHashCode4 = (iHashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        d.b bVar = this.f33029e;
        return iHashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f33025a + ", fid=" + this.f33026b + ", refreshToken=" + this.f33027c + ", authToken=" + this.f33028d + ", responseCode=" + this.f33029e + "}";
    }

    private a(String str, String str2, String str3, f fVar, d.b bVar) {
        this.f33025a = str;
        this.f33026b = str2;
        this.f33027c = str3;
        this.f33028d = fVar;
        this.f33029e = bVar;
    }
}
