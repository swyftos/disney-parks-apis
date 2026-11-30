package com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.di;

import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.filtersheet.MobileOrderHomeFiltersSheetAnalyticsManager;
import mp.h;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeFiltersFragmentModule_ProvidesFilterSheetAnalyticsManagerFactory implements e<MobileOrderHomeFiltersSheetAnalyticsManager> {
    private final j<h> analyticsScreenProvider;
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;
    private final MobileOrderHomeFiltersFragmentModule module;

    private MobileOrderHomeFiltersFragmentModule_ProvidesFilterSheetAnalyticsManagerFactory(MobileOrderHomeFiltersFragmentModule mobileOrderHomeFiltersFragmentModule, j<h> jVar, j<MobileOrderFiltersRepository> jVar2) {
        this.module = mobileOrderHomeFiltersFragmentModule;
        this.analyticsScreenProvider = jVar;
        this.filtersRepositoryProvider = jVar2;
    }

    public static MobileOrderHomeFiltersFragmentModule_ProvidesFilterSheetAnalyticsManagerFactory create(MobileOrderHomeFiltersFragmentModule mobileOrderHomeFiltersFragmentModule, j<h> jVar, j<MobileOrderFiltersRepository> jVar2) {
        return new MobileOrderHomeFiltersFragmentModule_ProvidesFilterSheetAnalyticsManagerFactory(mobileOrderHomeFiltersFragmentModule, jVar, jVar2);
    }

    public static MobileOrderHomeFiltersSheetAnalyticsManager providesFilterSheetAnalyticsManager(MobileOrderHomeFiltersFragmentModule mobileOrderHomeFiltersFragmentModule, h hVar, MobileOrderFiltersRepository mobileOrderFiltersRepository) {
        return (MobileOrderHomeFiltersSheetAnalyticsManager) i.e(mobileOrderHomeFiltersFragmentModule.providesFilterSheetAnalyticsManager(hVar, mobileOrderFiltersRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeFiltersSheetAnalyticsManager m170get() {
        return providesFilterSheetAnalyticsManager(this.module, (h) this.analyticsScreenProvider.get(), (MobileOrderFiltersRepository) this.filtersRepositoryProvider.get());
    }
}
