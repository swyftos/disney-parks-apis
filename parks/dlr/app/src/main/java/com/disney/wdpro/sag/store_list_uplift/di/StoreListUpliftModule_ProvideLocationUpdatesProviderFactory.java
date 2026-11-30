package com.disney.wdpro.sag.store_list_uplift.di;

import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.sag.store_list_uplift.domain.LocationUpdatesProvider;
import com.squareup.otto.StickyEventBus;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class StoreListUpliftModule_ProvideLocationUpdatesProviderFactory implements e<LocationUpdatesProvider> {
    private final j<l> locationMonitorProvider;
    private final StoreListUpliftModule module;
    private final j<StickyEventBus> stickyEventBusProvider;

    private StoreListUpliftModule_ProvideLocationUpdatesProviderFactory(StoreListUpliftModule storeListUpliftModule, j<l> jVar, j<StickyEventBus> jVar2) {
        this.module = storeListUpliftModule;
        this.locationMonitorProvider = jVar;
        this.stickyEventBusProvider = jVar2;
    }

    public static StoreListUpliftModule_ProvideLocationUpdatesProviderFactory create(StoreListUpliftModule storeListUpliftModule, j<l> jVar, j<StickyEventBus> jVar2) {
        return new StoreListUpliftModule_ProvideLocationUpdatesProviderFactory(storeListUpliftModule, jVar, jVar2);
    }

    public static LocationUpdatesProvider provideLocationUpdatesProvider(StoreListUpliftModule storeListUpliftModule, l lVar, StickyEventBus stickyEventBus) {
        return (LocationUpdatesProvider) i.e(storeListUpliftModule.provideLocationUpdatesProvider(lVar, stickyEventBus));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationUpdatesProvider m293get() {
        return provideLocationUpdatesProvider(this.module, (l) this.locationMonitorProvider.get(), (StickyEventBus) this.stickyEventBusProvider.get());
    }
}
