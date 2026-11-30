package com.disney.wdpro.hawkeye.domain.guest.repository;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class i implements tk0.e<h> {
    private final tk0.j<xt.a> apiClientProvider;

    private i(tk0.j<xt.a> jVar) {
        this.apiClientProvider = jVar;
    }

    public static i a(tk0.j<xt.a> jVar) {
        return new i(jVar);
    }

    public static h c(xt.a aVar) {
        return new h(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((xt.a) this.apiClientProvider.get());
    }
}
