package f4;

/* JADX INFO: loaded from: classes.dex */
class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11461m;

    public g(p pVar) {
        super(pVar);
        if (pVar instanceof l) {
            this.f11453e = f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f11453e = f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // f4.f
    public void d(int i6) {
        if (this.f11458j) {
            return;
        }
        this.f11458j = true;
        this.f11455g = i6;
        for (d dVar : this.f11459k) {
            dVar.a(dVar);
        }
    }
}
