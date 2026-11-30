package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.utils.HomeScreenUtils;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderLocationsRepository;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class FetchHomeLocationsUseCaseImpl_Factory implements e<FetchHomeLocationsUseCaseImpl> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<FilterLocationsUseCase> filterLocationsUseCaseProvider;
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;
    private final j<IsGuestOnPropertyUseCase> isGuestOnPropertyUseCaseProvider;
    private final j<MobileOrderLiveConfigurations> liveConfigurationsProvider;
    private final j<OppConfiguration> oppConfigurationProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;
    private final j<MobileOrderLocationsRepository> repositoryProvider;
    private final j<MobileOrderHomeResourceWrapper> resourceWrapperProvider;
    private final j<HomeScreenUtils> utilsProvider;

    private FetchHomeLocationsUseCaseImpl_Factory(j<MobileOrderFiltersRepository> jVar, j<MobileOrderLocationsRepository> jVar2, j<HomeScreenUtils> jVar3, j<MobileOrderHomeResourceWrapper> jVar4, j<MobileOrderCopyProvider> jVar5, j<OppTimeFormatter> jVar6, j<OppConfiguration> jVar7, j<IsGuestOnPropertyUseCase> jVar8, j<FilterLocationsUseCase> jVar9, j<MobileOrderLiveConfigurations> jVar10) {
        this.filtersRepositoryProvider = jVar;
        this.repositoryProvider = jVar2;
        this.utilsProvider = jVar3;
        this.resourceWrapperProvider = jVar4;
        this.copyProvider = jVar5;
        this.oppTimeFormatterProvider = jVar6;
        this.oppConfigurationProvider = jVar7;
        this.isGuestOnPropertyUseCaseProvider = jVar8;
        this.filterLocationsUseCaseProvider = jVar9;
        this.liveConfigurationsProvider = jVar10;
    }

    public static FetchHomeLocationsUseCaseImpl_Factory create(j<MobileOrderFiltersRepository> jVar, j<MobileOrderLocationsRepository> jVar2, j<HomeScreenUtils> jVar3, j<MobileOrderHomeResourceWrapper> jVar4, j<MobileOrderCopyProvider> jVar5, j<OppTimeFormatter> jVar6, j<OppConfiguration> jVar7, j<IsGuestOnPropertyUseCase> jVar8, j<FilterLocationsUseCase> jVar9, j<MobileOrderLiveConfigurations> jVar10) {
        return new FetchHomeLocationsUseCaseImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static FetchHomeLocationsUseCaseImpl newInstance(MobileOrderFiltersRepository mobileOrderFiltersRepository, MobileOrderLocationsRepository mobileOrderLocationsRepository, HomeScreenUtils homeScreenUtils, MobileOrderHomeResourceWrapper mobileOrderHomeResourceWrapper, MobileOrderCopyProvider mobileOrderCopyProvider, OppTimeFormatter oppTimeFormatter, OppConfiguration oppConfiguration, IsGuestOnPropertyUseCase isGuestOnPropertyUseCase, FilterLocationsUseCase filterLocationsUseCase, MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        return new FetchHomeLocationsUseCaseImpl(mobileOrderFiltersRepository, mobileOrderLocationsRepository, homeScreenUtils, mobileOrderHomeResourceWrapper, mobileOrderCopyProvider, oppTimeFormatter, oppConfiguration, isGuestOnPropertyUseCase, filterLocationsUseCase, mobileOrderLiveConfigurations);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FetchHomeLocationsUseCaseImpl m150get() {
        return newInstance((MobileOrderFiltersRepository) this.filtersRepositoryProvider.get(), (MobileOrderLocationsRepository) this.repositoryProvider.get(), (HomeScreenUtils) this.utilsProvider.get(), (MobileOrderHomeResourceWrapper) this.resourceWrapperProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get(), (IsGuestOnPropertyUseCase) this.isGuestOnPropertyUseCaseProvider.get(), (FilterLocationsUseCase) this.filterLocationsUseCaseProvider.get(), (MobileOrderLiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
