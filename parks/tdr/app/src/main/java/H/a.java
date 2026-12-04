package H;

/* JADX INFO: compiled from: AutoValue_DualOutConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I.f f1117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I.f f1118b;

    a(I.f fVar, I.f fVar2) {
        if (fVar == null) {
            throw new NullPointerException("Null primaryOutConfig");
        }
        this.f1117a = fVar;
        if (fVar2 == null) {
            throw new NullPointerException("Null secondaryOutConfig");
        }
        this.f1118b = fVar2;
    }

    @Override // H.d
    public I.f a() {
        return this.f1117a;
    }

    @Override // H.d
    public I.f b() {
        return this.f1118b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f1117a.equals(dVar.a()) && this.f1118b.equals(dVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f1118b.hashCode() ^ ((this.f1117a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "DualOutConfig{primaryOutConfig=" + this.f1117a + ", secondaryOutConfig=" + this.f1118b + "}";
    }
}
