package com.disney.wdpro.ma.orion.domain.repositories.eligibility;

import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionDefaultImageAssetHelper_Factory implements e<OrionDefaultImageAssetHelper> {
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final j<OrionDestination> orionDestinationProvider;

    private OrionDefaultImageAssetHelper_Factory(j<AvatarApiClient> jVar, j<OrionDestination> jVar2) {
        this.avatarApiClientProvider = jVar;
        this.orionDestinationProvider = jVar2;
    }

    public static OrionDefaultImageAssetHelper_Factory create(j<AvatarApiClient> jVar, j<OrionDestination> jVar2) {
        return new OrionDefaultImageAssetHelper_Factory(jVar, jVar2);
    }

    public static OrionDefaultImageAssetHelper newInstance(AvatarApiClient avatarApiClient, OrionDestination orionDestination) {
        return new OrionDefaultImageAssetHelper(avatarApiClient, orionDestination);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDefaultImageAssetHelper m26get() {
        return newInstance((AvatarApiClient) this.avatarApiClientProvider.get(), (OrionDestination) this.orionDestinationProvider.get());
    }
}
