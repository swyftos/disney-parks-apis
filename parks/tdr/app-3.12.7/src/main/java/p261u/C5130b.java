package p261u;

/* JADX INFO: renamed from: u.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CameraState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5130b extends AbstractC5145q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC5145q.b f54663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC5145q.a f54664b;

    C5130b(AbstractC5145q.b bVar, AbstractC5145q.a aVar) {
        if (bVar == null) {
            throw new NullPointerException("Null type");
        }
        this.f54663a = bVar;
        this.f54664b = aVar;
    }

    @Override // p261u.AbstractC5145q
    public AbstractC5145q.a c() {
        return this.f54664b;
    }

    @Override // p261u.AbstractC5145q
    public AbstractC5145q.b d() {
        return this.f54663a;
    }

    public boolean equals(Object obj) {
        AbstractC5145q.a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5145q) {
            AbstractC5145q abstractC5145q = (AbstractC5145q) obj;
            if (this.f54663a.equals(abstractC5145q.d()) && ((aVar = this.f54664b) != null ? aVar.equals(abstractC5145q.c()) : abstractC5145q.c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f54663a.hashCode() ^ 1000003) * 1000003;
        AbstractC5145q.a aVar = this.f54664b;
        return (aVar == null ? 0 : aVar.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "CameraState{type=" + this.f54663a + ", error=" + this.f54664b + "}";
    }
}
