package com.disney.wdpro.ma.orion.domain.repositories.pam.payment.v2;

import com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.OrionGuestServiceModelToOrionGuestMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionOrderWithItemInformationFromOrderWithItemResponseMapper_Factory implements e<OrionOrderWithItemInformationFromOrderWithItemResponseMapper> {
    private final j<OrionGuestServiceModelToOrionGuestMapper> guestMapperProvider;

    private OrionOrderWithItemInformationFromOrderWithItemResponseMapper_Factory(j<OrionGuestServiceModelToOrionGuestMapper> jVar) {
        this.guestMapperProvider = jVar;
    }

    public static OrionOrderWithItemInformationFromOrderWithItemResponseMapper_Factory create(j<OrionGuestServiceModelToOrionGuestMapper> jVar) {
        return new OrionOrderWithItemInformationFromOrderWithItemResponseMapper_Factory(jVar);
    }

    public static OrionOrderWithItemInformationFromOrderWithItemResponseMapper newInstance(OrionGuestServiceModelToOrionGuestMapper orionGuestServiceModelToOrionGuestMapper) {
        return new OrionOrderWithItemInformationFromOrderWithItemResponseMapper(orionGuestServiceModelToOrionGuestMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOrderWithItemInformationFromOrderWithItemResponseMapper m72get() {
        return newInstance((OrionGuestServiceModelToOrionGuestMapper) this.guestMapperProvider.get());
    }
}
