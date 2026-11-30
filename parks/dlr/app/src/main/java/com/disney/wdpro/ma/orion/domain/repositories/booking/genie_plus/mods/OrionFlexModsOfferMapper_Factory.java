package com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods;

import com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.OrionGuestServiceModelToOrionGuestMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionFlexModsOfferMapper_Factory implements e<OrionFlexModsOfferMapper> {
    private final j<OrionGuestServiceModelToOrionGuestMapper> guestServiceModelToOrionGuestMapperProvider;

    private OrionFlexModsOfferMapper_Factory(j<OrionGuestServiceModelToOrionGuestMapper> jVar) {
        this.guestServiceModelToOrionGuestMapperProvider = jVar;
    }

    public static OrionFlexModsOfferMapper_Factory create(j<OrionGuestServiceModelToOrionGuestMapper> jVar) {
        return new OrionFlexModsOfferMapper_Factory(jVar);
    }

    public static OrionFlexModsOfferMapper newInstance(OrionGuestServiceModelToOrionGuestMapper orionGuestServiceModelToOrionGuestMapper) {
        return new OrionFlexModsOfferMapper(orionGuestServiceModelToOrionGuestMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsOfferMapper m11get() {
        return newInstance((OrionGuestServiceModelToOrionGuestMapper) this.guestServiceModelToOrionGuestMapperProvider.get());
    }
}
