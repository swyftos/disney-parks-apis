package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.profile_ui.lightbox.LightBoxSession;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileUIModule_ProvideAuthenticationDataProviderFactory implements Factory<AuthenticationDataProvider> {
    private final Provider<LightBoxSession> lightBoxSessionProvider;
    private final ProfileUIModule module;

    public ProfileUIModule_ProvideAuthenticationDataProviderFactory(ProfileUIModule profileUIModule, Provider<LightBoxSession> provider) {
        this.module = profileUIModule;
        this.lightBoxSessionProvider = provider;
    }

    @Override // javax.inject.Provider
    public AuthenticationDataProvider get() {
        return provideAuthenticationDataProvider(this.module, this.lightBoxSessionProvider.get());
    }

    public static ProfileUIModule_ProvideAuthenticationDataProviderFactory create(ProfileUIModule profileUIModule, Provider<LightBoxSession> provider) {
        return new ProfileUIModule_ProvideAuthenticationDataProviderFactory(profileUIModule, provider);
    }

    public static AuthenticationDataProvider provideAuthenticationDataProvider(ProfileUIModule profileUIModule, LightBoxSession lightBoxSession) {
        return (AuthenticationDataProvider) Preconditions.checkNotNullFromProvides(profileUIModule.provideAuthenticationDataProvider(lightBoxSession));
    }
}
