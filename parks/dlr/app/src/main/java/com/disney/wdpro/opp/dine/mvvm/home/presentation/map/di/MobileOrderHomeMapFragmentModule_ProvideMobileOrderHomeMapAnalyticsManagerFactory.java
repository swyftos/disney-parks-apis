package com.disney.wdpro.opp.dine.mvvm.home.presentation.map.di;

import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.map.MobileOrderHomeMapAnalyticsManager;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.utils.MobileOrderHomeAnalyticsUtils;
import mp.l;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeMapFragmentModule_ProvideMobileOrderHomeMapAnalyticsManagerFactory implements e<MobileOrderHomeMapAnalyticsManager> {
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;
    private final j<l> homeMapAnalyticsProvider;
    private final MobileOrderHomeMapFragmentModule module;
    private final j<MobileOrderHomeAnalyticsUtils> utilsProvider;

    private MobileOrderHomeMapFragmentModule_ProvideMobileOrderHomeMapAnalyticsManagerFactory(MobileOrderHomeMapFragmentModule mobileOrderHomeMapFragmentModule, j<l> jVar, j<MobileOrderHomeAnalyticsUtils> jVar2, j<MobileOrderFiltersRepository> jVar3) {
        this.module = mobileOrderHomeMapFragmentModule;
        this.homeMapAnalyticsProvider = jVar;
        this.utilsProvider = jVar2;
        this.filtersRepositoryProvider = jVar3;
    }

    public static MobileOrderHomeMapFragmentModule_ProvideMobileOrderHomeMapAnalyticsManagerFactory create(MobileOrderHomeMapFragmentModule mobileOrderHomeMapFragmentModule, j<l> jVar, j<MobileOrderHomeAnalyticsUtils> jVar2, j<MobileOrderFiltersRepository> jVar3) {
        return new MobileOrderHomeMapFragmentModule_ProvideMobileOrderHomeMapAnalyticsManagerFactory(mobileOrderHomeMapFragmentModule, jVar, jVar2, jVar3);
    }

    public static MobileOrderHomeMapAnalyticsManager provideMobileOrderHomeMapAnalyticsManager(MobileOrderHomeMapFragmentModule mobileOrderHomeMapFragmentModule, l lVar, MobileOrderHomeAnalyticsUtils mobileOrderHomeAnalyticsUtils, MobileOrderFiltersRepository mobileOrderFiltersRepository) {
        return (MobileOrderHomeMapAnalyticsManager) i.e(mobileOrderHomeMapFragmentModule.provideMobileOrderHomeMapAnalyticsManager(lVar, mobileOrderHomeAnalyticsUtils, mobileOrderFiltersRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeMapAnalyticsManager m182get() {
        return provideMobileOrderHomeMapAnalyticsManager(this.module, (l) this.homeMapAnalyticsProvider.get(), (MobileOrderHomeAnalyticsUtils) this.utilsProvider.get(), (MobileOrderFiltersRepository) this.filtersRepositoryProvider.get());
    }
}
