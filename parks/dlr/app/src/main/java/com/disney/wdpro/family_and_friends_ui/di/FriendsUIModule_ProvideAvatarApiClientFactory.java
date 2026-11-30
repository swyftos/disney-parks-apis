package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.friendsservices.business.AvatarApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FriendsUIModule_ProvideAvatarApiClientFactory implements tk0.e<AvatarApiClient> {
    private final j<AvatarApiClientImpl> implProvider;
    private final FriendsUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private FriendsUIModule_ProvideAvatarApiClientFactory(FriendsUIModule friendsUIModule, j<ProxyFactory> jVar, j<AvatarApiClientImpl> jVar2) {
        this.module = friendsUIModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static FriendsUIModule_ProvideAvatarApiClientFactory create(FriendsUIModule friendsUIModule, j<ProxyFactory> jVar, j<AvatarApiClientImpl> jVar2) {
        return new FriendsUIModule_ProvideAvatarApiClientFactory(friendsUIModule, jVar, jVar2);
    }

    public static AvatarApiClient provideAvatarApiClient(FriendsUIModule friendsUIModule, ProxyFactory proxyFactory, AvatarApiClientImpl avatarApiClientImpl) {
        return (AvatarApiClient) i.e(friendsUIModule.provideAvatarApiClient(proxyFactory, avatarApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvatarApiClient m102get() {
        return provideAvatarApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (AvatarApiClientImpl) this.implProvider.get());
    }
}
