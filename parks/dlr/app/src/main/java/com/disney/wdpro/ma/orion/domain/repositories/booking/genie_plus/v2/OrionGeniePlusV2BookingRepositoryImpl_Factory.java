package com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.v2;

import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGeniePlusV2BookingRepositoryImpl_Factory implements e<OrionGeniePlusV2BookingRepositoryImpl> {
    private final j<OrionVASEaApiClient> clientVASEaApiClientProvider;

    private OrionGeniePlusV2BookingRepositoryImpl_Factory(j<OrionVASEaApiClient> jVar) {
        this.clientVASEaApiClientProvider = jVar;
    }

    public static OrionGeniePlusV2BookingRepositoryImpl_Factory create(j<OrionVASEaApiClient> jVar) {
        return new OrionGeniePlusV2BookingRepositoryImpl_Factory(jVar);
    }

    public static OrionGeniePlusV2BookingRepositoryImpl newInstance(OrionVASEaApiClient orionVASEaApiClient) {
        return new OrionGeniePlusV2BookingRepositoryImpl(orionVASEaApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2BookingRepositoryImpl m13get() {
        return newInstance((OrionVASEaApiClient) this.clientVASEaApiClientProvider.get());
    }
}
