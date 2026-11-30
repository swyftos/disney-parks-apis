package com.disney.wdpro.ma.detail.domain.repositories.details.mappers;

import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes8.dex */
public final class WdwGuestToEntitlementGuestDetailsMapper_Factory implements e<WdwGuestToEntitlementGuestDetailsMapper> {
    private final j<AvatarApiClient> avatarApiClientProvider;

    private WdwGuestToEntitlementGuestDetailsMapper_Factory(j<AvatarApiClient> jVar) {
        this.avatarApiClientProvider = jVar;
    }

    public static WdwGuestToEntitlementGuestDetailsMapper_Factory create(j<AvatarApiClient> jVar) {
        return new WdwGuestToEntitlementGuestDetailsMapper_Factory(jVar);
    }

    public static WdwGuestToEntitlementGuestDetailsMapper newInstance(AvatarApiClient avatarApiClient) {
        return new WdwGuestToEntitlementGuestDetailsMapper(avatarApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WdwGuestToEntitlementGuestDetailsMapper m25get() {
        return newInstance((AvatarApiClient) this.avatarApiClientProvider.get());
    }
}
