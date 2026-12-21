package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.commons.monitor.LocationMonitor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLProfileModule_ProvideLocationMonitorListenerFactory implements Factory<LocationMonitor.LocationMonitorListener> {
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideLocationMonitorListenerFactory(DCLProfileModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationMonitor.LocationMonitorListener m435get() {
        return provideLocationMonitorListener(this.module);
    }

    public static DCLProfileModule_ProvideLocationMonitorListenerFactory create(DCLProfileModule module) {
        return new DCLProfileModule_ProvideLocationMonitorListenerFactory(module);
    }

    public static LocationMonitor.LocationMonitorListener provideLocationMonitorListener(DCLProfileModule instance) {
        return (LocationMonitor.LocationMonitorListener) Preconditions.checkNotNullFromProvides(instance.provideLocationMonitorListener());
    }
}
