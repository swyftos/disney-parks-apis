package K5;

/* JADX INFO: compiled from: AutoValue_StaticSessionData_AppData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class x extends C.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final F5.e f4890f;

    x(String str, String str2, String str3, String str4, int i10, F5.e eVar) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.f4885a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f4886b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.f4887c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.f4888d = str4;
        this.f4889e = i10;
        if (eVar == null) {
            throw new NullPointerException("Null developmentPlatformProvider");
        }
        this.f4890f = eVar;
    }

    @Override // K5.C.a
    public String a() {
        return this.f4885a;
    }

    @Override // K5.C.a
    public int c() {
        return this.f4889e;
    }

    @Override // K5.C.a
    public F5.e d() {
        return this.f4890f;
    }

    @Override // K5.C.a
    public String e() {
        return this.f4888d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C.a) {
            C.a aVar = (C.a) obj;
            if (this.f4885a.equals(aVar.a()) && this.f4886b.equals(aVar.f()) && this.f4887c.equals(aVar.g()) && this.f4888d.equals(aVar.e()) && this.f4889e == aVar.c() && this.f4890f.equals(aVar.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // K5.C.a
    public String f() {
        return this.f4886b;
    }

    @Override // K5.C.a
    public String g() {
        return this.f4887c;
    }

    public int hashCode() {
        return this.f4890f.hashCode() ^ ((((((((((this.f4885a.hashCode() ^ 1000003) * 1000003) ^ this.f4886b.hashCode()) * 1000003) ^ this.f4887c.hashCode()) * 1000003) ^ this.f4888d.hashCode()) * 1000003) ^ this.f4889e) * 1000003);
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.f4885a + ", versionCode=" + this.f4886b + ", versionName=" + this.f4887c + ", installUuid=" + this.f4888d + ", deliveryMechanism=" + this.f4889e + ", developmentPlatformProvider=" + this.f4890f + "}";
    }
}
