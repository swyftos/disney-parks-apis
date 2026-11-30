package com.disney.wdpro.opp.dine.mvvm.home.presentation.filters;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.MobileOrderHomeUseCases;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.filtersheet.MobileOrderHomeFiltersSheetAnalyticsManager;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderHomeFiltersViewModel_Factory implements jm0.e<MobileOrderHomeFiltersViewModel> {
    private final j<MobileOrderHomeFiltersSheetAnalyticsManager> analyticsManagerProvider;
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<oq.b> dispatcherProvider;
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;
    private final j<MobileOrderHomeUseCases> useCasesProvider;

    private MobileOrderHomeFiltersViewModel_Factory(j<MobileOrderFiltersRepository> jVar, j<oq.b> jVar2, j<MobileOrderCopyProvider> jVar3, j<MobileOrderHomeUseCases> jVar4, j<MobileOrderHomeFiltersSheetAnalyticsManager> jVar5) {
        this.filtersRepositoryProvider = jVar;
        this.dispatcherProvider = jVar2;
        this.copyProvider = jVar3;
        this.useCasesProvider = jVar4;
        this.analyticsManagerProvider = jVar5;
    }

    public static MobileOrderHomeFiltersViewModel_Factory create(j<MobileOrderFiltersRepository> jVar, j<oq.b> jVar2, j<MobileOrderCopyProvider> jVar3, j<MobileOrderHomeUseCases> jVar4, j<MobileOrderHomeFiltersSheetAnalyticsManager> jVar5) {
        return new MobileOrderHomeFiltersViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MobileOrderHomeFiltersViewModel newInstance(MobileOrderFiltersRepository mobileOrderFiltersRepository, oq.b bVar, MobileOrderCopyProvider mobileOrderCopyProvider, MobileOrderHomeUseCases mobileOrderHomeUseCases, MobileOrderHomeFiltersSheetAnalyticsManager mobileOrderHomeFiltersSheetAnalyticsManager) {
        return new MobileOrderHomeFiltersViewModel(mobileOrderFiltersRepository, bVar, mobileOrderCopyProvider, mobileOrderHomeUseCases, mobileOrderHomeFiltersSheetAnalyticsManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeFiltersViewModel m167get() {
        return newInstance((MobileOrderFiltersRepository) this.filtersRepositoryProvider.get(), (oq.b) this.dispatcherProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (MobileOrderHomeUseCases) this.useCasesProvider.get(), (MobileOrderHomeFiltersSheetAnalyticsManager) this.analyticsManagerProvider.get());
    }
}
