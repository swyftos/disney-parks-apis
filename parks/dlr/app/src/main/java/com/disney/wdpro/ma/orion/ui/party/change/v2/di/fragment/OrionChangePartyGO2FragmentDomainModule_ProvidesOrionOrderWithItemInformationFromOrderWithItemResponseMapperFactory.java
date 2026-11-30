package com.disney.wdpro.ma.orion.ui.party.change.v2.di.fragment;

import com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.OrionGuestServiceModelToOrionGuestMapper;
import com.disney.wdpro.ma.orion.domain.repositories.payment.v2.OrionOrderWithItemInformationFromOrderWithItemResponseMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyGO2FragmentDomainModule_ProvidesOrionOrderWithItemInformationFromOrderWithItemResponseMapperFactory implements e<OrionOrderWithItemInformationFromOrderWithItemResponseMapper> {
    private final j<OrionGuestServiceModelToOrionGuestMapper> guestMapperProvider;
    private final OrionChangePartyGO2FragmentDomainModule module;

    private OrionChangePartyGO2FragmentDomainModule_ProvidesOrionOrderWithItemInformationFromOrderWithItemResponseMapperFactory(OrionChangePartyGO2FragmentDomainModule orionChangePartyGO2FragmentDomainModule, j<OrionGuestServiceModelToOrionGuestMapper> jVar) {
        this.module = orionChangePartyGO2FragmentDomainModule;
        this.guestMapperProvider = jVar;
    }

    public static OrionChangePartyGO2FragmentDomainModule_ProvidesOrionOrderWithItemInformationFromOrderWithItemResponseMapperFactory create(OrionChangePartyGO2FragmentDomainModule orionChangePartyGO2FragmentDomainModule, j<OrionGuestServiceModelToOrionGuestMapper> jVar) {
        return new OrionChangePartyGO2FragmentDomainModule_ProvidesOrionOrderWithItemInformationFromOrderWithItemResponseMapperFactory(orionChangePartyGO2FragmentDomainModule, jVar);
    }

    public static OrionOrderWithItemInformationFromOrderWithItemResponseMapper providesOrionOrderWithItemInformationFromOrderWithItemResponseMapper(OrionChangePartyGO2FragmentDomainModule orionChangePartyGO2FragmentDomainModule, OrionGuestServiceModelToOrionGuestMapper orionGuestServiceModelToOrionGuestMapper) {
        return (OrionOrderWithItemInformationFromOrderWithItemResponseMapper) i.e(orionChangePartyGO2FragmentDomainModule.providesOrionOrderWithItemInformationFromOrderWithItemResponseMapper(orionGuestServiceModelToOrionGuestMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOrderWithItemInformationFromOrderWithItemResponseMapper m641get() {
        return providesOrionOrderWithItemInformationFromOrderWithItemResponseMapper(this.module, (OrionGuestServiceModelToOrionGuestMapper) this.guestMapperProvider.get());
    }
}
