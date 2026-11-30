package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.guest;

import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class AvatarRemoteDataSourceImpl_Factory implements e<AvatarRemoteDataSourceImpl> {
    private final j<AvatarApiClient> avatarApiClientProvider;

    private AvatarRemoteDataSourceImpl_Factory(j<AvatarApiClient> jVar) {
        this.avatarApiClientProvider = jVar;
    }

    public static AvatarRemoteDataSourceImpl_Factory create(j<AvatarApiClient> jVar) {
        return new AvatarRemoteDataSourceImpl_Factory(jVar);
    }

    public static AvatarRemoteDataSourceImpl newInstance(AvatarApiClient avatarApiClient) {
        return new AvatarRemoteDataSourceImpl(avatarApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvatarRemoteDataSourceImpl m156get() {
        return newInstance((AvatarApiClient) this.avatarApiClientProvider.get());
    }
}
