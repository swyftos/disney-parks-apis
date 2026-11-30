package com.disney.wdpro.ma.orion.ui.review.flex.booking;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.adapter.helper.OrionYourPartyViewTypeProvider;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.plans.OrionPlanMapper;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewBookingViewTypeFactory_Factory implements tk0.e<OrionReviewBookingViewTypeFactory> {
    private final tk0.j<yn.l> facilityRepositoryProvider;
    private final tk0.j<OrionPlanMapper> orionPlanMapperProvider;
    private final tk0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final tk0.j<x> timeProvider;
    private final tk0.j<OrionYourPartyViewTypeProvider> yourPartyViewTypeProvider;

    private OrionReviewBookingViewTypeFactory_Factory(tk0.j<OrionYourPartyViewTypeProvider> jVar, tk0.j<yn.l> jVar2, tk0.j<OrionPlanMapper> jVar3, tk0.j<MAAssetTypeRendererFactory> jVar4, tk0.j<x> jVar5) {
        this.yourPartyViewTypeProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
        this.orionPlanMapperProvider = jVar3;
        this.rendererFactoryProvider = jVar4;
        this.timeProvider = jVar5;
    }

    public static OrionReviewBookingViewTypeFactory_Factory create(tk0.j<OrionYourPartyViewTypeProvider> jVar, tk0.j<yn.l> jVar2, tk0.j<OrionPlanMapper> jVar3, tk0.j<MAAssetTypeRendererFactory> jVar4, tk0.j<x> jVar5) {
        return new OrionReviewBookingViewTypeFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionReviewBookingViewTypeFactory newInstance(OrionYourPartyViewTypeProvider orionYourPartyViewTypeProvider, yn.l lVar, OrionPlanMapper orionPlanMapper, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, x xVar) {
        return new OrionReviewBookingViewTypeFactory(orionYourPartyViewTypeProvider, lVar, orionPlanMapper, mAAssetTypeRendererFactory, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionReviewBookingViewTypeFactory m827get() {
        return newInstance((OrionYourPartyViewTypeProvider) this.yourPartyViewTypeProvider.get(), (yn.l) this.facilityRepositoryProvider.get(), (OrionPlanMapper) this.orionPlanMapperProvider.get(), (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get(), (x) this.timeProvider.get());
    }
}
