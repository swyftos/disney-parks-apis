package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.profile_ui.identity.IdentityManagerImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class ProfileUIModule_ProvideIdentityManagerFactory implements e<IdentityManager> {
    private final j<IdentityManagerImpl> identityManagerProvider;
    private final ProfileUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ProfileUIModule_ProvideIdentityManagerFactory(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<IdentityManagerImpl> jVar2) {
        this.module = profileUIModule;
        this.proxyFactoryProvider = jVar;
        this.identityManagerProvider = jVar2;
    }

    public static ProfileUIModule_ProvideIdentityManagerFactory create(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<IdentityManagerImpl> jVar2) {
        return new ProfileUIModule_ProvideIdentityManagerFactory(profileUIModule, jVar, jVar2);
    }

    public static IdentityManager provideIdentityManager(ProfileUIModule profileUIModule, ProxyFactory proxyFactory, IdentityManagerImpl identityManagerImpl) {
        return (IdentityManager) i.e(profileUIModule.provideIdentityManager(proxyFactory, identityManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IdentityManager m25get() {
        return provideIdentityManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (IdentityManagerImpl) this.identityManagerProvider.get());
    }
}
