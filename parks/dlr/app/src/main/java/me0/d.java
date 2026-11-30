package me0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class d implements e {
    protected d a;

    d() {
    }

    @Override // me0.e
    public pe0.a a() {
        d dVar = this.a;
        return dVar != null ? dVar.a() : new pe0.a("unknown", "unknown", "unknown", "unknown");
    }

    @Override // me0.e
    public String b() {
        d dVar = this.a;
        return dVar != null ? dVar.b() : "unknown";
    }

    @Override // me0.e
    public String c() {
        d dVar = this.a;
        return dVar != null ? dVar.c() : "unknown";
    }

    @Override // me0.e
    public String d() {
        d dVar = this.a;
        return dVar != null ? dVar.d() : "unknown";
    }

    public void e(d dVar) {
        this.a = dVar;
    }

    @Override // me0.e
    public String getLocale() {
        d dVar = this.a;
        return dVar != null ? dVar.getLocale() : "unknown";
    }

    @Override // me0.e
    public String getManufacturer() {
        d dVar = this.a;
        return dVar != null ? dVar.getManufacturer() : "unknown";
    }

    @Override // me0.e
    public String getModel() {
        d dVar = this.a;
        return dVar != null ? dVar.getModel() : "unknown";
    }
}
