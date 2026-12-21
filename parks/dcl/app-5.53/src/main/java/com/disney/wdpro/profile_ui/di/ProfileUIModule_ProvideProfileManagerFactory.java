package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.manager.ProfileManagerImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileUIModule_ProvideProfileManagerFactory implements Factory<ProfileManager> {
    private final ProfileUIModule module;
    private final Provider<ProfileManagerImpl> profileManagerProvider;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public ProfileUIModule_ProvideProfileManagerFactory(ProfileUIModule profileUIModule, Provider<ProxyFactory> provider, Provider<ProfileManagerImpl> provider2) {
        this.module = profileUIModule;
        this.proxyFactoryProvider = provider;
        this.profileManagerProvider = provider2;
    }

    @Override // javax.inject.Provider
    public ProfileManager get() {
        return provideProfileManager(this.module, this.proxyFactoryProvider.get(), this.profileManagerProvider.get());
    }

    public static ProfileUIModule_ProvideProfileManagerFactory create(ProfileUIModule profileUIModule, Provider<ProxyFactory> provider, Provider<ProfileManagerImpl> provider2) {
        return new ProfileUIModule_ProvideProfileManagerFactory(profileUIModule, provider, provider2);
    }

    public static ProfileManager provideProfileManager(ProfileUIModule profileUIModule, ProxyFactory proxyFactory, ProfileManagerImpl profileManagerImpl) {
        return (ProfileManager) Preconditions.checkNotNullFromProvides(profileUIModule.provideProfileManager(proxyFactory, profileManagerImpl));
    }
}
