package Y;

/* JADX INFO: compiled from: DimensionDependency.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5209m;

    public g(p pVar) {
        super(pVar);
        if (pVar instanceof l) {
            this.f5192e = f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f5192e = f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // Y.f
    public void d(int i5) {
        if (this.f5197j) {
            return;
        }
        this.f5197j = true;
        this.f5194g = i5;
        for (d dVar : this.f5198k) {
            dVar.a(dVar);
        }
    }
}
