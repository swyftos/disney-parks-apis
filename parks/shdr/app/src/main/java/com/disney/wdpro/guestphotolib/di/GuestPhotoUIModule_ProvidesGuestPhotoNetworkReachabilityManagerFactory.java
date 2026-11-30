package com.disney.wdpro.guestphotolib.di;

import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.guestphotolib.manager.GuestPhotoNetworkReachabilityManager;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GuestPhotoUIModule_ProvidesGuestPhotoNetworkReachabilityManagerFactory implements Factory {
    private final Provider<Bus> busProvider;
    private final GuestPhotoUIModule module;
    private final Provider<ReachabilityMonitor> monitorProvider;

    public GuestPhotoUIModule_ProvidesGuestPhotoNetworkReachabilityManagerFactory(GuestPhotoUIModule guestPhotoUIModule, Provider<Bus> provider, Provider<ReachabilityMonitor> provider2) {
        this.module = guestPhotoUIModule;
        this.busProvider = provider;
        this.monitorProvider = provider2;
    }

    public static GuestPhotoUIModule_ProvidesGuestPhotoNetworkReachabilityManagerFactory create(GuestPhotoUIModule guestPhotoUIModule, Provider<Bus> provider, Provider<ReachabilityMonitor> provider2) {
        return new GuestPhotoUIModule_ProvidesGuestPhotoNetworkReachabilityManagerFactory(guestPhotoUIModule, provider, provider2);
    }

    public static GuestPhotoNetworkReachabilityManager provideInstance(GuestPhotoUIModule guestPhotoUIModule, Provider<Bus> provider, Provider<ReachabilityMonitor> provider2) {
        return proxyProvidesGuestPhotoNetworkReachabilityManager(guestPhotoUIModule, provider.get(), provider2.get());
    }

    public static GuestPhotoNetworkReachabilityManager proxyProvidesGuestPhotoNetworkReachabilityManager(GuestPhotoUIModule guestPhotoUIModule, Bus bus, ReachabilityMonitor reachabilityMonitor) {
        return (GuestPhotoNetworkReachabilityManager) Preconditions.checkNotNull(guestPhotoUIModule.providesGuestPhotoNetworkReachabilityManager(bus, reachabilityMonitor), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public GuestPhotoNetworkReachabilityManager get() {
        return provideInstance(this.module, this.busProvider, this.monitorProvider);
    }
}
