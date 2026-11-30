package com.disney.wdpro.ma.orion.domain.repositories.entitlement;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.entitlement.mapper.OrionEntitlementBookingMapper;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionEntitlementRepositoryImpl_Factory implements e<OrionEntitlementRepositoryImpl> {
    private final j<OrionVASEaApiClient> apiClientProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionEncryptionHelper> encryptionHelperProvider;
    private final j<OrionEntitlementBookingMapper> mapperProvider;

    private OrionEntitlementRepositoryImpl_Factory(j<OrionVASEaApiClient> jVar, j<o> jVar2, j<OrionEntitlementBookingMapper> jVar3, j<OrionEncryptionHelper> jVar4) {
        this.apiClientProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.mapperProvider = jVar3;
        this.encryptionHelperProvider = jVar4;
    }

    public static OrionEntitlementRepositoryImpl_Factory create(j<OrionVASEaApiClient> jVar, j<o> jVar2, j<OrionEntitlementBookingMapper> jVar3, j<OrionEncryptionHelper> jVar4) {
        return new OrionEntitlementRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionEntitlementRepositoryImpl newInstance(OrionVASEaApiClient orionVASEaApiClient, o oVar, OrionEntitlementBookingMapper orionEntitlementBookingMapper, OrionEncryptionHelper orionEncryptionHelper) {
        return new OrionEntitlementRepositoryImpl(orionVASEaApiClient, oVar, orionEntitlementBookingMapper, orionEncryptionHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEntitlementRepositoryImpl m34get() {
        return newInstance((OrionVASEaApiClient) this.apiClientProvider.get(), (o) this.crashHelperProvider.get(), (OrionEntitlementBookingMapper) this.mapperProvider.get(), (OrionEncryptionHelper) this.encryptionHelperProvider.get());
    }
}
