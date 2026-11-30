package com.disney.wdpro.dinecheckin.walkup.search.detail;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.dinecheckin.analytics.WalkUpAnalyticsHelper;
import com.disney.wdpro.dinecheckin.common.DispatcherProvider;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpRestaurantDetailViewModel_Factory implements e<WalkUpRestaurantDetailViewModel> {
    private final j<DineCheckInCopyProvider> copyProvider;
    private final j<DineReservationDataProvider> dineReservationDataProvider;
    private final j<DispatcherProvider> dispatcherProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<WalkUpAnalyticsHelper> walkUpAnalyticsHelperProvider;

    private WalkUpRestaurantDetailViewModel_Factory(j<WalkUpAnalyticsHelper> jVar, j<LiveConfigurations> jVar2, j<DineReservationDataProvider> jVar3, j<DineCheckInCopyProvider> jVar4, j<DispatcherProvider> jVar5) {
        this.walkUpAnalyticsHelperProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
        this.dineReservationDataProvider = jVar3;
        this.copyProvider = jVar4;
        this.dispatcherProvider = jVar5;
    }

    public static WalkUpRestaurantDetailViewModel_Factory create(j<WalkUpAnalyticsHelper> jVar, j<LiveConfigurations> jVar2, j<DineReservationDataProvider> jVar3, j<DineCheckInCopyProvider> jVar4, j<DispatcherProvider> jVar5) {
        return new WalkUpRestaurantDetailViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static WalkUpRestaurantDetailViewModel newInstance(WalkUpAnalyticsHelper walkUpAnalyticsHelper, LiveConfigurations liveConfigurations, DineReservationDataProvider dineReservationDataProvider, DineCheckInCopyProvider dineCheckInCopyProvider, DispatcherProvider dispatcherProvider) {
        return new WalkUpRestaurantDetailViewModel(walkUpAnalyticsHelper, liveConfigurations, dineReservationDataProvider, dineCheckInCopyProvider, dispatcherProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpRestaurantDetailViewModel m207get() {
        return newInstance((WalkUpAnalyticsHelper) this.walkUpAnalyticsHelperProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (DineReservationDataProvider) this.dineReservationDataProvider.get(), (DineCheckInCopyProvider) this.copyProvider.get(), (DispatcherProvider) this.dispatcherProvider.get());
    }
}
