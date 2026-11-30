package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.adapter.helper.OrionYourPartyViewTypeProvider;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.plans.OrionPlanMapper;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexModsReviewDetailsViewTypeFactory_Factory implements jm0.e<OrionFlexModsReviewDetailsViewTypeFactory> {
    private final jm0.j<OrionPlanMapper> orionPlanMapperProvider;
    private final jm0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<OrionYourPartyViewTypeProvider> yourPartyViewTypeProvider;

    private OrionFlexModsReviewDetailsViewTypeFactory_Factory(jm0.j<OrionYourPartyViewTypeProvider> jVar, jm0.j<OrionPlanMapper> jVar2, jm0.j<MAAssetTypeRendererFactory> jVar3, jm0.j<x> jVar4) {
        this.yourPartyViewTypeProvider = jVar;
        this.orionPlanMapperProvider = jVar2;
        this.rendererFactoryProvider = jVar3;
        this.timeProvider = jVar4;
    }

    public static OrionFlexModsReviewDetailsViewTypeFactory_Factory create(jm0.j<OrionYourPartyViewTypeProvider> jVar, jm0.j<OrionPlanMapper> jVar2, jm0.j<MAAssetTypeRendererFactory> jVar3, jm0.j<x> jVar4) {
        return new OrionFlexModsReviewDetailsViewTypeFactory_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionFlexModsReviewDetailsViewTypeFactory newInstance(OrionYourPartyViewTypeProvider orionYourPartyViewTypeProvider, OrionPlanMapper orionPlanMapper, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, x xVar) {
        return new OrionFlexModsReviewDetailsViewTypeFactory(orionYourPartyViewTypeProvider, orionPlanMapper, mAAssetTypeRendererFactory, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsReviewDetailsViewTypeFactory m374get() {
        return newInstance((OrionYourPartyViewTypeProvider) this.yourPartyViewTypeProvider.get(), (OrionPlanMapper) this.orionPlanMapperProvider.get(), (MAAssetTypeRendererFactory) this.rendererFactoryProvider.get(), (x) this.timeProvider.get());
    }
}
