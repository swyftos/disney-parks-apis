package com.disney.wdpro.park.morescreen.linking;

import tk0.j;
import yn.y;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class i implements tk0.e<h> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<y> linkToAccountRepositoryProvider;

    private i(j<com.disney.wdpro.commons.utils.a> jVar, j<y> jVar2) {
        this.appVersionUtilsProvider = jVar;
        this.linkToAccountRepositoryProvider = jVar2;
    }

    public static i a(j<com.disney.wdpro.commons.utils.a> jVar, j<y> jVar2) {
        return new i(jVar, jVar2);
    }

    public static h c(com.disney.wdpro.commons.utils.a aVar, y yVar) {
        return new h(aVar, yVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (y) this.linkToAccountRepositoryProvider.get());
    }
}
