package com.disney.wdpro.my_plans_ui.di;

import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.friendsservices.business.AvatarApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class FriendsModule_ProvideAvatarApiClientFactory implements tk0.e<AvatarApiClient> {
    private final j<AvatarApiClientImpl> avatarApiClientProvider;
    private final FriendsModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private FriendsModule_ProvideAvatarApiClientFactory(FriendsModule friendsModule, j<ProxyFactory> jVar, j<AvatarApiClientImpl> jVar2) {
        this.module = friendsModule;
        this.proxyFactoryProvider = jVar;
        this.avatarApiClientProvider = jVar2;
    }

    public static FriendsModule_ProvideAvatarApiClientFactory create(FriendsModule friendsModule, j<ProxyFactory> jVar, j<AvatarApiClientImpl> jVar2) {
        return new FriendsModule_ProvideAvatarApiClientFactory(friendsModule, jVar, jVar2);
    }

    public static AvatarApiClient provideAvatarApiClient(FriendsModule friendsModule, ProxyFactory proxyFactory, AvatarApiClientImpl avatarApiClientImpl) {
        return (AvatarApiClient) i.e(friendsModule.provideAvatarApiClient(proxyFactory, avatarApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvatarApiClient m248get() {
        return provideAvatarApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (AvatarApiClientImpl) this.avatarApiClientProvider.get());
    }
}
