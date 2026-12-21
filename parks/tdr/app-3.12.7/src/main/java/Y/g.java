package Y;

/* JADX INFO: compiled from: DimensionDependency.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f13504m;

    public g(p pVar) {
        super(pVar);
        if (pVar instanceof l) {
            this.f13487e = f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f13487e = f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // Y.f
    public void d(int i10) {
        if (this.f13492j) {
            return;
        }
        this.f13492j = true;
        this.f13489g = i10;
        for (d dVar : this.f13493k) {
            dVar.a(dVar);
        }
    }
}
