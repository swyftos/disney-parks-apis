package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.commons.monitor.LocationManagerMonitor;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLProfileModule_ProvideLocationMonitorFactory implements Factory<LocationMonitor> {
    private final Provider<LocationManagerMonitor> locationMonitorProvider;
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideLocationMonitorFactory(DCLProfileModule module, Provider<LocationManagerMonitor> locationMonitorProvider) {
        this.module = module;
        this.locationMonitorProvider = locationMonitorProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationMonitor m434get() {
        return provideLocationMonitor(this.module, (LocationManagerMonitor) this.locationMonitorProvider.get());
    }

    public static DCLProfileModule_ProvideLocationMonitorFactory create(DCLProfileModule module, Provider<LocationManagerMonitor> locationMonitorProvider) {
        return new DCLProfileModule_ProvideLocationMonitorFactory(module, locationMonitorProvider);
    }

    public static LocationMonitor provideLocationMonitor(DCLProfileModule instance, LocationManagerMonitor locationMonitor) {
        return (LocationMonitor) Preconditions.checkNotNullFromProvides(instance.provideLocationMonitor(locationMonitor));
    }
}
