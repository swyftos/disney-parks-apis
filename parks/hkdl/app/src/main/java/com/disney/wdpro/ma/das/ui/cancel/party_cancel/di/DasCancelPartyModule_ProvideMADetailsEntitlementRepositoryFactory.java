package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import bl0.a;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.support.itinerary.cache.MADetailsEntitlementRepository;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.MALineEntitlementToEntitlementDetailsMapper;
import dl0.d;
import dl0.e;
import dl0.i;
import dl0.j;
import mw.t;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasCancelPartyModule_ProvideMADetailsEntitlementRepositoryFactory implements e<MADetailsEntitlementRepository> {
    private final j<n> crashHelperProvider;
    private final j<DasDestination> dasDestinationProvider;
    private final j<t> itineraryCacheApiClientProvider;
    private final DasCancelPartyModule module;
    private final j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final j<MALineEntitlementToEntitlementDetailsMapper> responseMapperProvider;

    private DasCancelPartyModule_ProvideMADetailsEntitlementRepositoryFactory(DasCancelPartyModule dasCancelPartyModule, j<DasDestination> jVar, j<t> jVar2, j<MALineEntitlementToEntitlementDetailsMapper> jVar3, j<com.disney.wdpro.commons.n> jVar4, j<n> jVar5) {
        this.module = dasCancelPartyModule;
        this.dasDestinationProvider = jVar;
        this.itineraryCacheApiClientProvider = jVar2;
        this.responseMapperProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static DasCancelPartyModule_ProvideMADetailsEntitlementRepositoryFactory create(DasCancelPartyModule dasCancelPartyModule, j<DasDestination> jVar, j<t> jVar2, j<MALineEntitlementToEntitlementDetailsMapper> jVar3, j<com.disney.wdpro.commons.n> jVar4, j<n> jVar5) {
        return new DasCancelPartyModule_ProvideMADetailsEntitlementRepositoryFactory(dasCancelPartyModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MADetailsEntitlementRepository provideMADetailsEntitlementRepository(DasCancelPartyModule dasCancelPartyModule, DasDestination dasDestination, a<t> aVar, MALineEntitlementToEntitlementDetailsMapper mALineEntitlementToEntitlementDetailsMapper, com.disney.wdpro.commons.n nVar, n nVar2) {
        return (MADetailsEntitlementRepository) i.e(dasCancelPartyModule.provideMADetailsEntitlementRepository(dasDestination, aVar, mALineEntitlementToEntitlementDetailsMapper, nVar, nVar2));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADetailsEntitlementRepository m147get() {
        return provideMADetailsEntitlementRepository(this.module, (DasDestination) this.dasDestinationProvider.get(), d.b(this.itineraryCacheApiClientProvider), (MALineEntitlementToEntitlementDetailsMapper) this.responseMapperProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (n) this.crashHelperProvider.get());
    }
}
