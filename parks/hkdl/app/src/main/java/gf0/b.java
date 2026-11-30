package gf0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
class b extends d implements e {
    private jf0.a b;

    public b(jf0.a aVar) {
        this.b = aVar;
    }

    @Override // gf0.d, gf0.e
    public jf0.a a() {
        return this.b.a() == null ? super.a() : this.b;
    }
}
