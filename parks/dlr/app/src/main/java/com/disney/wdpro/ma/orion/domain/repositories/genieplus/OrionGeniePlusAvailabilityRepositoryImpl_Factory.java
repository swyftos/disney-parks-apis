package com.disney.wdpro.ma.orion.domain.repositories.genieplus;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.mapper.OrionGeniePlusAvailabilityMapper;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.mapper.OrionGeniePlusAvailableDatesMapper;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGeniePlusAvailabilityRepositoryImpl_Factory implements e<OrionGeniePlusAvailabilityRepositoryImpl> {
    private final j<OrionVASEaApiClient> apiClientProvider;
    private final j<OrionGeniePlusAvailableDatesMapper> availableDatesMapperProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionGeniePlusAvailabilityMapper> mapperProvider;

    private OrionGeniePlusAvailabilityRepositoryImpl_Factory(j<OrionVASEaApiClient> jVar, j<o> jVar2, j<OrionGeniePlusAvailabilityMapper> jVar3, j<OrionGeniePlusAvailableDatesMapper> jVar4) {
        this.apiClientProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.mapperProvider = jVar3;
        this.availableDatesMapperProvider = jVar4;
    }

    public static OrionGeniePlusAvailabilityRepositoryImpl_Factory create(j<OrionVASEaApiClient> jVar, j<o> jVar2, j<OrionGeniePlusAvailabilityMapper> jVar3, j<OrionGeniePlusAvailableDatesMapper> jVar4) {
        return new OrionGeniePlusAvailabilityRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionGeniePlusAvailabilityRepositoryImpl newInstance(OrionVASEaApiClient orionVASEaApiClient, o oVar, OrionGeniePlusAvailabilityMapper orionGeniePlusAvailabilityMapper, OrionGeniePlusAvailableDatesMapper orionGeniePlusAvailableDatesMapper) {
        return new OrionGeniePlusAvailabilityRepositoryImpl(orionVASEaApiClient, oVar, orionGeniePlusAvailabilityMapper, orionGeniePlusAvailableDatesMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusAvailabilityRepositoryImpl m37get() {
        return newInstance((OrionVASEaApiClient) this.apiClientProvider.get(), (o) this.crashHelperProvider.get(), (OrionGeniePlusAvailabilityMapper) this.mapperProvider.get(), (OrionGeniePlusAvailableDatesMapper) this.availableDatesMapperProvider.get());
    }
}
