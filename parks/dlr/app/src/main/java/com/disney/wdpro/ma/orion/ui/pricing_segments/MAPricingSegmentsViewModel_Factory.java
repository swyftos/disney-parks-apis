package com.disney.wdpro.ma.orion.ui.pricing_segments;

import com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments.OrionPricingSegmentsScreenContentRepository;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionFinishChangePartyActivityHelper;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.MAPricingSegmentsViewTypesFactory;
import com.disney.wdpro.ma.orion.ui.pricing_segments.navigation.MAPricingSegmentsNavOutputs;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MAPricingSegmentsViewModel_Factory implements e<MAPricingSegmentsViewModel> {
    private final j<OrionPricingSegmentsScreenContentRepository> contentRepositoryProvider;
    private final j<OrionFinishChangePartyActivityHelper> finishChangePartyActivityHelperProvider;
    private final j<MAPricingSegmentsNavOutputs> navOutputsProvider;
    private final j<MAPricingSegmentsViewTypesFactory> viewTypeFactoryProvider;

    private MAPricingSegmentsViewModel_Factory(j<OrionPricingSegmentsScreenContentRepository> jVar, j<MAPricingSegmentsViewTypesFactory> jVar2, j<MAPricingSegmentsNavOutputs> jVar3, j<OrionFinishChangePartyActivityHelper> jVar4) {
        this.contentRepositoryProvider = jVar;
        this.viewTypeFactoryProvider = jVar2;
        this.navOutputsProvider = jVar3;
        this.finishChangePartyActivityHelperProvider = jVar4;
    }

    public static MAPricingSegmentsViewModel_Factory create(j<OrionPricingSegmentsScreenContentRepository> jVar, j<MAPricingSegmentsViewTypesFactory> jVar2, j<MAPricingSegmentsNavOutputs> jVar3, j<OrionFinishChangePartyActivityHelper> jVar4) {
        return new MAPricingSegmentsViewModel_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MAPricingSegmentsViewModel newInstance(OrionPricingSegmentsScreenContentRepository orionPricingSegmentsScreenContentRepository, MAPricingSegmentsViewTypesFactory mAPricingSegmentsViewTypesFactory, MAPricingSegmentsNavOutputs mAPricingSegmentsNavOutputs, OrionFinishChangePartyActivityHelper orionFinishChangePartyActivityHelper) {
        return new MAPricingSegmentsViewModel(orionPricingSegmentsScreenContentRepository, mAPricingSegmentsViewTypesFactory, mAPricingSegmentsNavOutputs, orionFinishChangePartyActivityHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPricingSegmentsViewModel m723get() {
        return newInstance((OrionPricingSegmentsScreenContentRepository) this.contentRepositoryProvider.get(), (MAPricingSegmentsViewTypesFactory) this.viewTypeFactoryProvider.get(), (MAPricingSegmentsNavOutputs) this.navOutputsProvider.get(), (OrionFinishChangePartyActivityHelper) this.finishChangePartyActivityHelperProvider.get());
    }
}
