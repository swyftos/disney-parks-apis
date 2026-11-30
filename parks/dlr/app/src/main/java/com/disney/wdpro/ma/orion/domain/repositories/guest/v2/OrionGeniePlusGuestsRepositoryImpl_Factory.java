package com.disney.wdpro.ma.orion.domain.repositories.guest.v2;

import com.disney.wdpro.ma.orion.domain.repositories.guest.v2.mapper.GuestsResponseToOrionGuestsV2Mapper;
import com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResource;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGeniePlusGuestsRepositoryImpl_Factory implements e<OrionGeniePlusGuestsRepositoryImpl> {
    private final j<GenieResource> genieResourceProvider;
    private final j<GuestsResponseToOrionGuestsV2Mapper> mapperProvider;

    private OrionGeniePlusGuestsRepositoryImpl_Factory(j<GenieResource> jVar, j<GuestsResponseToOrionGuestsV2Mapper> jVar2) {
        this.genieResourceProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static OrionGeniePlusGuestsRepositoryImpl_Factory create(j<GenieResource> jVar, j<GuestsResponseToOrionGuestsV2Mapper> jVar2) {
        return new OrionGeniePlusGuestsRepositoryImpl_Factory(jVar, jVar2);
    }

    public static OrionGeniePlusGuestsRepositoryImpl newInstance(GenieResource genieResource, GuestsResponseToOrionGuestsV2Mapper guestsResponseToOrionGuestsV2Mapper) {
        return new OrionGeniePlusGuestsRepositoryImpl(genieResource, guestsResponseToOrionGuestsV2Mapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusGuestsRepositoryImpl m53get() {
        return newInstance((GenieResource) this.genieResourceProvider.get(), (GuestsResponseToOrionGuestsV2Mapper) this.mapperProvider.get());
    }
}
