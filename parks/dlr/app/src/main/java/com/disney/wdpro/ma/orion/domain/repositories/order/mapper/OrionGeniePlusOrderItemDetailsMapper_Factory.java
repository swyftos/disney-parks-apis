package com.disney.wdpro.ma.orion.domain.repositories.order.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.OrionGuestServiceModelToOrionGuestMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGeniePlusOrderItemDetailsMapper_Factory implements e<OrionGeniePlusOrderItemDetailsMapper> {
    private final j<OrionGuestServiceModelToOrionGuestMapper> guestsMapperProvider;

    private OrionGeniePlusOrderItemDetailsMapper_Factory(j<OrionGuestServiceModelToOrionGuestMapper> jVar) {
        this.guestsMapperProvider = jVar;
    }

    public static OrionGeniePlusOrderItemDetailsMapper_Factory create(j<OrionGuestServiceModelToOrionGuestMapper> jVar) {
        return new OrionGeniePlusOrderItemDetailsMapper_Factory(jVar);
    }

    public static OrionGeniePlusOrderItemDetailsMapper newInstance(OrionGuestServiceModelToOrionGuestMapper orionGuestServiceModelToOrionGuestMapper) {
        return new OrionGeniePlusOrderItemDetailsMapper(orionGuestServiceModelToOrionGuestMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusOrderItemDetailsMapper m67get() {
        return newInstance((OrionGuestServiceModelToOrionGuestMapper) this.guestsMapperProvider.get());
    }
}
