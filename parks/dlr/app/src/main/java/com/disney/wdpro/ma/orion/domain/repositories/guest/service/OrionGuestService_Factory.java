package com.disney.wdpro.ma.orion.domain.repositories.guest.service;

import com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.GuestsResponseToOrionGuestsMapper;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGuestService_Factory implements e<OrionGuestService> {
    private final j<OrionVASEaApiClient> apiClientProvider;
    private final j<GuestsResponseToOrionGuestsMapper> responseMapperProvider;

    private OrionGuestService_Factory(j<OrionVASEaApiClient> jVar, j<GuestsResponseToOrionGuestsMapper> jVar2) {
        this.apiClientProvider = jVar;
        this.responseMapperProvider = jVar2;
    }

    public static OrionGuestService_Factory create(j<OrionVASEaApiClient> jVar, j<GuestsResponseToOrionGuestsMapper> jVar2) {
        return new OrionGuestService_Factory(jVar, jVar2);
    }

    public static OrionGuestService newInstance(OrionVASEaApiClient orionVASEaApiClient, GuestsResponseToOrionGuestsMapper guestsResponseToOrionGuestsMapper) {
        return new OrionGuestService(orionVASEaApiClient, guestsResponseToOrionGuestsMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestService m50get() {
        return newInstance((OrionVASEaApiClient) this.apiClientProvider.get(), (GuestsResponseToOrionGuestsMapper) this.responseMapperProvider.get());
    }
}
