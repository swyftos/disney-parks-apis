package com.disney.wdpro.ma.orion.ui.review.flex.booking;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.adapter.helper.OrionYourPartyViewTypeProvider;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.plans.OrionPlanMapper;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionReviewBookingViewTypeFactory_Factory implements jm0.e<OrionReviewBookingViewTypeFactory> {
    private final jm0.j<oo.m> facilityRepositoryProvider;
    private final jm0.j<OrionPlanMapper> orionPlanMapperProvider;
    private final jm0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<OrionYourPartyViewTypeProvider> yourPartyViewTypeProvider;

    private OrionReviewBookingViewTypeFactory_Factory(jm0.j<OrionYourPartyViewTypeProvider> jVar, jm0.j<oo.m> jVar2, jm0.j<OrionPlanMapper> jVar3, jm0.j<MAAssetTypeRendererFactory> jVar4, jm0.j<x> jVar5) {
        this.yourPartyViewTypeProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
        this.orionPlanMapperProvider = jVar3;
        this.rendererFactoryProvider = jVar4;
        this.timeProvider = jVar5;
    }

    public static OrionReviewBookingViewTypeFactory_Factory create(jm0.j<OrionYourPartyViewTypeProvider> jVar, jm0.j<oo.m> jVar2, jm0.j<OrionPlanMapper> jVar3, jm0.j<MAAssetTypeRendererFactory> jVar4, jm0.j<x> jVar5) {
        return new OrionReviewBookingViewTypeFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionReviewBookingViewTypeFactory newInstance(OrionYourPartyViewTypeProvider orionYourPartyViewTypeProvider, oo.m mVar, OrionPlanMapper orionPlanMapper, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, x xVar) {
        return new OrionReviewBookingViewTypeFactory(orionYourPartyViewTypeProvider, mVar, orionPlanMapper, mAAssetTypeRendererFactory, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionReviewBookingViewTypeFactory m827get() {
        return newInstance((OrionYourPartyViewTypeProvider) this.yourPartyViewTypeProvider.get(), (oo.m) this.facilityRepositoryProvider.get(), (OrionPlanMapper) this.orionPlanMapperProvider.get(), (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get(), (x) this.timeProvider.get());
    }
}
