package com.disney.wdpro.ma.detail.domain.repositories.details;

import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma.detail.domain.repositories.details.mappers.SingleEntitlementGuestsResponseToEntitlementDetailsMapper;
import com.disney.wdpro.ma.detail.services.client.MADetailVASApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class DetailsEntitlementRepositoryImpl_Factory implements e<DetailsEntitlementRepositoryImpl> {
    private final j<MADetailVASApiClient> apiClientProvider;
    private final j<f> authManagerProvider;
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final j<SingleEntitlementGuestsResponseToEntitlementDetailsMapper> responseMapperProvider;

    private DetailsEntitlementRepositoryImpl_Factory(j<MADetailVASApiClient> jVar, j<AvatarApiClient> jVar2, j<f> jVar3, j<SingleEntitlementGuestsResponseToEntitlementDetailsMapper> jVar4) {
        this.apiClientProvider = jVar;
        this.avatarApiClientProvider = jVar2;
        this.authManagerProvider = jVar3;
        this.responseMapperProvider = jVar4;
    }

    public static DetailsEntitlementRepositoryImpl_Factory create(j<MADetailVASApiClient> jVar, j<AvatarApiClient> jVar2, j<f> jVar3, j<SingleEntitlementGuestsResponseToEntitlementDetailsMapper> jVar4) {
        return new DetailsEntitlementRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DetailsEntitlementRepositoryImpl newInstance(MADetailVASApiClient mADetailVASApiClient, AvatarApiClient avatarApiClient, f fVar, SingleEntitlementGuestsResponseToEntitlementDetailsMapper singleEntitlementGuestsResponseToEntitlementDetailsMapper) {
        return new DetailsEntitlementRepositoryImpl(mADetailVASApiClient, avatarApiClient, fVar, singleEntitlementGuestsResponseToEntitlementDetailsMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DetailsEntitlementRepositoryImpl m18get() {
        return newInstance((MADetailVASApiClient) this.apiClientProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get(), (f) this.authManagerProvider.get(), (SingleEntitlementGuestsResponseToEntitlementDetailsMapper) this.responseMapperProvider.get());
    }
}
