package com.disney.wdpro.ma.orion.domain.repositories.offer;

import com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.OrionGuestServiceModelToOrionGuestMapper;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionOfferMapper_Factory implements e<OrionOfferMapper> {
    private final j<OrionGuestServiceModelToOrionGuestMapper> guestServiceModelToOrionGuestMapperProvider;

    private OrionOfferMapper_Factory(j<OrionGuestServiceModelToOrionGuestMapper> jVar) {
        this.guestServiceModelToOrionGuestMapperProvider = jVar;
    }

    public static OrionOfferMapper_Factory create(j<OrionGuestServiceModelToOrionGuestMapper> jVar) {
        return new OrionOfferMapper_Factory(jVar);
    }

    public static OrionOfferMapper newInstance(OrionGuestServiceModelToOrionGuestMapper orionGuestServiceModelToOrionGuestMapper) {
        return new OrionOfferMapper(orionGuestServiceModelToOrionGuestMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOfferMapper m62get() {
        return newInstance((OrionGuestServiceModelToOrionGuestMapper) this.guestServiceModelToOrionGuestMapperProvider.get());
    }
}
