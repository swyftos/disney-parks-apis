package com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentRepositoryV2;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailabilityUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCase;
import com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.navigation.OrionGeniePlusPurchaseRoutingNavOutputsV2;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseRoutingViewModel_Factory implements tk0.e<OrionGeniePlusV2PurchaseRoutingViewModel> {
    private final j<OrionCommonScreenContentRepositoryV2> contentRepositoryProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionGeniePlusAvailabilityUseCase> geniePlusAvailabilityUseCaseProvider;
    private final j<OrionGetUserEligibilityUseCase> getUserEligibilityUseCaseProvider;
    private final j<OrionGeniePlusPurchaseRoutingNavOutputsV2> orionGeniePlusPurchaseNavOutputsProvider;
    private final j<x> timeProvider;

    private OrionGeniePlusV2PurchaseRoutingViewModel_Factory(j<o> jVar, j<OrionGetUserEligibilityUseCase> jVar2, j<OrionGeniePlusAvailabilityUseCase> jVar3, j<OrionCommonScreenContentRepositoryV2> jVar4, j<OrionGeniePlusPurchaseRoutingNavOutputsV2> jVar5, j<x> jVar6) {
        this.crashHelperProvider = jVar;
        this.getUserEligibilityUseCaseProvider = jVar2;
        this.geniePlusAvailabilityUseCaseProvider = jVar3;
        this.contentRepositoryProvider = jVar4;
        this.orionGeniePlusPurchaseNavOutputsProvider = jVar5;
        this.timeProvider = jVar6;
    }

    public static OrionGeniePlusV2PurchaseRoutingViewModel_Factory create(j<o> jVar, j<OrionGetUserEligibilityUseCase> jVar2, j<OrionGeniePlusAvailabilityUseCase> jVar3, j<OrionCommonScreenContentRepositoryV2> jVar4, j<OrionGeniePlusPurchaseRoutingNavOutputsV2> jVar5, j<x> jVar6) {
        return new OrionGeniePlusV2PurchaseRoutingViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrionGeniePlusV2PurchaseRoutingViewModel newInstance(o oVar, OrionGetUserEligibilityUseCase orionGetUserEligibilityUseCase, OrionGeniePlusAvailabilityUseCase orionGeniePlusAvailabilityUseCase, OrionCommonScreenContentRepositoryV2 orionCommonScreenContentRepositoryV2, OrionGeniePlusPurchaseRoutingNavOutputsV2 orionGeniePlusPurchaseRoutingNavOutputsV2, x xVar) {
        return new OrionGeniePlusV2PurchaseRoutingViewModel(oVar, orionGetUserEligibilityUseCase, orionGeniePlusAvailabilityUseCase, orionCommonScreenContentRepositoryV2, orionGeniePlusPurchaseRoutingNavOutputsV2, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2PurchaseRoutingViewModel m919get() {
        return newInstance((o) this.crashHelperProvider.get(), (OrionGetUserEligibilityUseCase) this.getUserEligibilityUseCaseProvider.get(), (OrionGeniePlusAvailabilityUseCase) this.geniePlusAvailabilityUseCaseProvider.get(), (OrionCommonScreenContentRepositoryV2) this.contentRepositoryProvider.get(), (OrionGeniePlusPurchaseRoutingNavOutputsV2) this.orionGeniePlusPurchaseNavOutputsProvider.get(), (x) this.timeProvider.get());
    }
}
