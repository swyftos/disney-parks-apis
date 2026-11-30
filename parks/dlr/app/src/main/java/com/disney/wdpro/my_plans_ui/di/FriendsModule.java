package com.disney.wdpro.my_plans_ui.di;

import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.friendsservices.business.AvatarApiClientImpl;
import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.friendsservices.business.FriendApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class FriendsModule {
    @Singleton
    public AvatarApiClient provideAvatarApiClient(ProxyFactory proxyFactory, AvatarApiClientImpl avatarApiClientImpl) {
        return (AvatarApiClient) proxyFactory.createProxy(avatarApiClientImpl);
    }

    @Singleton
    public FriendApiClient provideFriendApiClient(ProxyFactory proxyFactory, FriendApiClientImpl friendApiClientImpl) {
        return (FriendApiClient) proxyFactory.createProxy(friendApiClientImpl);
    }
}
