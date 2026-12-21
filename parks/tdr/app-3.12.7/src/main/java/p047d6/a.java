package p047d6;

/* JADX INFO: compiled from: AutoValue_PersistedInstallationEntry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class a extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c.a f32794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f32795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f32796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f32797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f32798g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f32799h;

    /* JADX INFO: compiled from: AutoValue_PersistedInstallationEntry.java */
    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f32800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c.a f32801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f32802c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f32803d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f32804e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f32805f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f32806g;

        @Override // d6.d.a
        public d a() {
            String str = "";
            if (this.f32801b == null) {
                str = " registrationStatus";
            }
            if (this.f32804e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f32805f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new a(this.f32800a, this.f32801b, this.f32802c, this.f32803d, this.f32804e.longValue(), this.f32805f.longValue(), this.f32806g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // d6.d.a
        public d.a b(String str) {
            this.f32802c = str;
            return this;
        }

        @Override // d6.d.a
        public d.a c(long j10) {
            this.f32804e = Long.valueOf(j10);
            return this;
        }

        @Override // d6.d.a
        public d.a d(String str) {
            this.f32800a = str;
            return this;
        }

        @Override // d6.d.a
        public d.a e(String str) {
            this.f32806g = str;
            return this;
        }

        @Override // d6.d.a
        public d.a f(String str) {
            this.f32803d = str;
            return this;
        }

        @Override // d6.d.a
        public d.a g(c.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f32801b = aVar;
            return this;
        }

        @Override // d6.d.a
        public d.a h(long j10) {
            this.f32805f = Long.valueOf(j10);
            return this;
        }

        b() {
        }

        private b(d dVar) {
            this.f32800a = dVar.d();
            this.f32801b = dVar.g();
            this.f32802c = dVar.b();
            this.f32803d = dVar.f();
            this.f32804e = Long.valueOf(dVar.c());
            this.f32805f = Long.valueOf(dVar.h());
            this.f32806g = dVar.e();
        }
    }

    @Override // p047d6.d
    public String b() {
        return this.f32795d;
    }

    @Override // p047d6.d
    public long c() {
        return this.f32797f;
    }

    @Override // p047d6.d
    public String d() {
        return this.f32793b;
    }

    @Override // p047d6.d
    public String e() {
        return this.f32799h;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str4 = this.f32793b;
            if (str4 != null ? str4.equals(dVar.d()) : dVar.d() == null) {
                if (this.f32794c.equals(dVar.g()) && ((str = this.f32795d) != null ? str.equals(dVar.b()) : dVar.b() == null) && ((str2 = this.f32796e) != null ? str2.equals(dVar.f()) : dVar.f() == null) && this.f32797f == dVar.c() && this.f32798g == dVar.h() && ((str3 = this.f32799h) != null ? str3.equals(dVar.e()) : dVar.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p047d6.d
    public String f() {
        return this.f32796e;
    }

    @Override // p047d6.d
    public c.a g() {
        return this.f32794c;
    }

    @Override // p047d6.d
    public long h() {
        return this.f32798g;
    }

    public int hashCode() {
        String str = this.f32793b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f32794c.hashCode()) * 1000003;
        String str2 = this.f32795d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f32796e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j10 = this.f32797f;
        int i10 = (iHashCode3 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f32798g;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        String str4 = this.f32799h;
        return i11 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // p047d6.d
    public d.a n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f32793b + ", registrationStatus=" + this.f32794c + ", authToken=" + this.f32795d + ", refreshToken=" + this.f32796e + ", expiresInSecs=" + this.f32797f + ", tokenCreationEpochInSecs=" + this.f32798g + ", fisError=" + this.f32799h + "}";
    }

    private a(String str, c.a aVar, String str2, String str3, long j10, long j11, String str4) {
        this.f32793b = str;
        this.f32794c = aVar;
        this.f32795d = str2;
        this.f32796e = str3;
        this.f32797f = j10;
        this.f32798g = j11;
        this.f32799h = str4;
    }
}
