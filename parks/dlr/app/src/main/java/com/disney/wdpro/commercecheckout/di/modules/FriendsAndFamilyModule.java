package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.business.FriendsAndFamilyApiClient;
import com.disney.wdpro.service.business.FriendsAndFamilyApiClientImpl;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class FriendsAndFamilyModule {
    @Singleton
    protected FriendsAndFamilyApiClient provideFriendsAndFamilyApiClient(ProxyFactory proxyFactory, FriendsAndFamilyApiClientImpl friendsAndFamilyApiClientImpl) {
        return (FriendsAndFamilyApiClient) proxyFactory.createProxy(friendsAndFamilyApiClientImpl);
    }
}
