package com.disney.wdpro.ma.orion.domain.repositories.availability;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionAvailabilityRepositoryImpl_Factory implements e<OrionAvailabilityRepositoryImpl> {
    private final j<OrionVASEaApiClient> apiClientProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionProductAvailabilityMapper> mapperProvider;

    private OrionAvailabilityRepositoryImpl_Factory(j<OrionVASEaApiClient> jVar, j<o> jVar2, j<OrionProductAvailabilityMapper> jVar3) {
        this.apiClientProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.mapperProvider = jVar3;
    }

    public static OrionAvailabilityRepositoryImpl_Factory create(j<OrionVASEaApiClient> jVar, j<o> jVar2, j<OrionProductAvailabilityMapper> jVar3) {
        return new OrionAvailabilityRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static OrionAvailabilityRepositoryImpl newInstance(OrionVASEaApiClient orionVASEaApiClient, o oVar, OrionProductAvailabilityMapper orionProductAvailabilityMapper) {
        return new OrionAvailabilityRepositoryImpl(orionVASEaApiClient, oVar, orionProductAvailabilityMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionAvailabilityRepositoryImpl m3get() {
        return newInstance((OrionVASEaApiClient) this.apiClientProvider.get(), (o) this.crashHelperProvider.get(), (OrionProductAvailabilityMapper) this.mapperProvider.get());
    }
}
