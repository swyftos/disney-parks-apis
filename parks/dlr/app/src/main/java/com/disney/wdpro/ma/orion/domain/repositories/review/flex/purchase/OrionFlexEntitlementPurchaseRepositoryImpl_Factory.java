package com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionBasketMapper;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionFlexEntitlementPurchaseRepositoryImpl_Factory implements e<OrionFlexEntitlementPurchaseRepositoryImpl> {
    private final j<OrionVASEaApiClient> apiClientProvider;
    private final j<f> authManagerProvider;
    private final j<OrionBasketMapper> basketMapperProvider;
    private final j<OrionFlexProductDetailsMapper> productDetailsMapperProvider;

    private OrionFlexEntitlementPurchaseRepositoryImpl_Factory(j<f> jVar, j<OrionVASEaApiClient> jVar2, j<OrionFlexProductDetailsMapper> jVar3, j<OrionBasketMapper> jVar4) {
        this.authManagerProvider = jVar;
        this.apiClientProvider = jVar2;
        this.productDetailsMapperProvider = jVar3;
        this.basketMapperProvider = jVar4;
    }

    public static OrionFlexEntitlementPurchaseRepositoryImpl_Factory create(j<f> jVar, j<OrionVASEaApiClient> jVar2, j<OrionFlexProductDetailsMapper> jVar3, j<OrionBasketMapper> jVar4) {
        return new OrionFlexEntitlementPurchaseRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionFlexEntitlementPurchaseRepositoryImpl newInstance(f fVar, OrionVASEaApiClient orionVASEaApiClient, OrionFlexProductDetailsMapper orionFlexProductDetailsMapper, OrionBasketMapper orionBasketMapper) {
        return new OrionFlexEntitlementPurchaseRepositoryImpl(fVar, orionVASEaApiClient, orionFlexProductDetailsMapper, orionBasketMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexEntitlementPurchaseRepositoryImpl m91get() {
        return newInstance((f) this.authManagerProvider.get(), (OrionVASEaApiClient) this.apiClientProvider.get(), (OrionFlexProductDetailsMapper) this.productDetailsMapperProvider.get(), (OrionBasketMapper) this.basketMapperProvider.get());
    }
}
