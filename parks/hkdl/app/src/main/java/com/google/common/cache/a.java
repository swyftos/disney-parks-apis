package com.google.common.cache;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class a implements b {
    private final n a = o.a();
    private final n b = o.a();
    private final n c = o.a();
    private final n d = o.a();
    private final n e = o.a();
    private final n f = o.a();

    private static long h(long j) {
        if (j >= 0) {
            return j;
        }
        return Long.MAX_VALUE;
    }

    @Override // com.google.common.cache.b
    public void a(int i) {
        this.a.add(i);
    }

    @Override // com.google.common.cache.b
    public void b() {
        this.f.a();
    }

    @Override // com.google.common.cache.b
    public void c(long j) {
        this.c.a();
        this.e.add(j);
    }

    @Override // com.google.common.cache.b
    public void d(int i) {
        this.b.add(i);
    }

    @Override // com.google.common.cache.b
    public void e(long j) {
        this.d.a();
        this.e.add(j);
    }

    @Override // com.google.common.cache.b
    public h f() {
        return new h(h(this.a.sum()), h(this.b.sum()), h(this.c.sum()), h(this.d.sum()), h(this.e.sum()), h(this.f.sum()));
    }

    public void g(b bVar) {
        h hVarF = bVar.f();
        this.a.add(hVarF.b());
        this.b.add(hVarF.e());
        this.c.add(hVarF.d());
        this.d.add(hVarF.c());
        this.e.add(hVarF.f());
        this.f.add(hVarF.a());
    }
}
