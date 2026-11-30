package com.disney.wdpro.hawkeye.ui.hub.manage.media.pin;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements jm0.e<k> {
    private final jm0.j<ex.a> analyticsHelperProvider;
    private final jm0.j<hr.b<is.a>> contentRepositoryProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.pin.usecase.a> saveNewPinProvider;

    private l(jm0.j<hr.b<is.a>> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.pin.usecase.a> jVar2, jm0.j<ex.a> jVar3) {
        this.contentRepositoryProvider = jVar;
        this.saveNewPinProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static l a(jm0.j<hr.b<is.a>> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.pin.usecase.a> jVar2, jm0.j<ex.a> jVar3) {
        return new l(jVar, jVar2, jVar3);
    }

    public static k c(hr.b<is.a> bVar, com.disney.wdpro.hawkeye.domain.pin.usecase.a aVar, ex.a aVar2) {
        return new k(bVar, aVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((hr.b) this.contentRepositoryProvider.get(), (com.disney.wdpro.hawkeye.domain.pin.usecase.a) this.saveNewPinProvider.get(), (ex.a) this.analyticsHelperProvider.get());
    }
}
