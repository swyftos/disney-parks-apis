package com.disney.wdpro.eservices_ui.olci.manager;

import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class AvatarManagerImpl_Factory implements e<AvatarManagerImpl> {
    private final j<AvatarApiClient> avatarApiClientProvider;

    private AvatarManagerImpl_Factory(j<AvatarApiClient> jVar) {
        this.avatarApiClientProvider = jVar;
    }

    public static AvatarManagerImpl_Factory create(j<AvatarApiClient> jVar) {
        return new AvatarManagerImpl_Factory(jVar);
    }

    public static AvatarManagerImpl newInstance(AvatarApiClient avatarApiClient) {
        return new AvatarManagerImpl(avatarApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvatarManagerImpl m246get() {
        return newInstance((AvatarApiClient) this.avatarApiClientProvider.get());
    }
}
