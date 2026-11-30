package com.disney.wdpro.eservices_ui.commons.data.repository;

import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.friendsservices.business.FriendApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class FriendsRepositoryImpl_Factory implements e<FriendsRepositoryImpl> {
    private final j<Executor> executorProvider;
    private final j<FriendApiClient> friendApiProvider;

    private FriendsRepositoryImpl_Factory(j<FriendApiClient> jVar, j<Executor> jVar2) {
        this.friendApiProvider = jVar;
        this.executorProvider = jVar2;
    }

    public static FriendsRepositoryImpl_Factory create(j<FriendApiClient> jVar, j<Executor> jVar2) {
        return new FriendsRepositoryImpl_Factory(jVar, jVar2);
    }

    public static FriendsRepositoryImpl newInstance(FriendApiClient friendApiClient, Executor executor) {
        return new FriendsRepositoryImpl(friendApiClient, executor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FriendsRepositoryImpl m27get() {
        return newInstance((FriendApiClient) this.friendApiProvider.get(), (Executor) this.executorProvider.get());
    }
}
