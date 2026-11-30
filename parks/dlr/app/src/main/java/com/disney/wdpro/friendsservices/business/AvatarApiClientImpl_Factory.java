package com.disney.wdpro.friendsservices.business;

import com.disney.wdpro.service.business.UserApiClient;
import tk0.e;
import tk0.j;
import wn.a;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class AvatarApiClientImpl_Factory implements e<AvatarApiClientImpl> {
    private final j<a> avatarDAOProvider;
    private final j<UserApiClient> userApiClientProvider;

    private AvatarApiClientImpl_Factory(j<a> jVar, j<UserApiClient> jVar2) {
        this.avatarDAOProvider = jVar;
        this.userApiClientProvider = jVar2;
    }

    public static AvatarApiClientImpl_Factory create(j<a> jVar, j<UserApiClient> jVar2) {
        return new AvatarApiClientImpl_Factory(jVar, jVar2);
    }

    public static AvatarApiClientImpl newInstance(a aVar, UserApiClient userApiClient) {
        return new AvatarApiClientImpl(aVar, userApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvatarApiClientImpl m7get() {
        return newInstance((a) this.avatarDAOProvider.get(), (UserApiClient) this.userApiClientProvider.get());
    }
}
