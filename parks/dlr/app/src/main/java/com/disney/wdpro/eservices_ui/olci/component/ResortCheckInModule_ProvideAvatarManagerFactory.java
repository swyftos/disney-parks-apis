package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.manager.AvatarManager;
import com.disney.wdpro.eservices_ui.olci.manager.AvatarManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideAvatarManagerFactory implements e<AvatarManager> {
    private final j<AvatarManagerImpl> avatarManagerImplProvider;
    private final ResortCheckInModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ResortCheckInModule_ProvideAvatarManagerFactory(ResortCheckInModule resortCheckInModule, j<ProxyFactory> jVar, j<AvatarManagerImpl> jVar2) {
        this.module = resortCheckInModule;
        this.proxyFactoryProvider = jVar;
        this.avatarManagerImplProvider = jVar2;
    }

    public static ResortCheckInModule_ProvideAvatarManagerFactory create(ResortCheckInModule resortCheckInModule, j<ProxyFactory> jVar, j<AvatarManagerImpl> jVar2) {
        return new ResortCheckInModule_ProvideAvatarManagerFactory(resortCheckInModule, jVar, jVar2);
    }

    public static AvatarManager provideAvatarManager(ResortCheckInModule resortCheckInModule, ProxyFactory proxyFactory, AvatarManagerImpl avatarManagerImpl) {
        return (AvatarManager) i.e(resortCheckInModule.provideAvatarManager(proxyFactory, avatarManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvatarManager m100get() {
        return provideAvatarManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (AvatarManagerImpl) this.avatarManagerImplProvider.get());
    }
}
