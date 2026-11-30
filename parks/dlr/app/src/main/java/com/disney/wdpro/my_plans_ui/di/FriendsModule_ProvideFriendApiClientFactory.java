package com.disney.wdpro.my_plans_ui.di;

import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.friendsservices.business.FriendApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class FriendsModule_ProvideFriendApiClientFactory implements tk0.e<FriendApiClient> {
    private final j<FriendApiClientImpl> friendApiClientProvider;
    private final FriendsModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private FriendsModule_ProvideFriendApiClientFactory(FriendsModule friendsModule, j<ProxyFactory> jVar, j<FriendApiClientImpl> jVar2) {
        this.module = friendsModule;
        this.proxyFactoryProvider = jVar;
        this.friendApiClientProvider = jVar2;
    }

    public static FriendsModule_ProvideFriendApiClientFactory create(FriendsModule friendsModule, j<ProxyFactory> jVar, j<FriendApiClientImpl> jVar2) {
        return new FriendsModule_ProvideFriendApiClientFactory(friendsModule, jVar, jVar2);
    }

    public static FriendApiClient provideFriendApiClient(FriendsModule friendsModule, ProxyFactory proxyFactory, FriendApiClientImpl friendApiClientImpl) {
        return (FriendApiClient) i.e(friendsModule.provideFriendApiClient(proxyFactory, friendApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FriendApiClient m249get() {
        return provideFriendApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (FriendApiClientImpl) this.friendApiClientProvider.get());
    }
}
