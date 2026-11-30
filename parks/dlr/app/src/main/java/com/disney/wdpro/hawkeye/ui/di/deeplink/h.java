package com.disney.wdpro.hawkeye.ui.di.deeplink;

import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class h implements tk0.e<hy.a> {
    private final g module;
    private final j<com.disney.wdpro.aligator.c> navigatorProvider;

    private h(g gVar, j<com.disney.wdpro.aligator.c> jVar) {
        this.module = gVar;
        this.navigatorProvider = jVar;
    }

    public static h a(g gVar, j<com.disney.wdpro.aligator.c> jVar) {
        return new h(gVar, jVar);
    }

    public static hy.a c(g gVar, com.disney.wdpro.aligator.c cVar) {
        return (hy.a) i.e(gVar.a(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hy.a get() {
        return c(this.module, (com.disney.wdpro.aligator.c) this.navigatorProvider.get());
    }
}
