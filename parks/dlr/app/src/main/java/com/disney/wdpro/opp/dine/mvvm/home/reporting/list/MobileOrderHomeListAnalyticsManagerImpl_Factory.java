package com.disney.wdpro.opp.dine.mvvm.home.reporting.list;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.utils.MobileOrderHomeAnalyticsUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeListAnalyticsManagerImpl_Factory implements e<MobileOrderHomeListAnalyticsManagerImpl> {
    private final j<k> analyticsHelperProvider;
    private final j<o> crashHelperProvider;
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;
    private final j<mp.j> homeListAnalyticsProvider;
    private final j<MobileOrderHomeAnalyticsUtils> utilsProvider;

    private MobileOrderHomeListAnalyticsManagerImpl_Factory(j<mp.j> jVar, j<MobileOrderFiltersRepository> jVar2, j<MobileOrderHomeAnalyticsUtils> jVar3, j<k> jVar4, j<o> jVar5) {
        this.homeListAnalyticsProvider = jVar;
        this.filtersRepositoryProvider = jVar2;
        this.utilsProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static MobileOrderHomeListAnalyticsManagerImpl_Factory create(j<mp.j> jVar, j<MobileOrderFiltersRepository> jVar2, j<MobileOrderHomeAnalyticsUtils> jVar3, j<k> jVar4, j<o> jVar5) {
        return new MobileOrderHomeListAnalyticsManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MobileOrderHomeListAnalyticsManagerImpl newInstance(mp.j jVar, MobileOrderFiltersRepository mobileOrderFiltersRepository, MobileOrderHomeAnalyticsUtils mobileOrderHomeAnalyticsUtils, k kVar, o oVar) {
        return new MobileOrderHomeListAnalyticsManagerImpl(jVar, mobileOrderFiltersRepository, mobileOrderHomeAnalyticsUtils, kVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeListAnalyticsManagerImpl m190get() {
        return newInstance((mp.j) this.homeListAnalyticsProvider.get(), (MobileOrderFiltersRepository) this.filtersRepositoryProvider.get(), (MobileOrderHomeAnalyticsUtils) this.utilsProvider.get(), (k) this.analyticsHelperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
