package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManager;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManagerImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileUIModule_ProvideCastAsGuestManagerFactory implements Factory<CastAsGuestManager> {
    private final Provider<CastAsGuestManagerImpl> castAsGuestManagerProvider;
    private final ProfileUIModule module;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public ProfileUIModule_ProvideCastAsGuestManagerFactory(ProfileUIModule profileUIModule, Provider<ProxyFactory> provider, Provider<CastAsGuestManagerImpl> provider2) {
        this.module = profileUIModule;
        this.proxyFactoryProvider = provider;
        this.castAsGuestManagerProvider = provider2;
    }

    @Override // javax.inject.Provider
    public CastAsGuestManager get() {
        return provideCastAsGuestManager(this.module, this.proxyFactoryProvider.get(), this.castAsGuestManagerProvider.get());
    }

    public static ProfileUIModule_ProvideCastAsGuestManagerFactory create(ProfileUIModule profileUIModule, Provider<ProxyFactory> provider, Provider<CastAsGuestManagerImpl> provider2) {
        return new ProfileUIModule_ProvideCastAsGuestManagerFactory(profileUIModule, provider, provider2);
    }

    public static CastAsGuestManager provideCastAsGuestManager(ProfileUIModule profileUIModule, ProxyFactory proxyFactory, CastAsGuestManagerImpl castAsGuestManagerImpl) {
        return (CastAsGuestManager) Preconditions.checkNotNullFromProvides(profileUIModule.provideCastAsGuestManager(proxyFactory, castAsGuestManagerImpl));
    }
}
