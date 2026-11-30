package com.disney.wdpro.hawkeye.ui.hub.manage.media.simple;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class q implements tk0.e<m> {
    private final tk0.j<tq.b<wr.b>> contentRepositoryProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<hy.a> deepLinkNavigatorProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.a> getProductsProvider;
    private final tk0.j<HawkeyeGuestProduct.b> mediaCategoryProvider;
    private final tk0.j<nv.j> simpleMediaAnalyticsHelperProvider;
    private final tk0.j<tq.b<xq.a>> simpleMediaConfigurationRepositoryProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> singleJobManagerProvider;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> updateProductStateUseCaseProvider;
    private final tk0.j<uw.d> viewItemsMapperProvider;

    private q(tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, tk0.j<uw.d> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar3, tk0.j<com.disney.wdpro.hawkeye.domain.media.a> jVar4, tk0.j<HawkeyeGuestProduct.b> jVar5, tk0.j<com.disney.wdpro.analytics.o> jVar6, tk0.j<tq.b<wr.b>> jVar7, tk0.j<tq.b<xq.a>> jVar8, tk0.j<hy.a> jVar9, tk0.j<nv.j> jVar10) {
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

    public static q a(tk0.j<com.disney.wdpro.hawkeye.ui.hub.manage.media.b> jVar, tk0.j<uw.d> jVar2, tk0.j<com.disney.wdpro.hawkeye.domain.products.usecase.d> jVar3, tk0.j<com.disney.wdpro.hawkeye.domain.media.a> jVar4, tk0.j<HawkeyeGuestProduct.b> jVar5, tk0.j<com.disney.wdpro.analytics.o> jVar6, tk0.j<tq.b<wr.b>> jVar7, tk0.j<tq.b<xq.a>> jVar8, tk0.j<hy.a> jVar9, tk0.j<nv.j> jVar10) {
        return new q(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static m c(com.disney.wdpro.hawkeye.ui.hub.manage.media.b bVar, uw.d dVar, com.disney.wdpro.hawkeye.domain.products.usecase.d dVar2, com.disney.wdpro.hawkeye.domain.media.a aVar, HawkeyeGuestProduct.b bVar2, com.disney.wdpro.analytics.o oVar, tq.b<wr.b> bVar3, tq.b<xq.a> bVar4, hy.a aVar2, nv.j jVar) {
        return new m(bVar, dVar, dVar2, aVar, bVar2, oVar, bVar3, bVar4, aVar2, jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((com.disney.wdpro.hawkeye.ui.hub.manage.media.b) this.singleJobManagerProvider.get(), (uw.d) this.viewItemsMapperProvider.get(), (com.disney.wdpro.hawkeye.domain.products.usecase.d) this.updateProductStateUseCaseProvider.get(), (com.disney.wdpro.hawkeye.domain.media.a) this.getProductsProvider.get(), (HawkeyeGuestProduct.b) this.mediaCategoryProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (tq.b) this.contentRepositoryProvider.get(), (tq.b) this.simpleMediaConfigurationRepositoryProvider.get(), (hy.a) this.deepLinkNavigatorProvider.get(), (nv.j) this.simpleMediaAnalyticsHelperProvider.get());
    }
}
