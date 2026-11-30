package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.eservices_ui.commons.data.repository.FriendsRepository;
import com.disney.wdpro.eservices_ui.commons.data.repository.FriendsRepositoryImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailModule_ProvideFriendsRepositoryFactory implements e<FriendsRepository> {
    private final j<FriendsRepositoryImpl> friendsRepositoryProvider;
    private final ResortDetailModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ResortDetailModule_ProvideFriendsRepositoryFactory(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<FriendsRepositoryImpl> jVar2) {
        this.module = resortDetailModule;
        this.proxyFactoryProvider = jVar;
        this.friendsRepositoryProvider = jVar2;
    }

    public static ResortDetailModule_ProvideFriendsRepositoryFactory create(ResortDetailModule resortDetailModule, j<ProxyFactory> jVar, j<FriendsRepositoryImpl> jVar2) {
        return new ResortDetailModule_ProvideFriendsRepositoryFactory(resortDetailModule, jVar, jVar2);
    }

    public static FriendsRepository provideFriendsRepository(ResortDetailModule resortDetailModule, ProxyFactory proxyFactory, FriendsRepositoryImpl friendsRepositoryImpl) {
        return (FriendsRepository) i.e(resortDetailModule.provideFriendsRepository(proxyFactory, friendsRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FriendsRepository m292get() {
        return provideFriendsRepository(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (FriendsRepositoryImpl) this.friendsRepositoryProvider.get());
    }
}
