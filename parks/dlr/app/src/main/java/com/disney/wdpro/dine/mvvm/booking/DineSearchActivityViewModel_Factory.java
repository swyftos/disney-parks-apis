package com.disney.wdpro.dine.mvvm.booking;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import com.disney.wdpro.facilityui.manager.n;
import com.squareup.otto.StickyEventBus;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineSearchActivityViewModel_Factory implements tk0.e<DineSearchActivityViewModel> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<StickyEventBus> busProvider;
    private final j<DineDateTimeResourceWrapper> dateTimeResourceWrapperProvider;
    private final j<BookingFlowNavigator> navigatorProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<n> syncFacilityManagerProvider;

    private DineSearchActivityViewModel_Factory(j<StickyEventBus> jVar, j<DineDateTimeResourceWrapper> jVar2, j<BookingFlowNavigator> jVar3, j<n> jVar4, j<RemoteConfiguration> jVar5, j<com.disney.wdpro.commons.utils.a> jVar6) {
        this.busProvider = jVar;
        this.dateTimeResourceWrapperProvider = jVar2;
        this.navigatorProvider = jVar3;
        this.syncFacilityManagerProvider = jVar4;
        this.remoteConfigurationProvider = jVar5;
        this.appVersionUtilsProvider = jVar6;
    }

    public static DineSearchActivityViewModel_Factory create(j<StickyEventBus> jVar, j<DineDateTimeResourceWrapper> jVar2, j<BookingFlowNavigator> jVar3, j<n> jVar4, j<RemoteConfiguration> jVar5, j<com.disney.wdpro.commons.utils.a> jVar6) {
        return new DineSearchActivityViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static DineSearchActivityViewModel newInstance(StickyEventBus stickyEventBus, DineDateTimeResourceWrapper dineDateTimeResourceWrapper, BookingFlowNavigator bookingFlowNavigator, n nVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return new DineSearchActivityViewModel(stickyEventBus, dineDateTimeResourceWrapper, bookingFlowNavigator, nVar, remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineSearchActivityViewModel m94get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (DineDateTimeResourceWrapper) this.dateTimeResourceWrapperProvider.get(), (BookingFlowNavigator) this.navigatorProvider.get(), (n) this.syncFacilityManagerProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
