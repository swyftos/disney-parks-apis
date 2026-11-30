package com.disney.wdpro.ma.orion.domain.repositories.guest.v2.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.OrionGuestServiceModelToOrionGuestMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class GuestsResponseToOrionGuestsV2Mapper_Factory implements e<GuestsResponseToOrionGuestsV2Mapper> {
    private final j<OrionGuestServiceModelToOrionGuestMapper> guestModelMapperProvider;

    private GuestsResponseToOrionGuestsV2Mapper_Factory(j<OrionGuestServiceModelToOrionGuestMapper> jVar) {
        this.guestModelMapperProvider = jVar;
    }

    public static GuestsResponseToOrionGuestsV2Mapper_Factory create(j<OrionGuestServiceModelToOrionGuestMapper> jVar) {
        return new GuestsResponseToOrionGuestsV2Mapper_Factory(jVar);
    }

    public static GuestsResponseToOrionGuestsV2Mapper newInstance(OrionGuestServiceModelToOrionGuestMapper orionGuestServiceModelToOrionGuestMapper) {
        return new GuestsResponseToOrionGuestsV2Mapper(orionGuestServiceModelToOrionGuestMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestsResponseToOrionGuestsV2Mapper m55get() {
        return newInstance((OrionGuestServiceModelToOrionGuestMapper) this.guestModelMapperProvider.get());
    }
}
