package com.disney.wdpro.commons.monitor;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class FakeLocationManager_Factory implements Factory<FakeLocationManager> {
    private final Provider<Context> contextProvider;
    private final Provider<LocationMonitor.LocationMonitorListener> listenerProvider;

    public FakeLocationManager_Factory(Provider<Context> provider, Provider<LocationMonitor.LocationMonitorListener> provider2) {
        this.contextProvider = provider;
        this.listenerProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FakeLocationManager m455get() {
        return provideInstance(this.contextProvider, this.listenerProvider);
    }

    public static FakeLocationManager provideInstance(Provider<Context> provider, Provider<LocationMonitor.LocationMonitorListener> provider2) {
        return new FakeLocationManager((Context) provider.get(), (LocationMonitor.LocationMonitorListener) provider2.get());
    }

    public static FakeLocationManager_Factory create(Provider<Context> provider, Provider<LocationMonitor.LocationMonitorListener> provider2) {
        return new FakeLocationManager_Factory(provider, provider2);
    }

    public static FakeLocationManager newFakeLocationManager(Context context, LocationMonitor.LocationMonitorListener locationMonitorListener) {
        return new FakeLocationManager(context, locationMonitorListener);
    }
}
