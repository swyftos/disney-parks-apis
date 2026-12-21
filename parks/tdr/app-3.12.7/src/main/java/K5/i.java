package K5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application_Organization.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class i extends A.e.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4769a;

    @Override // K5.A.e.a.b
    public String a() {
        return this.f4769a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.a.b) {
            return this.f4769a.equals(((A.e.a.b) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f4769a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Organization{clsId=" + this.f4769a + "}";
    }
}
