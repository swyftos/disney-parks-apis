package com.disney.wdpro.ma.orion.domain.repositories.pam.payment.v2;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionOrderInformationV2RepositoryImpl_Factory implements e<OrionOrderInformationV2RepositoryImpl> {
    private final j<OrionVASEaApiClient> clientVASEaApiClientProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionOrderWithItemInformationFromOrderWithItemResponseMapper> mapperProvider;

    private OrionOrderInformationV2RepositoryImpl_Factory(j<OrionVASEaApiClient> jVar, j<OrionOrderWithItemInformationFromOrderWithItemResponseMapper> jVar2, j<o> jVar3) {
        this.clientVASEaApiClientProvider = jVar;
        this.mapperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static OrionOrderInformationV2RepositoryImpl_Factory create(j<OrionVASEaApiClient> jVar, j<OrionOrderWithItemInformationFromOrderWithItemResponseMapper> jVar2, j<o> jVar3) {
        return new OrionOrderInformationV2RepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static OrionOrderInformationV2RepositoryImpl newInstance(OrionVASEaApiClient orionVASEaApiClient, OrionOrderWithItemInformationFromOrderWithItemResponseMapper orionOrderWithItemInformationFromOrderWithItemResponseMapper, o oVar) {
        return new OrionOrderInformationV2RepositoryImpl(orionVASEaApiClient, orionOrderWithItemInformationFromOrderWithItemResponseMapper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOrderInformationV2RepositoryImpl m71get() {
        return newInstance((OrionVASEaApiClient) this.clientVASEaApiClientProvider.get(), (OrionOrderWithItemInformationFromOrderWithItemResponseMapper) this.mapperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
