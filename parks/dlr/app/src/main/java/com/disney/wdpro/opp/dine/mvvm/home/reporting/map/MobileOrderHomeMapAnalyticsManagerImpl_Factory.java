package com.disney.wdpro.opp.dine.mvvm.home.reporting.map;

import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.utils.MobileOrderHomeAnalyticsUtils;
import mp.l;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeMapAnalyticsManagerImpl_Factory implements e<MobileOrderHomeMapAnalyticsManagerImpl> {
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;
    private final j<l> homeMapAnalyticsProvider;
    private final j<MobileOrderHomeAnalyticsUtils> utilsProvider;

    private MobileOrderHomeMapAnalyticsManagerImpl_Factory(j<l> jVar, j<MobileOrderHomeAnalyticsUtils> jVar2, j<MobileOrderFiltersRepository> jVar3) {
        this.homeMapAnalyticsProvider = jVar;
        this.utilsProvider = jVar2;
        this.filtersRepositoryProvider = jVar3;
    }

    public static MobileOrderHomeMapAnalyticsManagerImpl_Factory create(j<l> jVar, j<MobileOrderHomeAnalyticsUtils> jVar2, j<MobileOrderFiltersRepository> jVar3) {
        return new MobileOrderHomeMapAnalyticsManagerImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderHomeMapAnalyticsManagerImpl newInstance(l lVar, MobileOrderHomeAnalyticsUtils mobileOrderHomeAnalyticsUtils, MobileOrderFiltersRepository mobileOrderFiltersRepository) {
        return new MobileOrderHomeMapAnalyticsManagerImpl(lVar, mobileOrderHomeAnalyticsUtils, mobileOrderFiltersRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeMapAnalyticsManagerImpl m191get() {
        return newInstance((l) this.homeMapAnalyticsProvider.get(), (MobileOrderHomeAnalyticsUtils) this.utilsProvider.get(), (MobileOrderFiltersRepository) this.filtersRepositoryProvider.get());
    }
}
