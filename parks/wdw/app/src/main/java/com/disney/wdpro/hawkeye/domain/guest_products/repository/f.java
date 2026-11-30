package com.disney.wdpro.hawkeye.domain.guest_products.repository;

import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class f implements jm0.e<e> {
    private final j<ku.a> apiClientProvider;

    private f(j<ku.a> jVar) {
        this.apiClientProvider = jVar;
    }

    public static f a(j<ku.a> jVar) {
        return new f(jVar);
    }

    public static e c(ku.a aVar) {
        return new e(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((ku.a) this.apiClientProvider.get());
    }
}
