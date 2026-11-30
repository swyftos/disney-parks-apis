package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.commons.monitor.LocationMonitor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideLocationMonitorListenerFactory implements Factory<LocationMonitor.LocationMonitorListener> {
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideLocationMonitorListenerFactory(DCLProfileModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public LocationMonitor.LocationMonitorListener get() {
        return provideLocationMonitorListener(this.module);
    }

    public static DCLProfileModule_ProvideLocationMonitorListenerFactory create(DCLProfileModule module) {
        return new DCLProfileModule_ProvideLocationMonitorListenerFactory(module);
    }

    public static LocationMonitor.LocationMonitorListener provideLocationMonitorListener(DCLProfileModule instance) {
        return (LocationMonitor.LocationMonitorListener) Preconditions.checkNotNullFromProvides(instance.provideLocationMonitorListener());
    }
}
