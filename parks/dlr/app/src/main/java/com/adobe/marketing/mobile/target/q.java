package com.adobe.marketing.mobile.target;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class q implements td.b {
    private final t a;

    q(t tVar) {
        this.a = tVar;
    }

    @Override // pd.q
    public void a(pd.m<pd.h> mVar, pd.p pVar) {
        ld.t.a("Target", "TargetPreviewButtonEventListener", "onError - Failed to display Target preview button", new Object[0]);
    }

    @Override // td.b
    public void b(pd.m<pd.h> mVar) {
        ld.t.a("Target", "TargetPreviewButtonEventListener", "Target preview button was clicked", new Object[0]);
        this.a.e();
    }

    @Override // pd.q
    public void d(pd.m<pd.h> mVar) {
        ld.t.a("Target", "TargetPreviewButtonEventListener", "Target preview button was dismissed", new Object[0]);
    }

    @Override // pd.q
    public void f(pd.m<pd.h> mVar) {
        ld.t.a("Target", "TargetPreviewButtonEventListener", "Target preview button was shown", new Object[0]);
    }

    @Override // pd.q
    public void g(pd.m<pd.h> mVar) {
    }

    @Override // td.b
    public void h(pd.m<pd.h> mVar) {
    }
}
