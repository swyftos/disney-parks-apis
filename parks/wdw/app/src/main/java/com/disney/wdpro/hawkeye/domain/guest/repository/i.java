package com.disney.wdpro.hawkeye.domain.guest.repository;

/* JADX INFO: loaded from: classes33.dex */
public final class i implements jm0.e<h> {
    private final jm0.j<ku.a> apiClientProvider;

    private i(jm0.j<ku.a> jVar) {
        this.apiClientProvider = jVar;
    }

    public static i a(jm0.j<ku.a> jVar) {
        return new i(jVar);
    }

    public static h c(ku.a aVar) {
        return new h(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((ku.a) this.apiClientProvider.get());
    }
}
