package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.commons.monitor.LocationManagerMonitor;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideLocationMonitorFactory implements Factory<LocationMonitor> {
    private final Provider<LocationManagerMonitor> locationMonitorProvider;
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideLocationMonitorFactory(DCLProfileModule module, Provider<LocationManagerMonitor> locationMonitorProvider) {
        this.module = module;
        this.locationMonitorProvider = locationMonitorProvider;
    }

    @Override // javax.inject.Provider
    public LocationMonitor get() {
        return provideLocationMonitor(this.module, this.locationMonitorProvider.get());
    }

    public static DCLProfileModule_ProvideLocationMonitorFactory create(DCLProfileModule module, Provider<LocationManagerMonitor> locationMonitorProvider) {
        return new DCLProfileModule_ProvideLocationMonitorFactory(module, locationMonitorProvider);
    }

    public static LocationMonitor provideLocationMonitor(DCLProfileModule instance, LocationManagerMonitor locationMonitor) {
        return (LocationMonitor) Preconditions.checkNotNullFromProvides(instance.provideLocationMonitor(locationMonitor));
    }
}
