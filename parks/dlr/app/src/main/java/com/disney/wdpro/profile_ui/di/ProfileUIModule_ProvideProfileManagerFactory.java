package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.manager.ProfileManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIModule_ProvideProfileManagerFactory implements e<ProfileManager> {
    private final ProfileUIModule module;
    private final j<ProfileManagerImpl> profileManagerProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ProfileUIModule_ProvideProfileManagerFactory(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<ProfileManagerImpl> jVar2) {
        this.module = profileUIModule;
        this.proxyFactoryProvider = jVar;
        this.profileManagerProvider = jVar2;
    }

    public static ProfileUIModule_ProvideProfileManagerFactory create(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<ProfileManagerImpl> jVar2) {
        return new ProfileUIModule_ProvideProfileManagerFactory(profileUIModule, jVar, jVar2);
    }

    public static ProfileManager provideProfileManager(ProfileUIModule profileUIModule, ProxyFactory proxyFactory, ProfileManagerImpl profileManagerImpl) {
        return (ProfileManager) i.e(profileUIModule.provideProfileManager(proxyFactory, profileManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileManager m516get() {
        return provideProfileManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (ProfileManagerImpl) this.profileManagerProvider.get());
    }
}
