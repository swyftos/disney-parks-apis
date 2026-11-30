package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements jm0.e<r> {
    private final jm0.j<wo.b> ctaProvider;

    private s(jm0.j<wo.b> jVar) {
        this.ctaProvider = jVar;
    }

    public static s a(jm0.j<wo.b> jVar) {
        return new s(jVar);
    }

    public static r c(wo.b bVar) {
        return new r(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((wo.b) this.ctaProvider.get());
    }
}
