package b4;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9988m;

    public g(p pVar) {
        super(pVar);
        if (pVar instanceof l) {
            this.f9980e = f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f9980e = f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // b4.f
    public void d(int i6) {
        if (this.f9985j) {
            return;
        }
        this.f9985j = true;
        this.f9982g = i6;
        for (d dVar : this.f9986k) {
            dVar.a(dVar);
        }
    }
}
