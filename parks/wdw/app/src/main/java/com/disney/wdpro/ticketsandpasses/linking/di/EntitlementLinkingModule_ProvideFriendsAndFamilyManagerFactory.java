package com.disney.wdpro.ticketsandpasses.linking.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.FriendsAndFamilyManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.FriendsAndFamilyManagerImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class EntitlementLinkingModule_ProvideFriendsAndFamilyManagerFactory implements e<FriendsAndFamilyManager> {
    private final j<FriendsAndFamilyManagerImpl> friendsAndFamilyManagerProvider;
    private final EntitlementLinkingModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private EntitlementLinkingModule_ProvideFriendsAndFamilyManagerFactory(EntitlementLinkingModule entitlementLinkingModule, j<ProxyFactory> jVar, j<FriendsAndFamilyManagerImpl> jVar2) {
        this.module = entitlementLinkingModule;
        this.proxyFactoryProvider = jVar;
        this.friendsAndFamilyManagerProvider = jVar2;
    }

    public static EntitlementLinkingModule_ProvideFriendsAndFamilyManagerFactory create(EntitlementLinkingModule entitlementLinkingModule, j<ProxyFactory> jVar, j<FriendsAndFamilyManagerImpl> jVar2) {
        return new EntitlementLinkingModule_ProvideFriendsAndFamilyManagerFactory(entitlementLinkingModule, jVar, jVar2);
    }

    public static FriendsAndFamilyManager provideFriendsAndFamilyManager(EntitlementLinkingModule entitlementLinkingModule, ProxyFactory proxyFactory, FriendsAndFamilyManagerImpl friendsAndFamilyManagerImpl) {
        return (FriendsAndFamilyManager) i.e(entitlementLinkingModule.provideFriendsAndFamilyManager(proxyFactory, friendsAndFamilyManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FriendsAndFamilyManager m162get() {
        return provideFriendsAndFamilyManager(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (FriendsAndFamilyManagerImpl) this.friendsAndFamilyManagerProvider.get());
    }
}
