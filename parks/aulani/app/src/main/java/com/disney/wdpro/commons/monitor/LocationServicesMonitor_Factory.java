package com.disney.wdpro.commons.monitor;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class LocationServicesMonitor_Factory implements Factory<LocationServicesMonitor> {
    private final Provider<Context> contextProvider;
    private final Provider<LocationMonitor.LocationMonitorListener> listenerProvider;

    public LocationServicesMonitor_Factory(Provider<Context> provider, Provider<LocationMonitor.LocationMonitorListener> provider2) {
        this.contextProvider = provider;
        this.listenerProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationServicesMonitor m459get() {
        return provideInstance(this.contextProvider, this.listenerProvider);
    }

    public static LocationServicesMonitor provideInstance(Provider<Context> provider, Provider<LocationMonitor.LocationMonitorListener> provider2) {
        return new LocationServicesMonitor((Context) provider.get(), (LocationMonitor.LocationMonitorListener) provider2.get());
    }

    public static LocationServicesMonitor_Factory create(Provider<Context> provider, Provider<LocationMonitor.LocationMonitorListener> provider2) {
        return new LocationServicesMonitor_Factory(provider, provider2);
    }

    public static LocationServicesMonitor newLocationServicesMonitor(Context context, LocationMonitor.LocationMonitorListener locationMonitorListener) {
        return new LocationServicesMonitor(context, locationMonitorListener);
    }
}
