package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigator;
import com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileUIModule_ProvidesLightBoxNavigatorFactory implements Factory<LightBoxNavigator> {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<LightBoxSessionManager> lightBoxSessionManagerProvider;
    private final ProfileUIModule module;

    public ProfileUIModule_ProvidesLightBoxNavigatorFactory(ProfileUIModule profileUIModule, Provider<LightBoxSessionManager> provider, Provider<AuthenticationManager> provider2) {
        this.module = profileUIModule;
        this.lightBoxSessionManagerProvider = provider;
        this.authenticationManagerProvider = provider2;
    }

    @Override // javax.inject.Provider
    public LightBoxNavigator get() {
        return providesLightBoxNavigator(this.module, this.lightBoxSessionManagerProvider.get(), this.authenticationManagerProvider.get());
    }

    public static ProfileUIModule_ProvidesLightBoxNavigatorFactory create(ProfileUIModule profileUIModule, Provider<LightBoxSessionManager> provider, Provider<AuthenticationManager> provider2) {
        return new ProfileUIModule_ProvidesLightBoxNavigatorFactory(profileUIModule, provider, provider2);
    }

    public static LightBoxNavigator providesLightBoxNavigator(ProfileUIModule profileUIModule, LightBoxSessionManager lightBoxSessionManager, AuthenticationManager authenticationManager) {
        return (LightBoxNavigator) Preconditions.checkNotNullFromProvides(profileUIModule.providesLightBoxNavigator(lightBoxSessionManager, authenticationManager));
    }
}
