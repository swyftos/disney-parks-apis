package com.disney.wdpro.ma.orion.ui.party.confirm.v2.ui;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.party.OrionGeniePlusV2PartySelectionScreenContent;
import com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen;
import com.disney.wdpro.ma.orion.domain.repositories.guest.v2.OrionGeniePlusGuestsRepository;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusGetOrderDetailsUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionOrderInformationV2UseCase;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.compose.factory.OrionUIStateFactory;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.party.common.OrionMaxPartyLimiter;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.mappers.OrionGuestToOrionPartySelectUIMapper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.analytics.OrionConfirmPartyGO2AnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.factory.OrionConfirmPartyErrorBannerStateFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.factory.OrionConfirmPartyUIStateFactory;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager.OrionPartyManagerForCompose;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation.OrionConfirmPartyGO2NavOutputs;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionConfirmPartyGO2ViewModel_Factory implements tk0.e<OrionConfirmPartyGO2ViewModel> {
    private final j<OrionConfirmPartyGO2AnalyticsHelper> analyticsHelperProvider;
    private final j<OrionConfirmPartyErrorBannerStateFactory> bannerStateFactoryProvider;
    private final j<MAScreenContentSuspendRepository<OrionGeniePlusV2PartySelectionScreenContent>> contentRepositoryProvider;
    private final j<OrionExternalDeepLinkFactory> deepLinkFactoryProvider;
    private final j<OrionGeniePlusGuestsRepository> guestRepositoryProvider;
    private final j<OrionGuestToOrionPartySelectUIMapper> mapperProvider;
    private final j<OrionMaxPartyLimiter> maxPartyLimiterProvider;
    private final j<OrionConfirmPartyGO2NavOutputs> navOutputsProvider;
    private final j<OrionGeniePlusGetOrderDetailsUseCase> orderDetailsUseCaseProvider;
    private final j<OrionOrderInformationV2UseCase> orderInformationV2UseCaseProvider;
    private final j<OrionPartyManagerForCompose> partyManagerProvider;
    private final j<OrionUIStateFactory<OrionConfirmPartyUIStateFactory.ChangePartyInput, MAModifyYourPartyScreen>> screenFactoryProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;

    private OrionConfirmPartyGO2ViewModel_Factory(j<MAScreenContentSuspendRepository<OrionGeniePlusV2PartySelectionScreenContent>> jVar, j<OrionUIStateFactory<OrionConfirmPartyUIStateFactory.ChangePartyInput, MAModifyYourPartyScreen>> jVar2, j<OrionGuestToOrionPartySelectUIMapper> jVar3, j<OrionPartyManagerForCompose> jVar4, j<OrionGeniePlusGuestsRepository> jVar5, j<OrionMaxPartyLimiter> jVar6, j<OrionConfirmPartyGO2NavOutputs> jVar7, j<OrionConfirmPartyErrorBannerStateFactory> jVar8, j<OrionOrderInformationV2UseCase> jVar9, j<OrionConfirmPartyGO2AnalyticsHelper> jVar10, j<ScreenNavigationHelper> jVar11, j<OrionExternalDeepLinkFactory> jVar12, j<OrionGeniePlusGetOrderDetailsUseCase> jVar13) {
        this.contentRepositoryProvider = jVar;
        this.screenFactoryProvider = jVar2;
        this.mapperProvider = jVar3;
        this.partyManagerProvider = jVar4;
        this.guestRepositoryProvider = jVar5;
        this.maxPartyLimiterProvider = jVar6;
        this.navOutputsProvider = jVar7;
        this.bannerStateFactoryProvider = jVar8;
        this.orderInformationV2UseCaseProvider = jVar9;
        this.analyticsHelperProvider = jVar10;
        this.screenNavigationHelperProvider = jVar11;
        this.deepLinkFactoryProvider = jVar12;
        this.orderDetailsUseCaseProvider = jVar13;
    }

    public static OrionConfirmPartyGO2ViewModel_Factory create(j<MAScreenContentSuspendRepository<OrionGeniePlusV2PartySelectionScreenContent>> jVar, j<OrionUIStateFactory<OrionConfirmPartyUIStateFactory.ChangePartyInput, MAModifyYourPartyScreen>> jVar2, j<OrionGuestToOrionPartySelectUIMapper> jVar3, j<OrionPartyManagerForCompose> jVar4, j<OrionGeniePlusGuestsRepository> jVar5, j<OrionMaxPartyLimiter> jVar6, j<OrionConfirmPartyGO2NavOutputs> jVar7, j<OrionConfirmPartyErrorBannerStateFactory> jVar8, j<OrionOrderInformationV2UseCase> jVar9, j<OrionConfirmPartyGO2AnalyticsHelper> jVar10, j<ScreenNavigationHelper> jVar11, j<OrionExternalDeepLinkFactory> jVar12, j<OrionGeniePlusGetOrderDetailsUseCase> jVar13) {
        return new OrionConfirmPartyGO2ViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static OrionConfirmPartyGO2ViewModel newInstance(MAScreenContentSuspendRepository<OrionGeniePlusV2PartySelectionScreenContent> mAScreenContentSuspendRepository, OrionUIStateFactory<OrionConfirmPartyUIStateFactory.ChangePartyInput, MAModifyYourPartyScreen> orionUIStateFactory, OrionGuestToOrionPartySelectUIMapper orionGuestToOrionPartySelectUIMapper, OrionPartyManagerForCompose orionPartyManagerForCompose, OrionGeniePlusGuestsRepository orionGeniePlusGuestsRepository, OrionMaxPartyLimiter orionMaxPartyLimiter, OrionConfirmPartyGO2NavOutputs orionConfirmPartyGO2NavOutputs, OrionConfirmPartyErrorBannerStateFactory orionConfirmPartyErrorBannerStateFactory, OrionOrderInformationV2UseCase orionOrderInformationV2UseCase, OrionConfirmPartyGO2AnalyticsHelper orionConfirmPartyGO2AnalyticsHelper, ScreenNavigationHelper screenNavigationHelper, OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, OrionGeniePlusGetOrderDetailsUseCase orionGeniePlusGetOrderDetailsUseCase) {
        return new OrionConfirmPartyGO2ViewModel(mAScreenContentSuspendRepository, orionUIStateFactory, orionGuestToOrionPartySelectUIMapper, orionPartyManagerForCompose, orionGeniePlusGuestsRepository, orionMaxPartyLimiter, orionConfirmPartyGO2NavOutputs, orionConfirmPartyErrorBannerStateFactory, orionOrderInformationV2UseCase, orionConfirmPartyGO2AnalyticsHelper, screenNavigationHelper, orionExternalDeepLinkFactory, orionGeniePlusGetOrderDetailsUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionConfirmPartyGO2ViewModel m712get() {
        return newInstance((MAScreenContentSuspendRepository) this.contentRepositoryProvider.get(), (OrionUIStateFactory) this.screenFactoryProvider.get(), (OrionGuestToOrionPartySelectUIMapper) this.mapperProvider.get(), (OrionPartyManagerForCompose) this.partyManagerProvider.get(), (OrionGeniePlusGuestsRepository) this.guestRepositoryProvider.get(), (OrionMaxPartyLimiter) this.maxPartyLimiterProvider.get(), (OrionConfirmPartyGO2NavOutputs) this.navOutputsProvider.get(), (OrionConfirmPartyErrorBannerStateFactory) this.bannerStateFactoryProvider.get(), (OrionOrderInformationV2UseCase) this.orderInformationV2UseCaseProvider.get(), (OrionConfirmPartyGO2AnalyticsHelper) this.analyticsHelperProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get(), (OrionExternalDeepLinkFactory) this.deepLinkFactoryProvider.get(), (OrionGeniePlusGetOrderDetailsUseCase) this.orderDetailsUseCaseProvider.get());
    }
}
