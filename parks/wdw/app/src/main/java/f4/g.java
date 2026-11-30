package f4;

/* JADX INFO: loaded from: classes.dex */
class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11223m;

    public g(p pVar) {
        super(pVar);
        if (pVar instanceof l) {
            this.f11215e = f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f11215e = f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // f4.f
    public void d(int i6) {
        if (this.f11220j) {
            return;
        }
        this.f11220j = true;
        this.f11217g = i6;
        for (d dVar : this.f11221k) {
            dVar.a(dVar);
        }
    }
}
