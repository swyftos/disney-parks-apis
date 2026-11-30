package com.disney.wdpro.hawkeye.ui.hub.manage.media.pin;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class l implements tk0.e<k> {
    private final tk0.j<rw.a> analyticsHelperProvider;
    private final tk0.j<tq.b<ur.a>> contentRepositoryProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.pin.usecase.a> saveNewPinProvider;

    private l(tk0.j<tq.b<ur.a>> jVar, tk0.j<com.disney.wdpro.hawkeye.domain.pin.usecase.a> jVar2, tk0.j<rw.a> jVar3) {
        this.contentRepositoryProvider = jVar;
        this.saveNewPinProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static l a(tk0.j<tq.b<ur.a>> jVar, tk0.j<com.disney.wdpro.hawkeye.domain.pin.usecase.a> jVar2, tk0.j<rw.a> jVar3) {
        return new l(jVar, jVar2, jVar3);
    }

    public static k c(tq.b<ur.a> bVar, com.disney.wdpro.hawkeye.domain.pin.usecase.a aVar, rw.a aVar2) {
        return new k(bVar, aVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((tq.b) this.contentRepositoryProvider.get(), (com.disney.wdpro.hawkeye.domain.pin.usecase.a) this.saveNewPinProvider.get(), (rw.a) this.analyticsHelperProvider.get());
    }
}
