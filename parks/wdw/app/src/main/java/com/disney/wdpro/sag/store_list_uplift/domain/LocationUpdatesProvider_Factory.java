package com.disney.wdpro.sag.store_list_uplift.domain;

import com.disney.wdpro.commons.monitor.l;
import com.squareup.otto.StickyEventBus;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class LocationUpdatesProvider_Factory implements e<LocationUpdatesProvider> {
    private final j<l> locationMonitorProvider;
    private final j<StickyEventBus> stickyEventBusProvider;

    private LocationUpdatesProvider_Factory(j<l> jVar, j<StickyEventBus> jVar2) {
        this.locationMonitorProvider = jVar;
        this.stickyEventBusProvider = jVar2;
    }

    public static LocationUpdatesProvider_Factory create(j<l> jVar, j<StickyEventBus> jVar2) {
        return new LocationUpdatesProvider_Factory(jVar, jVar2);
    }

    public static LocationUpdatesProvider newInstance(l lVar, StickyEventBus stickyEventBus) {
        return new LocationUpdatesProvider(lVar, stickyEventBus);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationUpdatesProvider m201get() {
        return newInstance((l) this.locationMonitorProvider.get(), (StickyEventBus) this.stickyEventBusProvider.get());
    }
}
