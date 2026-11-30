package com.disney.wdpro.commons.monitor;

import android.location.LocationManager;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class EventLocationMonitor_Factory implements Factory {
    private final Provider<Bus> busProvider;
    private final Provider<LocationManager> mgrProvider;

    public EventLocationMonitor_Factory(Provider<Bus> provider, Provider<LocationManager> provider2) {
        this.busProvider = provider;
        this.mgrProvider = provider2;
    }

    public static EventLocationMonitor_Factory create(Provider<Bus> provider, Provider<LocationManager> provider2) {
        return new EventLocationMonitor_Factory(provider, provider2);
    }

    public static EventLocationMonitor newEventLocationMonitor(Bus bus, LocationManager locationManager) {
        return new EventLocationMonitor(bus, locationManager);
    }

    public static EventLocationMonitor provideInstance(Provider<Bus> provider, Provider<LocationManager> provider2) {
        return new EventLocationMonitor(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public EventLocationMonitor get() {
        return provideInstance(this.busProvider, this.mgrProvider);
    }
}
