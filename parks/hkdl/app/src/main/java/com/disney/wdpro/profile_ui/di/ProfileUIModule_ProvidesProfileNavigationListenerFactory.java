package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigator;
import com.disney.wdpro.profile_ui.listeners.ProfileNavigationListener;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class ProfileUIModule_ProvidesProfileNavigationListenerFactory implements e<ProfileNavigationListener> {
    private final j<LightBoxNavigator> lightBoxNavigatorProvider;
    private final ProfileUIModule module;

    private ProfileUIModule_ProvidesProfileNavigationListenerFactory(ProfileUIModule profileUIModule, j<LightBoxNavigator> jVar) {
        this.module = profileUIModule;
        this.lightBoxNavigatorProvider = jVar;
    }

    public static ProfileUIModule_ProvidesProfileNavigationListenerFactory create(ProfileUIModule profileUIModule, j<LightBoxNavigator> jVar) {
        return new ProfileUIModule_ProvidesProfileNavigationListenerFactory(profileUIModule, jVar);
    }

    public static ProfileNavigationListener providesProfileNavigationListener(ProfileUIModule profileUIModule, LightBoxNavigator lightBoxNavigator) {
        return (ProfileNavigationListener) i.e(profileUIModule.providesProfileNavigationListener(lightBoxNavigator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileNavigationListener m38get() {
        return providesProfileNavigationListener(this.module, (LightBoxNavigator) this.lightBoxNavigatorProvider.get());
    }
}
