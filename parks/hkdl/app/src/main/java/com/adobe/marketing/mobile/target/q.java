package com.adobe.marketing.mobile.target;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class q implements md.b {
    private final t a;

    q(t tVar) {
        this.a = tVar;
    }

    @Override // id.q
    public void a(id.m<id.h> mVar) {
        ed.t.a("Target", "TargetPreviewButtonEventListener", "Target preview button was dismissed", new Object[0]);
    }

    @Override // id.q
    public void b(id.m<id.h> mVar) {
    }

    @Override // id.q
    public void d(id.m<id.h> mVar) {
        ed.t.a("Target", "TargetPreviewButtonEventListener", "Target preview button was shown", new Object[0]);
    }

    @Override // md.b
    public void e(id.m<id.h> mVar) {
    }

    @Override // id.q
    public void f(id.m<id.h> mVar, id.p pVar) {
        ed.t.a("Target", "TargetPreviewButtonEventListener", "onError - Failed to display Target preview button", new Object[0]);
    }

    @Override // md.b
    public void h(id.m<id.h> mVar) {
        ed.t.a("Target", "TargetPreviewButtonEventListener", "Target preview button was clicked", new Object[0]);
        this.a.e();
    }
}
