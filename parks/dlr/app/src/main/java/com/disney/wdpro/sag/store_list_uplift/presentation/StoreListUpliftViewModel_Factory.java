package com.disney.wdpro.sag.store_list_uplift.presentation;

import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder;
import com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorder;
import com.disney.wdpro.sag.monitoring.store_list_uplift.MobileCheckoutStoreListUpLiftEventRecorder;
import com.disney.wdpro.sag.store_list_uplift.domain.LocationUpdatesProvider;
import com.disney.wdpro.sag.store_list_uplift.domain.usecase.StoreListUpliftUseCases;
import com.disney.wdpro.sag.store_list_uplift.monitoring.StoreListUpliftAnalyticsHelper;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class StoreListUpliftViewModel_Factory implements tk0.e<StoreListUpliftViewModel> {
    private final tk0.j<StoreListUpliftAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<yp.b> dispatcherProvider;
    private final tk0.j<MobileCheckoutStoreListEventRecorder> eventRecorderProvider;
    private final tk0.j<LocationUpdatesProvider> locationUpdatesProvider;
    private final tk0.j<MobileCheckoutPastOrdersEventRecorder> pastOrdersEventRecorderProvider;
    private final tk0.j<MobileCheckoutStoreListUpLiftEventRecorder> storeListUpLiftEventRecorderProvider;
    private final tk0.j<StoreListUpliftUseCases> useCasesProvider;

    private StoreListUpliftViewModel_Factory(tk0.j<StoreListUpliftUseCases> jVar, tk0.j<StoreListUpliftAnalyticsHelper> jVar2, tk0.j<MobileCheckoutPastOrdersEventRecorder> jVar3, tk0.j<MobileCheckoutStoreListEventRecorder> jVar4, tk0.j<MobileCheckoutStoreListUpLiftEventRecorder> jVar5, tk0.j<yp.b> jVar6, tk0.j<LocationUpdatesProvider> jVar7) {
        this.useCasesProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.pastOrdersEventRecorderProvider = jVar3;
        this.eventRecorderProvider = jVar4;
        this.storeListUpLiftEventRecorderProvider = jVar5;
        this.dispatcherProvider = jVar6;
        this.locationUpdatesProvider = jVar7;
    }

    public static StoreListUpliftViewModel_Factory create(tk0.j<StoreListUpliftUseCases> jVar, tk0.j<StoreListUpliftAnalyticsHelper> jVar2, tk0.j<MobileCheckoutPastOrdersEventRecorder> jVar3, tk0.j<MobileCheckoutStoreListEventRecorder> jVar4, tk0.j<MobileCheckoutStoreListUpLiftEventRecorder> jVar5, tk0.j<yp.b> jVar6, tk0.j<LocationUpdatesProvider> jVar7) {
        return new StoreListUpliftViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static StoreListUpliftViewModel newInstance(StoreListUpliftUseCases storeListUpliftUseCases, StoreListUpliftAnalyticsHelper storeListUpliftAnalyticsHelper, MobileCheckoutPastOrdersEventRecorder mobileCheckoutPastOrdersEventRecorder, MobileCheckoutStoreListEventRecorder mobileCheckoutStoreListEventRecorder, MobileCheckoutStoreListUpLiftEventRecorder mobileCheckoutStoreListUpLiftEventRecorder, yp.b bVar, LocationUpdatesProvider locationUpdatesProvider) {
        return new StoreListUpliftViewModel(storeListUpliftUseCases, storeListUpliftAnalyticsHelper, mobileCheckoutPastOrdersEventRecorder, mobileCheckoutStoreListEventRecorder, mobileCheckoutStoreListUpLiftEventRecorder, bVar, locationUpdatesProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StoreListUpliftViewModel m311get() {
        return newInstance((StoreListUpliftUseCases) this.useCasesProvider.get(), (StoreListUpliftAnalyticsHelper) this.analyticsHelperProvider.get(), (MobileCheckoutPastOrdersEventRecorder) this.pastOrdersEventRecorderProvider.get(), (MobileCheckoutStoreListEventRecorder) this.eventRecorderProvider.get(), (MobileCheckoutStoreListUpLiftEventRecorder) this.storeListUpLiftEventRecorderProvider.get(), (yp.b) this.dispatcherProvider.get(), (LocationUpdatesProvider) this.locationUpdatesProvider.get());
    }
}
