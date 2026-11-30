package com.disney.wdpro.hawkeye.ui.hub.manage.media.simple;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements jm0.e<m> {
    private final jm0.j<hr.b<ks.b>> contentRepositoryProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<uy.a> deepLinkNavigatorProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.media.a> getProductsProvider;
    private final jm0.j<HawkeyeGuestProduct.b> mediaCategoryProvider;
    private final jm0.j<aw.j> simpleMediaAnalyticsHelperProvider;
    private final jm0.j<hr.b<lr.a>> simpleMediaConfigurationRepositoryProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> singleJobManagerProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> updateProductStateUseCaseProvider;
    private final jm0.j<hx.d> viewItemsMapperProvider;

    private q(jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, jm0.j<hx.d> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar3, jm0.j<com.disney.wdpro.hawkeye.domain.media.a> jVar4, jm0.j<HawkeyeGuestProduct.b> jVar5, jm0.j<com.disney.wdpro.analytics.o> jVar6, jm0.j<hr.b<ks.b>> jVar7, jm0.j<hr.b<lr.a>> jVar8, jm0.j<uy.a> jVar9, jm0.j<aw.j> jVar10) {
        this.singleJobManagerProvider = jVar;
        this.viewItemsMapperProvider = jVar2;
        this.updateProductStateUseCaseProvider = jVar3;
        this.getProductsProvider = jVar4;
        this.mediaCategoryProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.contentRepositoryProvider = jVar7;
        this.simpleMediaConfigurationRepositoryProvider = jVar8;
        this.deepLinkNavigatorProvider = jVar9;
        this.simpleMediaAnalyticsHelperProvider = jVar10;
    }

    public static q a(jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, jm0.j<hx.d> jVar2, jm0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar3, jm0.j<com.disney.wdpro.hawkeye.domain.media.a> jVar4, jm0.j<HawkeyeGuestProduct.b> jVar5, jm0.j<com.disney.wdpro.analytics.o> jVar6, jm0.j<hr.b<ks.b>> jVar7, jm0.j<hr.b<lr.a>> jVar8, jm0.j<uy.a> jVar9, jm0.j<aw.j> jVar10) {
        return new q(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static m c(com.disney.wdpro.hawkeye.ui.hub.manage.media.b bVar, hx.d dVar, com.disney.wdpro.hawkeye.domain.products.usecase.d dVar2, com.disney.wdpro.hawkeye.domain.media.a aVar, HawkeyeGuestProduct.b bVar2, com.disney.wdpro.analytics.o oVar, hr.b<ks.b> bVar3, hr.b<lr.a> bVar4, uy.a aVar2, aw.j jVar) {
        return new m(bVar, dVar, dVar2, aVar, bVar2, oVar, bVar3, bVar4, aVar2, jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((com.disney.wdpro.hawkeye.ui.hub.manage.media.b) this.singleJobManagerProvider.get(), (hx.d) this.viewItemsMapperProvider.get(), (com.disney.wdpro.hawkeye.domain.products.usecase.d) this.updateProductStateUseCaseProvider.get(), (com.disney.wdpro.hawkeye.domain.media.a) this.getProductsProvider.get(), (HawkeyeGuestProduct.b) this.mediaCategoryProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (hr.b) this.contentRepositoryProvider.get(), (hr.b) this.simpleMediaConfigurationRepositoryProvider.get(), (uy.a) this.deepLinkNavigatorProvider.get(), (aw.j) this.simpleMediaAnalyticsHelperProvider.get());
    }
}
