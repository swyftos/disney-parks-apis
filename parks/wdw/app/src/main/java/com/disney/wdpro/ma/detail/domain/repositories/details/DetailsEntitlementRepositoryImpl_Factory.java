package com.disney.wdpro.ma.detail.domain.repositories.details;

import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.detail.domain.repositories.details.mappers.SingleEntitlementGuestsResponseToEntitlementDetailsMapper;
import com.disney.wdpro.ma.detail.services.client.MADetailVASApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes8.dex */
public final class DetailsEntitlementRepositoryImpl_Factory implements e<DetailsEntitlementRepositoryImpl> {
    private final j<MADetailVASApiClient> apiClientProvider;
    private final j<AuthenticationManager> authManagerProvider;
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final j<SingleEntitlementGuestsResponseToEntitlementDetailsMapper> responseMapperProvider;

    private DetailsEntitlementRepositoryImpl_Factory(j<MADetailVASApiClient> jVar, j<AvatarApiClient> jVar2, j<AuthenticationManager> jVar3, j<SingleEntitlementGuestsResponseToEntitlementDetailsMapper> jVar4) {
        this.apiClientProvider = jVar;
        this.avatarApiClientProvider = jVar2;
        this.authManagerProvider = jVar3;
        this.responseMapperProvider = jVar4;
    }

    public static DetailsEntitlementRepositoryImpl_Factory create(j<MADetailVASApiClient> jVar, j<AvatarApiClient> jVar2, j<AuthenticationManager> jVar3, j<SingleEntitlementGuestsResponseToEntitlementDetailsMapper> jVar4) {
        return new DetailsEntitlementRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DetailsEntitlementRepositoryImpl newInstance(MADetailVASApiClient mADetailVASApiClient, AvatarApiClient avatarApiClient, AuthenticationManager authenticationManager, SingleEntitlementGuestsResponseToEntitlementDetailsMapper singleEntitlementGuestsResponseToEntitlementDetailsMapper) {
        return new DetailsEntitlementRepositoryImpl(mADetailVASApiClient, avatarApiClient, authenticationManager, singleEntitlementGuestsResponseToEntitlementDetailsMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DetailsEntitlementRepositoryImpl m18get() {
        return newInstance((MADetailVASApiClient) this.apiClientProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get(), (AuthenticationManager) this.authManagerProvider.get(), (SingleEntitlementGuestsResponseToEntitlementDetailsMapper) this.responseMapperProvider.get());
    }
}
