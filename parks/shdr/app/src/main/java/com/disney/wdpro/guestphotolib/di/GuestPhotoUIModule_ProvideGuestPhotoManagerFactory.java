package com.disney.wdpro.guestphotolib.di;

import com.disney.wdpro.guestphotolib.manager.GuestPhotoManager;
import com.disney.wdpro.guestphotolib.manager.GuestPhotoManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GuestPhotoUIModule_ProvideGuestPhotoManagerFactory implements Factory {
    private final Provider<GuestPhotoManagerImpl> guestPhotoManagerProvider;
    private final GuestPhotoUIModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public GuestPhotoUIModule_ProvideGuestPhotoManagerFactory(GuestPhotoUIModule guestPhotoUIModule, Provider<ProxyFactory> provider, Provider<GuestPhotoManagerImpl> provider2) {
        this.module = guestPhotoUIModule;
        this.proxyFactoryProvider = provider;
        this.guestPhotoManagerProvider = provider2;
    }

    public static GuestPhotoUIModule_ProvideGuestPhotoManagerFactory create(GuestPhotoUIModule guestPhotoUIModule, Provider<ProxyFactory> provider, Provider<GuestPhotoManagerImpl> provider2) {
        return new GuestPhotoUIModule_ProvideGuestPhotoManagerFactory(guestPhotoUIModule, provider, provider2);
    }

    public static GuestPhotoManager provideInstance(GuestPhotoUIModule guestPhotoUIModule, Provider<ProxyFactory> provider, Provider<GuestPhotoManagerImpl> provider2) {
        return proxyProvideGuestPhotoManager(guestPhotoUIModule, provider.get(), provider2.get());
    }

    public static GuestPhotoManager proxyProvideGuestPhotoManager(GuestPhotoUIModule guestPhotoUIModule, ProxyFactory proxyFactory, GuestPhotoManagerImpl guestPhotoManagerImpl) {
        return (GuestPhotoManager) Preconditions.checkNotNull(guestPhotoUIModule.provideGuestPhotoManager(proxyFactory, guestPhotoManagerImpl), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public GuestPhotoManager get() {
        return provideInstance(this.module, this.proxyFactoryProvider, this.guestPhotoManagerProvider);
    }
}
