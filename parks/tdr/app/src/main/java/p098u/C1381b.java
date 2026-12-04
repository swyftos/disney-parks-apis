package p098u;

/* JADX INFO: renamed from: u.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CameraState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1381b extends AbstractC1396q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1396q.b f19982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC1396q.a f19983b;

    C1381b(AbstractC1396q.b bVar, AbstractC1396q.a aVar) {
        if (bVar == null) {
            throw new NullPointerException("Null type");
        }
        this.f19982a = bVar;
        this.f19983b = aVar;
    }

    @Override // p098u.AbstractC1396q
    public AbstractC1396q.a c() {
        return this.f19983b;
    }

    @Override // p098u.AbstractC1396q
    public AbstractC1396q.b d() {
        return this.f19982a;
    }

    public boolean equals(Object obj) {
        AbstractC1396q.a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1396q) {
            AbstractC1396q abstractC1396q = (AbstractC1396q) obj;
            if (this.f19982a.equals(abstractC1396q.d()) && ((aVar = this.f19983b) != null ? aVar.equals(abstractC1396q.c()) : abstractC1396q.c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f19982a.hashCode() ^ 1000003) * 1000003;
        AbstractC1396q.a aVar = this.f19983b;
        return (aVar == null ? 0 : aVar.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "CameraState{type=" + this.f19982a + ", error=" + this.f19983b + "}";
    }
}
