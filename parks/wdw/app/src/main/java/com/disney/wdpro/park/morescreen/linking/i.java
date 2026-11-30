package com.disney.wdpro.park.morescreen.linking;

import jm0.j;
import oo.z;

/* JADX INFO: loaded from: classes22.dex */
public final class i implements jm0.e<h> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<z> linkToAccountRepositoryProvider;

    private i(j<com.disney.wdpro.commons.utils.a> jVar, j<z> jVar2) {
        this.appVersionUtilsProvider = jVar;
        this.linkToAccountRepositoryProvider = jVar2;
    }

    public static i a(j<com.disney.wdpro.commons.utils.a> jVar, j<z> jVar2) {
        return new i(jVar, jVar2);
    }

    public static h c(com.disney.wdpro.commons.utils.a aVar, z zVar) {
        return new h(aVar, zVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (z) this.linkToAccountRepositoryProvider.get());
    }
}
