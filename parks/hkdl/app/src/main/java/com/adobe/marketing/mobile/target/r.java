package com.adobe.marketing.mobile.target;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class r implements od.e {
    private final t a;

    r(t tVar) {
        this.a = tVar;
    }

    @Override // id.q
    public void a(id.m<id.j> mVar) {
        ed.t.a("Target", "TargetPreviewFullscreenDelegate", "Target preview selection screen was dismissed", new Object[0]);
    }

    @Override // id.q
    public void b(id.m<id.j> mVar) {
    }

    @Override // od.e
    public boolean c(id.m<id.j> mVar, String str) {
        ed.t.a("Target", "TargetPreviewFullscreenDelegate", String.format("Target preview override url received: %s", str), new Object[0]);
        this.a.i(mVar, str);
        return true;
    }

    @Override // id.q
    public void d(id.m<id.j> mVar) {
        ed.t.a("Target", "TargetPreviewFullscreenDelegate", "Target preview selection screen was displayed", new Object[0]);
    }

    @Override // id.q
    public void f(id.m<id.j> mVar, id.p pVar) {
        ed.t.a("Target", "TargetPreviewFullscreenDelegate", "onError - Failed to display Target preview selection screen.", new Object[0]);
    }

    @Override // od.e
    public void g(id.m<id.j> mVar) {
    }
}
