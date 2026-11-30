package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.business.FriendsAndFamilyApiClient;
import com.disney.wdpro.service.business.FriendsAndFamilyApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class FriendsAndFamilyModule_ProvideFriendsAndFamilyApiClientFactory implements e<FriendsAndFamilyApiClient> {
    private final j<FriendsAndFamilyApiClientImpl> friendsAndFamilyApiClientProvider;
    private final FriendsAndFamilyModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private FriendsAndFamilyModule_ProvideFriendsAndFamilyApiClientFactory(FriendsAndFamilyModule friendsAndFamilyModule, j<ProxyFactory> jVar, j<FriendsAndFamilyApiClientImpl> jVar2) {
        this.module = friendsAndFamilyModule;
        this.proxyFactoryProvider = jVar;
        this.friendsAndFamilyApiClientProvider = jVar2;
    }

    public static FriendsAndFamilyModule_ProvideFriendsAndFamilyApiClientFactory create(FriendsAndFamilyModule friendsAndFamilyModule, j<ProxyFactory> jVar, j<FriendsAndFamilyApiClientImpl> jVar2) {
        return new FriendsAndFamilyModule_ProvideFriendsAndFamilyApiClientFactory(friendsAndFamilyModule, jVar, jVar2);
    }

    public static FriendsAndFamilyApiClient provideFriendsAndFamilyApiClient(FriendsAndFamilyModule friendsAndFamilyModule, ProxyFactory proxyFactory, FriendsAndFamilyApiClientImpl friendsAndFamilyApiClientImpl) {
        return (FriendsAndFamilyApiClient) i.e(friendsAndFamilyModule.provideFriendsAndFamilyApiClient(proxyFactory, friendsAndFamilyApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FriendsAndFamilyApiClient m24get() {
        return provideFriendsAndFamilyApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (FriendsAndFamilyApiClientImpl) this.friendsAndFamilyApiClientProvider.get());
    }
}
