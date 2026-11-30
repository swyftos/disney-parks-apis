package com.disney.wdpro.ma.orion.ui.party.cancel.di.activity;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.DlrGuestToEntitlementGuestDetailsMapper;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.WdwGuestToEntitlementGuestDetailsMapper;
import com.disney.wdpro.ma.support.itinerary.cache.provider.MAEntitlementGuestDetailsProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionCancelPartyActivityModule_ProvideMAEntitlementGuestDetailsProvider$orion_ui_releaseFactory implements e<MAEntitlementGuestDetailsProvider> {
    private final j<DlrGuestToEntitlementGuestDetailsMapper> dlrGuestMapperProvider;
    private final OrionCancelPartyActivityModule module;
    private final j<n> parkAppConfigurationProvider;
    private final j<WdwGuestToEntitlementGuestDetailsMapper> wdwGuestMapperProvider;

    private OrionCancelPartyActivityModule_ProvideMAEntitlementGuestDetailsProvider$orion_ui_releaseFactory(OrionCancelPartyActivityModule orionCancelPartyActivityModule, j<n> jVar, j<WdwGuestToEntitlementGuestDetailsMapper> jVar2, j<DlrGuestToEntitlementGuestDetailsMapper> jVar3) {
        this.module = orionCancelPartyActivityModule;
        this.parkAppConfigurationProvider = jVar;
        this.wdwGuestMapperProvider = jVar2;
        this.dlrGuestMapperProvider = jVar3;
    }

    public static OrionCancelPartyActivityModule_ProvideMAEntitlementGuestDetailsProvider$orion_ui_releaseFactory create(OrionCancelPartyActivityModule orionCancelPartyActivityModule, j<n> jVar, j<WdwGuestToEntitlementGuestDetailsMapper> jVar2, j<DlrGuestToEntitlementGuestDetailsMapper> jVar3) {
        return new OrionCancelPartyActivityModule_ProvideMAEntitlementGuestDetailsProvider$orion_ui_releaseFactory(orionCancelPartyActivityModule, jVar, jVar2, jVar3);
    }

    public static MAEntitlementGuestDetailsProvider provideMAEntitlementGuestDetailsProvider$orion_ui_release(OrionCancelPartyActivityModule orionCancelPartyActivityModule, n nVar, WdwGuestToEntitlementGuestDetailsMapper wdwGuestToEntitlementGuestDetailsMapper, DlrGuestToEntitlementGuestDetailsMapper dlrGuestToEntitlementGuestDetailsMapper) {
        return (MAEntitlementGuestDetailsProvider) i.e(orionCancelPartyActivityModule.provideMAEntitlementGuestDetailsProvider$orion_ui_release(nVar, wdwGuestToEntitlementGuestDetailsMapper, dlrGuestToEntitlementGuestDetailsMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAEntitlementGuestDetailsProvider m605get() {
        return provideMAEntitlementGuestDetailsProvider$orion_ui_release(this.module, (n) this.parkAppConfigurationProvider.get(), (WdwGuestToEntitlementGuestDetailsMapper) this.wdwGuestMapperProvider.get(), (DlrGuestToEntitlementGuestDetailsMapper) this.dlrGuestMapperProvider.get());
    }
}
