package com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionBasketMapper;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionFlexEntitlementPurchaseRepositoryImpl_Factory implements e<OrionFlexEntitlementPurchaseRepositoryImpl> {
    private final j<OrionVASEaApiClient> apiClientProvider;
    private final j<AuthenticationManager> authManagerProvider;
    private final j<OrionBasketMapper> basketMapperProvider;
    private final j<OrionFlexProductDetailsMapper> productDetailsMapperProvider;

    private OrionFlexEntitlementPurchaseRepositoryImpl_Factory(j<AuthenticationManager> jVar, j<OrionVASEaApiClient> jVar2, j<OrionFlexProductDetailsMapper> jVar3, j<OrionBasketMapper> jVar4) {
        this.authManagerProvider = jVar;
        this.apiClientProvider = jVar2;
        this.productDetailsMapperProvider = jVar3;
        this.basketMapperProvider = jVar4;
    }

    public static OrionFlexEntitlementPurchaseRepositoryImpl_Factory create(j<AuthenticationManager> jVar, j<OrionVASEaApiClient> jVar2, j<OrionFlexProductDetailsMapper> jVar3, j<OrionBasketMapper> jVar4) {
        return new OrionFlexEntitlementPurchaseRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionFlexEntitlementPurchaseRepositoryImpl newInstance(AuthenticationManager authenticationManager, OrionVASEaApiClient orionVASEaApiClient, OrionFlexProductDetailsMapper orionFlexProductDetailsMapper, OrionBasketMapper orionBasketMapper) {
        return new OrionFlexEntitlementPurchaseRepositoryImpl(authenticationManager, orionVASEaApiClient, orionFlexProductDetailsMapper, orionBasketMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexEntitlementPurchaseRepositoryImpl m91get() {
        return newInstance((AuthenticationManager) this.authManagerProvider.get(), (OrionVASEaApiClient) this.apiClientProvider.get(), (OrionFlexProductDetailsMapper) this.productDetailsMapperProvider.get(), (OrionBasketMapper) this.basketMapperProvider.get());
    }
}
