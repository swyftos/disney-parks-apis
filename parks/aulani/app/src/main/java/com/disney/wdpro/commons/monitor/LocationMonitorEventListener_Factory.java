package com.disney.wdpro.commons.monitor;

import com.squareup.otto.Bus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class LocationMonitorEventListener_Factory implements Factory<LocationMonitorEventListener> {
    private final Provider<Bus> busProvider;

    public LocationMonitorEventListener_Factory(Provider<Bus> provider) {
        this.busProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationMonitorEventListener m457get() {
        return provideInstance(this.busProvider);
    }

    public static LocationMonitorEventListener provideInstance(Provider<Bus> provider) {
        return new LocationMonitorEventListener((Bus) provider.get());
    }

    public static LocationMonitorEventListener_Factory create(Provider<Bus> provider) {
        return new LocationMonitorEventListener_Factory(provider);
    }

    public static LocationMonitorEventListener newLocationMonitorEventListener(Bus bus) {
        return new LocationMonitorEventListener(bus);
    }
}
