package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.support.itinerary.cache.MADetailsEntitlementRepository;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.MALineEntitlementToEntitlementDetailsMapper;
import sk0.a;
import tk0.d;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasCancelPartyModule_ProvideMADetailsEntitlementRepositoryFactory implements e<MADetailsEntitlementRepository> {
    private final j<o> crashHelperProvider;
    private final j<DasDestination> dasDestinationProvider;
    private final j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final DasCancelPartyModule module;
    private final j<n> parkAppConfigurationProvider;
    private final j<MALineEntitlementToEntitlementDetailsMapper> responseMapperProvider;

    private DasCancelPartyModule_ProvideMADetailsEntitlementRepositoryFactory(DasCancelPartyModule dasCancelPartyModule, j<DasDestination> jVar, j<ItineraryCacheApiClient> jVar2, j<MALineEntitlementToEntitlementDetailsMapper> jVar3, j<n> jVar4, j<o> jVar5) {
        this.module = dasCancelPartyModule;
        this.dasDestinationProvider = jVar;
        this.itineraryCacheApiClientProvider = jVar2;
        this.responseMapperProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static DasCancelPartyModule_ProvideMADetailsEntitlementRepositoryFactory create(DasCancelPartyModule dasCancelPartyModule, j<DasDestination> jVar, j<ItineraryCacheApiClient> jVar2, j<MALineEntitlementToEntitlementDetailsMapper> jVar3, j<n> jVar4, j<o> jVar5) {
        return new DasCancelPartyModule_ProvideMADetailsEntitlementRepositoryFactory(dasCancelPartyModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MADetailsEntitlementRepository provideMADetailsEntitlementRepository(DasCancelPartyModule dasCancelPartyModule, DasDestination dasDestination, a<ItineraryCacheApiClient> aVar, MALineEntitlementToEntitlementDetailsMapper mALineEntitlementToEntitlementDetailsMapper, n nVar, o oVar) {
        return (MADetailsEntitlementRepository) i.e(dasCancelPartyModule.provideMADetailsEntitlementRepository(dasDestination, aVar, mALineEntitlementToEntitlementDetailsMapper, nVar, oVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADetailsEntitlementRepository m109get() {
        return provideMADetailsEntitlementRepository(this.module, (DasDestination) this.dasDestinationProvider.get(), d.c(this.itineraryCacheApiClientProvider), (MALineEntitlementToEntitlementDetailsMapper) this.responseMapperProvider.get(), (n) this.parkAppConfigurationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
