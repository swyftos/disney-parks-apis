package com.disney.wdpro.sag.store_list_uplift.presentation;

import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder;
import com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorder;
import com.disney.wdpro.sag.monitoring.store_list_uplift.MobileCheckoutStoreListUpLiftEventRecorder;
import com.disney.wdpro.sag.store_list_uplift.domain.LocationUpdatesProvider;
import com.disney.wdpro.sag.store_list_uplift.domain.usecase.StoreListUpliftUseCases;
import com.disney.wdpro.sag.store_list_uplift.monitoring.StoreListUpliftAnalyticsHelper;

/* JADX INFO: loaded from: classes27.dex */
public final class StoreListUpliftViewModel_Factory implements jm0.e<StoreListUpliftViewModel> {
    private final jm0.j<StoreListUpliftAnalyticsHelper> analyticsHelperProvider;
    private final jm0.j<oq.b> dispatcherProvider;
    private final jm0.j<MobileCheckoutStoreListEventRecorder> eventRecorderProvider;
    private final jm0.j<LocationUpdatesProvider> locationUpdatesProvider;
    private final jm0.j<MobileCheckoutPastOrdersEventRecorder> pastOrdersEventRecorderProvider;
    private final jm0.j<MobileCheckoutStoreListUpLiftEventRecorder> storeListUpLiftEventRecorderProvider;
    private final jm0.j<StoreListUpliftUseCases> useCasesProvider;

    private StoreListUpliftViewModel_Factory(jm0.j<StoreListUpliftUseCases> jVar, jm0.j<StoreListUpliftAnalyticsHelper> jVar2, jm0.j<MobileCheckoutPastOrdersEventRecorder> jVar3, jm0.j<MobileCheckoutStoreListEventRecorder> jVar4, jm0.j<MobileCheckoutStoreListUpLiftEventRecorder> jVar5, jm0.j<oq.b> jVar6, jm0.j<LocationUpdatesProvider> jVar7) {
        this.useCasesProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.pastOrdersEventRecorderProvider = jVar3;
        this.eventRecorderProvider = jVar4;
        this.storeListUpLiftEventRecorderProvider = jVar5;
        this.dispatcherProvider = jVar6;
        this.locationUpdatesProvider = jVar7;
    }

    public static StoreListUpliftViewModel_Factory create(jm0.j<StoreListUpliftUseCases> jVar, jm0.j<StoreListUpliftAnalyticsHelper> jVar2, jm0.j<MobileCheckoutPastOrdersEventRecorder> jVar3, jm0.j<MobileCheckoutStoreListEventRecorder> jVar4, jm0.j<MobileCheckoutStoreListUpLiftEventRecorder> jVar5, jm0.j<oq.b> jVar6, jm0.j<LocationUpdatesProvider> jVar7) {
        return new StoreListUpliftViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static StoreListUpliftViewModel newInstance(StoreListUpliftUseCases storeListUpliftUseCases, StoreListUpliftAnalyticsHelper storeListUpliftAnalyticsHelper, MobileCheckoutPastOrdersEventRecorder mobileCheckoutPastOrdersEventRecorder, MobileCheckoutStoreListEventRecorder mobileCheckoutStoreListEventRecorder, MobileCheckoutStoreListUpLiftEventRecorder mobileCheckoutStoreListUpLiftEventRecorder, oq.b bVar, LocationUpdatesProvider locationUpdatesProvider) {
        return new StoreListUpliftViewModel(storeListUpliftUseCases, storeListUpliftAnalyticsHelper, mobileCheckoutPastOrdersEventRecorder, mobileCheckoutStoreListEventRecorder, mobileCheckoutStoreListUpLiftEventRecorder, bVar, locationUpdatesProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StoreListUpliftViewModel m212get() {
        return newInstance((StoreListUpliftUseCases) this.useCasesProvider.get(), (StoreListUpliftAnalyticsHelper) this.analyticsHelperProvider.get(), (MobileCheckoutPastOrdersEventRecorder) this.pastOrdersEventRecorderProvider.get(), (MobileCheckoutStoreListEventRecorder) this.eventRecorderProvider.get(), (MobileCheckoutStoreListUpLiftEventRecorder) this.storeListUpLiftEventRecorderProvider.get(), (oq.b) this.dispatcherProvider.get(), (LocationUpdatesProvider) this.locationUpdatesProvider.get());
    }
}
