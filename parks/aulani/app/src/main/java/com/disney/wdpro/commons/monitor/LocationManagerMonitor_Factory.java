package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.location.LocationManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class LocationManagerMonitor_Factory implements Factory<LocationManagerMonitor> {
    private final Provider<Context> contextProvider;
    private final Provider<LocationMonitor.LocationMonitorListener> listenerProvider;
    private final Provider<LocationManager> mgrProvider;

    public LocationManagerMonitor_Factory(Provider<Context> provider, Provider<LocationMonitor.LocationMonitorListener> provider2, Provider<LocationManager> provider3) {
        this.contextProvider = provider;
        this.listenerProvider = provider2;
        this.mgrProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationManagerMonitor m456get() {
        return provideInstance(this.contextProvider, this.listenerProvider, this.mgrProvider);
    }

    public static LocationManagerMonitor provideInstance(Provider<Context> provider, Provider<LocationMonitor.LocationMonitorListener> provider2, Provider<LocationManager> provider3) {
        return new LocationManagerMonitor((Context) provider.get(), (LocationMonitor.LocationMonitorListener) provider2.get(), (LocationManager) provider3.get());
    }

    public static LocationManagerMonitor_Factory create(Provider<Context> provider, Provider<LocationMonitor.LocationMonitorListener> provider2, Provider<LocationManager> provider3) {
        return new LocationManagerMonitor_Factory(provider, provider2, provider3);
    }

    public static LocationManagerMonitor newLocationManagerMonitor(Context context, LocationMonitor.LocationMonitorListener locationMonitorListener, LocationManager locationManager) {
        return new LocationManagerMonitor(context, locationMonitorListener, locationManager);
    }
}
