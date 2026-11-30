package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.di;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.list.MobileOrderHomeListAnalyticsManager;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.utils.MobileOrderHomeAnalyticsUtils;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderHomeListFragmentModule_ProvideHomeListAnalyticsManagerFactory implements e<MobileOrderHomeListAnalyticsManager> {
    private final j<k> analyticsHelperProvider;
    private final j<o> crashHelperProvider;
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;
    private final j<cq.j> homeListScreenAnalyticsProvider;
    private final MobileOrderHomeListFragmentModule module;
    private final j<MobileOrderHomeAnalyticsUtils> utilsProvider;

    private MobileOrderHomeListFragmentModule_ProvideHomeListAnalyticsManagerFactory(MobileOrderHomeListFragmentModule mobileOrderHomeListFragmentModule, j<cq.j> jVar, j<MobileOrderFiltersRepository> jVar2, j<MobileOrderHomeAnalyticsUtils> jVar3, j<k> jVar4, j<o> jVar5) {
        this.module = mobileOrderHomeListFragmentModule;
        this.homeListScreenAnalyticsProvider = jVar;
        this.filtersRepositoryProvider = jVar2;
        this.utilsProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static MobileOrderHomeListFragmentModule_ProvideHomeListAnalyticsManagerFactory create(MobileOrderHomeListFragmentModule mobileOrderHomeListFragmentModule, j<cq.j> jVar, j<MobileOrderFiltersRepository> jVar2, j<MobileOrderHomeAnalyticsUtils> jVar3, j<k> jVar4, j<o> jVar5) {
        return new MobileOrderHomeListFragmentModule_ProvideHomeListAnalyticsManagerFactory(mobileOrderHomeListFragmentModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MobileOrderHomeListAnalyticsManager provideHomeListAnalyticsManager(MobileOrderHomeListFragmentModule mobileOrderHomeListFragmentModule, cq.j jVar, MobileOrderFiltersRepository mobileOrderFiltersRepository, MobileOrderHomeAnalyticsUtils mobileOrderHomeAnalyticsUtils, k kVar, o oVar) {
        return (MobileOrderHomeListAnalyticsManager) i.e(mobileOrderHomeListFragmentModule.provideHomeListAnalyticsManager(jVar, mobileOrderFiltersRepository, mobileOrderHomeAnalyticsUtils, kVar, oVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeListAnalyticsManager m175get() {
        return provideHomeListAnalyticsManager(this.module, (cq.j) this.homeListScreenAnalyticsProvider.get(), (MobileOrderFiltersRepository) this.filtersRepositoryProvider.get(), (MobileOrderHomeAnalyticsUtils) this.utilsProvider.get(), (k) this.analyticsHelperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
