package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.friendsservices.business.FriendApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FriendsUIModule_ProvideFriendApiClientFactory implements tk0.e<FriendApiClient> {
    private final j<FriendApiClientImpl> implProvider;
    private final FriendsUIModule module;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<ProxyFactory> proxyFactoryProvider;

    private FriendsUIModule_ProvideFriendApiClientFactory(FriendsUIModule friendsUIModule, j<ProxyFactory> jVar, j<FriendApiClientImpl> jVar2, j<ProfileConfiguration> jVar3) {
        this.module = friendsUIModule;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
        this.profileConfigurationProvider = jVar3;
    }

    public static FriendsUIModule_ProvideFriendApiClientFactory create(FriendsUIModule friendsUIModule, j<ProxyFactory> jVar, j<FriendApiClientImpl> jVar2, j<ProfileConfiguration> jVar3) {
        return new FriendsUIModule_ProvideFriendApiClientFactory(friendsUIModule, jVar, jVar2, jVar3);
    }

    public static FriendApiClient provideFriendApiClient(FriendsUIModule friendsUIModule, ProxyFactory proxyFactory, FriendApiClientImpl friendApiClientImpl, ProfileConfiguration profileConfiguration) {
        return (FriendApiClient) i.e(friendsUIModule.provideFriendApiClient(proxyFactory, friendApiClientImpl, profileConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FriendApiClient m104get() {
        return provideFriendApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (FriendApiClientImpl) this.implProvider.get(), (ProfileConfiguration) this.profileConfigurationProvider.get());
    }
}
