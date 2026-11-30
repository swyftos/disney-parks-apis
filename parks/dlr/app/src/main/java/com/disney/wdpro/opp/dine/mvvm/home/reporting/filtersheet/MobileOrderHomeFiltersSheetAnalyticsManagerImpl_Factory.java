package com.disney.wdpro.opp.dine.mvvm.home.reporting.filtersheet;

import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import mp.h;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeFiltersSheetAnalyticsManagerImpl_Factory implements e<MobileOrderHomeFiltersSheetAnalyticsManagerImpl> {
    private final j<h> filterSheetAnalyticsProvider;
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;

    private MobileOrderHomeFiltersSheetAnalyticsManagerImpl_Factory(j<h> jVar, j<MobileOrderFiltersRepository> jVar2) {
        this.filterSheetAnalyticsProvider = jVar;
        this.filtersRepositoryProvider = jVar2;
    }

    public static MobileOrderHomeFiltersSheetAnalyticsManagerImpl_Factory create(j<h> jVar, j<MobileOrderFiltersRepository> jVar2) {
        return new MobileOrderHomeFiltersSheetAnalyticsManagerImpl_Factory(jVar, jVar2);
    }

    public static MobileOrderHomeFiltersSheetAnalyticsManagerImpl newInstance(h hVar, MobileOrderFiltersRepository mobileOrderFiltersRepository) {
        return new MobileOrderHomeFiltersSheetAnalyticsManagerImpl(hVar, mobileOrderFiltersRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeFiltersSheetAnalyticsManagerImpl m189get() {
        return newInstance((h) this.filterSheetAnalyticsProvider.get(), (MobileOrderFiltersRepository) this.filtersRepositoryProvider.get());
    }
}
