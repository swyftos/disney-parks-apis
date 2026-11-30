package uf0;

/* JADX INFO: loaded from: classes3.dex */
class d implements e {
    protected d a;

    d() {
    }

    @Override // uf0.e
    public xf0.a a() {
        d dVar = this.a;
        return dVar != null ? dVar.a() : new xf0.a("unknown", "unknown", "unknown", "unknown");
    }

    @Override // uf0.e
    public String b() {
        d dVar = this.a;
        return dVar != null ? dVar.b() : "unknown";
    }

    @Override // uf0.e
    public String c() {
        d dVar = this.a;
        return dVar != null ? dVar.c() : "unknown";
    }

    @Override // uf0.e
    public String d() {
        d dVar = this.a;
        return dVar != null ? dVar.d() : "unknown";
    }

    public void e(d dVar) {
        this.a = dVar;
    }

    @Override // uf0.e
    public String getLocale() {
        d dVar = this.a;
        return dVar != null ? dVar.getLocale() : "unknown";
    }

    @Override // uf0.e
    public String getManufacturer() {
        d dVar = this.a;
        return dVar != null ? dVar.getManufacturer() : "unknown";
    }

    @Override // uf0.e
    public String getModel() {
        d dVar = this.a;
        return dVar != null ? dVar.getModel() : "unknown";
    }
}
