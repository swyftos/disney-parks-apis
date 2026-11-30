package com.disney.wdpro.ma.orion.ui.routing.purchase.individual;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContentRepository;
import com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepository;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCase;
import com.disney.wdpro.ma.orion.ui.routing.purchase.individual.navigation.OrionIndividualRoutingNavOutputs;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionIndividualRoutingViewModel_Factory implements e<OrionIndividualRoutingViewModel> {
    private final j<o> crashHelperProvider;
    private final j<OrionGetUserEligibilityUseCase> getUserEligibilityUseCaseProvider;
    private final j<OrionGuestsRepository> guestRepositoryProvider;
    private final j<OrionCommonContentRepository> orionCommonContentRepositoryProvider;
    private final j<OrionIndividualRoutingNavOutputs> orionEligibilityNavOutputsProvider;

    private OrionIndividualRoutingViewModel_Factory(j<o> jVar, j<OrionGuestsRepository> jVar2, j<OrionGetUserEligibilityUseCase> jVar3, j<OrionCommonContentRepository> jVar4, j<OrionIndividualRoutingNavOutputs> jVar5) {
        this.crashHelperProvider = jVar;
        this.guestRepositoryProvider = jVar2;
        this.getUserEligibilityUseCaseProvider = jVar3;
        this.orionCommonContentRepositoryProvider = jVar4;
        this.orionEligibilityNavOutputsProvider = jVar5;
    }

    public static OrionIndividualRoutingViewModel_Factory create(j<o> jVar, j<OrionGuestsRepository> jVar2, j<OrionGetUserEligibilityUseCase> jVar3, j<OrionCommonContentRepository> jVar4, j<OrionIndividualRoutingNavOutputs> jVar5) {
        return new OrionIndividualRoutingViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionIndividualRoutingViewModel newInstance(o oVar, OrionGuestsRepository orionGuestsRepository, OrionGetUserEligibilityUseCase orionGetUserEligibilityUseCase, OrionCommonContentRepository orionCommonContentRepository, OrionIndividualRoutingNavOutputs orionIndividualRoutingNavOutputs) {
        return new OrionIndividualRoutingViewModel(oVar, orionGuestsRepository, orionGetUserEligibilityUseCase, orionCommonContentRepository, orionIndividualRoutingNavOutputs);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionIndividualRoutingViewModel m924get() {
        return newInstance((o) this.crashHelperProvider.get(), (OrionGuestsRepository) this.guestRepositoryProvider.get(), (OrionGetUserEligibilityUseCase) this.getUserEligibilityUseCaseProvider.get(), (OrionCommonContentRepository) this.orionCommonContentRepositoryProvider.get(), (OrionIndividualRoutingNavOutputs) this.orionEligibilityNavOutputsProvider.get());
    }
}
