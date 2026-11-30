package com.disney.wdpro.ma.orion.ui.review.purchase.individual.adapter;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.adapter.helper.OrionYourPartyViewTypeProvider;
import com.disney.wdpro.ma.orion.ui.review.common.OrionGuestModelToMAPartyGuestModelMapper;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.plans.OrionPlanMapper;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionViewTypeFactory_Factory implements tk0.e<OrionReviewSelectionViewTypeFactory> {
    private final j<l> facilityRepositoryProvider;
    private final j<OrionGuestModelToMAPartyGuestModelMapper> guestsMapperProvider;
    private final j<OrionPlanMapper> orionPlanMapperProvider;
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<x> timeProvider;
    private final j<OrionYourPartyViewTypeProvider> yourPartyViewTypeProvider;

    private OrionReviewSelectionViewTypeFactory_Factory(j<l> jVar, j<x> jVar2, j<OrionPlanMapper> jVar3, j<MAAssetTypeRendererFactory> jVar4, j<OrionYourPartyViewTypeProvider> jVar5, j<OrionGuestModelToMAPartyGuestModelMapper> jVar6) {
        this.facilityRepositoryProvider = jVar;
        this.timeProvider = jVar2;
        this.orionPlanMapperProvider = jVar3;
        this.rendererFactoryProvider = jVar4;
        this.yourPartyViewTypeProvider = jVar5;
        this.guestsMapperProvider = jVar6;
    }

    public static OrionReviewSelectionViewTypeFactory_Factory create(j<l> jVar, j<x> jVar2, j<OrionPlanMapper> jVar3, j<MAAssetTypeRendererFactory> jVar4, j<OrionYourPartyViewTypeProvider> jVar5, j<OrionGuestModelToMAPartyGuestModelMapper> jVar6) {
        return new OrionReviewSelectionViewTypeFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrionReviewSelectionViewTypeFactory newInstance(l lVar, x xVar, OrionPlanMapper orionPlanMapper, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, OrionYourPartyViewTypeProvider orionYourPartyViewTypeProvider, OrionGuestModelToMAPartyGuestModelMapper orionGuestModelToMAPartyGuestModelMapper) {
        return new OrionReviewSelectionViewTypeFactory(lVar, xVar, orionPlanMapper, mAAssetTypeRendererFactory, orionYourPartyViewTypeProvider, orionGuestModelToMAPartyGuestModelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionReviewSelectionViewTypeFactory m892get() {
        return newInstance((l) this.facilityRepositoryProvider.get(), (x) this.timeProvider.get(), (OrionPlanMapper) this.orionPlanMapperProvider.get(), (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get(), (OrionYourPartyViewTypeProvider) this.yourPartyViewTypeProvider.get(), (OrionGuestModelToMAPartyGuestModelMapper) this.guestsMapperProvider.get());
    }
}
