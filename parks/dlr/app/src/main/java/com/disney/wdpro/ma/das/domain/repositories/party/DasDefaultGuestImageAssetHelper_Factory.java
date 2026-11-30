package com.disney.wdpro.ma.das.domain.repositories.party;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasDefaultGuestImageAssetHelper_Factory implements e<DasDefaultGuestImageAssetHelper> {
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final j<n> parkAppConfigurationProvider;

    private DasDefaultGuestImageAssetHelper_Factory(j<AvatarApiClient> jVar, j<n> jVar2) {
        this.avatarApiClientProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static DasDefaultGuestImageAssetHelper_Factory create(j<AvatarApiClient> jVar, j<n> jVar2) {
        return new DasDefaultGuestImageAssetHelper_Factory(jVar, jVar2);
    }

    public static DasDefaultGuestImageAssetHelper newInstance(AvatarApiClient avatarApiClient, n nVar) {
        return new DasDefaultGuestImageAssetHelper(avatarApiClient, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasDefaultGuestImageAssetHelper m274get() {
        return newInstance((AvatarApiClient) this.avatarApiClientProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
