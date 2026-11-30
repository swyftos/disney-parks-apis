package com.disney.wdpro.hawkeye.ui.di.deeplink;

import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class h implements jm0.e<uy.a> {
    private final g module;
    private final j<com.disney.wdpro.aligator.c> navigatorProvider;

    private h(g gVar, j<com.disney.wdpro.aligator.c> jVar) {
        this.module = gVar;
        this.navigatorProvider = jVar;
    }

    public static h a(g gVar, j<com.disney.wdpro.aligator.c> jVar) {
        return new h(gVar, jVar);
    }

    public static uy.a c(g gVar, com.disney.wdpro.aligator.c cVar) {
        return (uy.a) i.e(gVar.a(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public uy.a get() {
        return c(this.module, (com.disney.wdpro.aligator.c) this.navigatorProvider.get());
    }
}
