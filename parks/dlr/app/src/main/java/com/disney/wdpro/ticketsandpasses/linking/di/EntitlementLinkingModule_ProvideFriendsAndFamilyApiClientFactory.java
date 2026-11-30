package com.disney.wdpro.ticketsandpasses.linking.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.business.FriendsAndFamilyApiClient;
import com.disney.wdpro.service.business.FriendsAndFamilyApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class EntitlementLinkingModule_ProvideFriendsAndFamilyApiClientFactory implements e<FriendsAndFamilyApiClient> {
    private final j<FriendsAndFamilyApiClientImpl> friendsAndFamilyApiClientProvider;
    private final EntitlementLinkingModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private EntitlementLinkingModule_ProvideFriendsAndFamilyApiClientFactory(EntitlementLinkingModule entitlementLinkingModule, j<ProxyFactory> jVar, j<FriendsAndFamilyApiClientImpl> jVar2) {
        this.module = entitlementLinkingModule;
        this.proxyFactoryProvider = jVar;
        this.friendsAndFamilyApiClientProvider = jVar2;
    }

    public static EntitlementLinkingModule_ProvideFriendsAndFamilyApiClientFactory create(EntitlementLinkingModule entitlementLinkingModule, j<ProxyFactory> jVar, j<FriendsAndFamilyApiClientImpl> jVar2) {
        return new EntitlementLinkingModule_ProvideFriendsAndFamilyApiClientFactory(entitlementLinkingModule, jVar, jVar2);
    }

    public static FriendsAndFamilyApiClient provideFriendsAndFamilyApiClient(EntitlementLinkingModule entitlementLinkingModule, ProxyFactory proxyFactory, FriendsAndFamilyApiClientImpl friendsAndFamilyApiClientImpl) {
        return (FriendsAndFamilyApiClient) i.e(entitlementLinkingModule.provideFriendsAndFamilyApiClient(proxyFactory, friendsAndFamilyApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FriendsAndFamilyApiClient m42get() {
        return provideFriendsAndFamilyApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (FriendsAndFamilyApiClientImpl) this.friendsAndFamilyApiClientProvider.get());
    }
}
