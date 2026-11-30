package me0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class b extends d implements e {
    private pe0.a b;

    public b(pe0.a aVar) {
        this.b = aVar;
    }

    @Override // me0.d, me0.e
    public pe0.a a() {
        return this.b.a() == null ? super.a() : this.b;
    }
}
