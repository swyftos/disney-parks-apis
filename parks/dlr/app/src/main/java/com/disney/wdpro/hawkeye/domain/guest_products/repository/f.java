package com.disney.wdpro.hawkeye.domain.guest_products.repository;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class f implements tk0.e<e> {
    private final j<xt.a> apiClientProvider;

    private f(j<xt.a> jVar) {
        this.apiClientProvider = jVar;
    }

    public static f a(j<xt.a> jVar) {
        return new f(jVar);
    }

    public static e c(xt.a aVar) {
        return new e(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((xt.a) this.apiClientProvider.get());
    }
}
