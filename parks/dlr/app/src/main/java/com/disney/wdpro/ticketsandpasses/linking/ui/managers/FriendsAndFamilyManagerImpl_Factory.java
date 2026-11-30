package com.disney.wdpro.ticketsandpasses.linking.ui.managers;

import com.disney.wdpro.service.business.FriendsAndFamilyApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class FriendsAndFamilyManagerImpl_Factory implements e<FriendsAndFamilyManagerImpl> {
    private final j<FriendsAndFamilyApiClient> friendsAndFamilyApiClientProvider;

    private FriendsAndFamilyManagerImpl_Factory(j<FriendsAndFamilyApiClient> jVar) {
        this.friendsAndFamilyApiClientProvider = jVar;
    }

    public static FriendsAndFamilyManagerImpl_Factory create(j<FriendsAndFamilyApiClient> jVar) {
        return new FriendsAndFamilyManagerImpl_Factory(jVar);
    }

    public static FriendsAndFamilyManagerImpl newInstance(FriendsAndFamilyApiClient friendsAndFamilyApiClient) {
        return new FriendsAndFamilyManagerImpl(friendsAndFamilyApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FriendsAndFamilyManagerImpl m53get() {
        return newInstance((FriendsAndFamilyApiClient) this.friendsAndFamilyApiClientProvider.get());
    }
}
