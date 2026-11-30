package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class s implements tk0.e<r> {
    private final tk0.j<ho.b> ctaProvider;

    private s(tk0.j<ho.b> jVar) {
        this.ctaProvider = jVar;
    }

    public static s a(tk0.j<ho.b> jVar) {
        return new s(jVar);
    }

    public static r c(ho.b bVar) {
        return new r(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((ho.b) this.ctaProvider.get());
    }
}
