package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.di;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.list.MobileOrderHomeListAnalyticsManager;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.utils.MobileOrderHomeAnalyticsUtils;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeListFragmentModule_ProvideHomeListAnalyticsManagerFactory implements e<MobileOrderHomeListAnalyticsManager> {
    private final j<k> analyticsHelperProvider;
    private final j<o> crashHelperProvider;
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;
    private final j<mp.j> homeListScreenAnalyticsProvider;
    private final MobileOrderHomeListFragmentModule module;
    private final j<MobileOrderHomeAnalyticsUtils> utilsProvider;

    private MobileOrderHomeListFragmentModule_ProvideHomeListAnalyticsManagerFactory(MobileOrderHomeListFragmentModule mobileOrderHomeListFragmentModule, j<mp.j> jVar, j<MobileOrderFiltersRepository> jVar2, j<MobileOrderHomeAnalyticsUtils> jVar3, j<k> jVar4, j<o> jVar5) {
        this.module = mobileOrderHomeListFragmentModule;
        this.homeListScreenAnalyticsProvider = jVar;
        this.filtersRepositoryProvider = jVar2;
        this.utilsProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static MobileOrderHomeListFragmentModule_ProvideHomeListAnalyticsManagerFactory create(MobileOrderHomeListFragmentModule mobileOrderHomeListFragmentModule, j<mp.j> jVar, j<MobileOrderFiltersRepository> jVar2, j<MobileOrderHomeAnalyticsUtils> jVar3, j<k> jVar4, j<o> jVar5) {
        return new MobileOrderHomeListFragmentModule_ProvideHomeListAnalyticsManagerFactory(mobileOrderHomeListFragmentModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MobileOrderHomeListAnalyticsManager provideHomeListAnalyticsManager(MobileOrderHomeListFragmentModule mobileOrderHomeListFragmentModule, mp.j jVar, MobileOrderFiltersRepository mobileOrderFiltersRepository, MobileOrderHomeAnalyticsUtils mobileOrderHomeAnalyticsUtils, k kVar, o oVar) {
        return (MobileOrderHomeListAnalyticsManager) i.e(mobileOrderHomeListFragmentModule.provideHomeListAnalyticsManager(jVar, mobileOrderFiltersRepository, mobileOrderHomeAnalyticsUtils, kVar, oVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeListAnalyticsManager m175get() {
        return provideHomeListAnalyticsManager(this.module, (mp.j) this.homeListScreenAnalyticsProvider.get(), (MobileOrderFiltersRepository) this.filtersRepositoryProvider.get(), (MobileOrderHomeAnalyticsUtils) this.utilsProvider.get(), (k) this.analyticsHelperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
