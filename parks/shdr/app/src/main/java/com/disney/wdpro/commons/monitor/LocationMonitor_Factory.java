package com.disney.wdpro.commons.monitor;

import android.location.LocationManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class LocationMonitor_Factory implements Factory {
    private final Provider<LocationMonitor.LocationMonitorListener> listenerProvider;
    private final Provider<LocationManager> mgrProvider;

    public LocationMonitor_Factory(Provider<LocationMonitor.LocationMonitorListener> provider, Provider<LocationManager> provider2) {
        this.listenerProvider = provider;
        this.mgrProvider = provider2;
    }

    public static LocationMonitor_Factory create(Provider<LocationMonitor.LocationMonitorListener> provider, Provider<LocationManager> provider2) {
        return new LocationMonitor_Factory(provider, provider2);
    }

    public static LocationMonitor newLocationMonitor(LocationMonitor.LocationMonitorListener locationMonitorListener, LocationManager locationManager) {
        return new LocationMonitor(locationMonitorListener, locationManager);
    }

    public static LocationMonitor provideInstance(Provider<LocationMonitor.LocationMonitorListener> provider, Provider<LocationManager> provider2) {
        return new LocationMonitor(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public LocationMonitor get() {
        return provideInstance(this.listenerProvider, this.mgrProvider);
    }
}
