package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.manager.ProfileManagerAsyncApiCalls;
import com.disney.wdpro.profile_ui.manager.ProfileManagerAsyncApiCallsImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileUIModule_ProvideProfileManagerAsyncApiCallsFactory implements Factory<ProfileManagerAsyncApiCalls> {
    private final ProfileUIModule module;
    private final Provider<ProfileManagerAsyncApiCallsImpl> profileManagerAsyncApiCallsProvider;
    private final Provider<ProxyFactory> proxyFactoryProvider;

    public ProfileUIModule_ProvideProfileManagerAsyncApiCallsFactory(ProfileUIModule profileUIModule, Provider<ProxyFactory> provider, Provider<ProfileManagerAsyncApiCallsImpl> provider2) {
        this.module = profileUIModule;
        this.proxyFactoryProvider = provider;
        this.profileManagerAsyncApiCallsProvider = provider2;
    }

    @Override // javax.inject.Provider
    public ProfileManagerAsyncApiCalls get() {
        return provideProfileManagerAsyncApiCalls(this.module, this.proxyFactoryProvider.get(), this.profileManagerAsyncApiCallsProvider.get());
    }

    public static ProfileUIModule_ProvideProfileManagerAsyncApiCallsFactory create(ProfileUIModule profileUIModule, Provider<ProxyFactory> provider, Provider<ProfileManagerAsyncApiCallsImpl> provider2) {
        return new ProfileUIModule_ProvideProfileManagerAsyncApiCallsFactory(profileUIModule, provider, provider2);
    }

    public static ProfileManagerAsyncApiCalls provideProfileManagerAsyncApiCalls(ProfileUIModule profileUIModule, ProxyFactory proxyFactory, ProfileManagerAsyncApiCallsImpl profileManagerAsyncApiCallsImpl) {
        return (ProfileManagerAsyncApiCalls) Preconditions.checkNotNullFromProvides(profileUIModule.provideProfileManagerAsyncApiCalls(proxyFactory, profileManagerAsyncApiCallsImpl));
    }
}
