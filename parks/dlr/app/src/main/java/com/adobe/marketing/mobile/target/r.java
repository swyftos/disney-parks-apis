package com.adobe.marketing.mobile.target;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class r implements vd.e {
    private final t a;

    r(t tVar) {
        this.a = tVar;
    }

    @Override // pd.q
    public void a(pd.m<pd.j> mVar, pd.p pVar) {
        ld.t.a("Target", "TargetPreviewFullscreenDelegate", "onError - Failed to display Target preview selection screen.", new Object[0]);
    }

    @Override // vd.e
    public boolean c(pd.m<pd.j> mVar, String str) {
        ld.t.a("Target", "TargetPreviewFullscreenDelegate", String.format("Target preview override url received: %s", str), new Object[0]);
        this.a.i(mVar, str);
        return true;
    }

    @Override // pd.q
    public void d(pd.m<pd.j> mVar) {
        ld.t.a("Target", "TargetPreviewFullscreenDelegate", "Target preview selection screen was dismissed", new Object[0]);
    }

    @Override // vd.e
    public void e(pd.m<pd.j> mVar) {
    }

    @Override // pd.q
    public void f(pd.m<pd.j> mVar) {
        ld.t.a("Target", "TargetPreviewFullscreenDelegate", "Target preview selection screen was displayed", new Object[0]);
    }

    @Override // pd.q
    public void g(pd.m<pd.j> mVar) {
    }
}
