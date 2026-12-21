package K5;

/* JADX INFO: compiled from: AutoValue_StaticSessionData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class w extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C.a f4882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C.c f4883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C.b f4884c;

    w(C.a aVar, C.c cVar, C.b bVar) {
        if (aVar == null) {
            throw new NullPointerException("Null appData");
        }
        this.f4882a = aVar;
        if (cVar == null) {
            throw new NullPointerException("Null osData");
        }
        this.f4883b = cVar;
        if (bVar == null) {
            throw new NullPointerException("Null deviceData");
        }
        this.f4884c = bVar;
    }

    @Override // K5.C
    public C.a a() {
        return this.f4882a;
    }

    @Override // K5.C
    public C.b c() {
        return this.f4884c;
    }

    @Override // K5.C
    public C.c d() {
        return this.f4883b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C) {
            C c10 = (C) obj;
            if (this.f4882a.equals(c10.a()) && this.f4883b.equals(c10.d()) && this.f4884c.equals(c10.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f4884c.hashCode() ^ ((((this.f4882a.hashCode() ^ 1000003) * 1000003) ^ this.f4883b.hashCode()) * 1000003);
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.f4882a + ", osData=" + this.f4883b + ", deviceData=" + this.f4884c + "}";
    }
}
