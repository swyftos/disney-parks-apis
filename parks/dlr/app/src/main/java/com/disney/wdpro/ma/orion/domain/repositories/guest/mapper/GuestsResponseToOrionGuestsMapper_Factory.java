package com.disney.wdpro.ma.orion.domain.repositories.guest.mapper;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class GuestsResponseToOrionGuestsMapper_Factory implements e<GuestsResponseToOrionGuestsMapper> {
    private final j<OrionGuestServiceModelToOrionGuestMapper> guestModelMapperProvider;

    private GuestsResponseToOrionGuestsMapper_Factory(j<OrionGuestServiceModelToOrionGuestMapper> jVar) {
        this.guestModelMapperProvider = jVar;
    }

    public static GuestsResponseToOrionGuestsMapper_Factory create(j<OrionGuestServiceModelToOrionGuestMapper> jVar) {
        return new GuestsResponseToOrionGuestsMapper_Factory(jVar);
    }

    public static GuestsResponseToOrionGuestsMapper newInstance(OrionGuestServiceModelToOrionGuestMapper orionGuestServiceModelToOrionGuestMapper) {
        return new GuestsResponseToOrionGuestsMapper(orionGuestServiceModelToOrionGuestMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestsResponseToOrionGuestsMapper m47get() {
        return newInstance((OrionGuestServiceModelToOrionGuestMapper) this.guestModelMapperProvider.get());
    }
}
