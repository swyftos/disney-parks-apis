package H;

/* JADX INFO: compiled from: AutoValue_DualOutConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I.f f2394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I.f f2395b;

    a(I.f fVar, I.f fVar2) {
        if (fVar == null) {
            throw new NullPointerException("Null primaryOutConfig");
        }
        this.f2394a = fVar;
        if (fVar2 == null) {
            throw new NullPointerException("Null secondaryOutConfig");
        }
        this.f2395b = fVar2;
    }

    @Override // H.d
    public I.f a() {
        return this.f2394a;
    }

    @Override // H.d
    public I.f b() {
        return this.f2395b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f2394a.equals(dVar.a()) && this.f2395b.equals(dVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f2395b.hashCode() ^ ((this.f2394a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "DualOutConfig{primaryOutConfig=" + this.f2394a + ", secondaryOutConfig=" + this.f2395b + "}";
    }
}
