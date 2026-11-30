package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements tk0.e<c> {
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<tq.b<List<nr.b>>> themeContentRepositoryProvider;

    private d(tk0.j<tq.b<List<nr.b>>> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2) {
        this.themeContentRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static d a(tk0.j<tq.b<List<nr.b>>> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2) {
        return new d(jVar, jVar2);
    }

    public static c c(tq.b<List<nr.b>> bVar, com.disney.wdpro.analytics.o oVar) {
        return new c(bVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((tq.b) this.themeContentRepositoryProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
