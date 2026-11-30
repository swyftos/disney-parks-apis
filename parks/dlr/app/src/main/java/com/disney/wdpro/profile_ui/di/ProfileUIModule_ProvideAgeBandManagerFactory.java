package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.business.AgeBandManager;
import com.disney.wdpro.service.business.AgeBandManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIModule_ProvideAgeBandManagerFactory implements e<AgeBandManager> {
    private final j<AgeBandManagerImpl> ageBandManagerProvider;
    private final ProfileUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ProfileUIModule_ProvideAgeBandManagerFactory(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<AgeBandManagerImpl> jVar2) {
        this.module = profileUIModule;
        this.proxyFactoryProvider = jVar;
        this.ageBandManagerProvider = jVar2;
    }

    public static ProfileUIModule_ProvideAgeBandManagerFactory create(ProfileUIModule profileUIModule, j<ProxyFactory> jVar, j<AgeBandManagerImpl> jVar2) {
        return new ProfileUIModule_ProvideAgeBandManagerFactory(profileUIModule, jVar, jVar2);
    }

    public static AgeBandManager provideAgeBandManager(ProfileUIModule profileUIModule, ProxyFactory proxyFactory, AgeBandManagerImpl ageBandManagerImpl) {
        return (AgeBandManager) i.e(profileUIModule.provideAgeBandManager(proxyFactory, ageBandManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AgeBandManager m505get() {
        return provideAgeBandManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (AgeBandManagerImpl) this.ageBandManagerProvider.get());
    }
}
