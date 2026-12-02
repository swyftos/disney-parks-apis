package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigator;
import com.disney.wdpro.profile_ui.listeners.ProfileNavigationListener;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class ProfileUIModule_ProvidesProfileNavigationListenerFactory implements Factory<ProfileNavigationListener> {
    private final Provider<LightBoxNavigator> lightBoxNavigatorProvider;
    private final ProfileUIModule module;

    public ProfileUIModule_ProvidesProfileNavigationListenerFactory(ProfileUIModule profileUIModule, Provider<LightBoxNavigator> provider) {
        this.module = profileUIModule;
        this.lightBoxNavigatorProvider = provider;
    }

    @Override // javax.inject.Provider
    public ProfileNavigationListener get() {
        return providesProfileNavigationListener(this.module, this.lightBoxNavigatorProvider.get());
    }

    public static ProfileUIModule_ProvidesProfileNavigationListenerFactory create(ProfileUIModule profileUIModule, Provider<LightBoxNavigator> provider) {
        return new ProfileUIModule_ProvidesProfileNavigationListenerFactory(profileUIModule, provider);
    }

    public static ProfileNavigationListener providesProfileNavigationListener(ProfileUIModule profileUIModule, LightBoxNavigator lightBoxNavigator) {
        return (ProfileNavigationListener) Preconditions.checkNotNullFromProvides(profileUIModule.providesProfileNavigationListener(lightBoxNavigator));
    }
}
