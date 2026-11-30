package uf0;

/* JADX INFO: loaded from: classes3.dex */
class b extends d implements e {
    private xf0.a b;

    public b(xf0.a aVar) {
        this.b = aVar;
    }

    @Override // uf0.d, uf0.e
    public xf0.a a() {
        return this.b.a() == null ? super.a() : this.b;
    }
}
