package com.disney.wdpro.ma.orion.ui.party.cancel.di.activity;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.ma.support.itinerary.cache.MADetailsEntitlementRepository;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.MALineEntitlementToEntitlementDetailsMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionCancelPartyActivityModule_ProvideMADetailsEntitlementRepository$orion_ui_releaseFactory implements e<MADetailsEntitlementRepository> {
    private final j<o> crashHelperProvider;
    private final j<ItineraryCacheApiClient> itineraryCacheApiClientProvider;
    private final OrionCancelPartyActivityModule module;
    private final j<n> parkAppConfigurationProvider;
    private final j<MALineEntitlementToEntitlementDetailsMapper> responseMapperProvider;

    private OrionCancelPartyActivityModule_ProvideMADetailsEntitlementRepository$orion_ui_releaseFactory(OrionCancelPartyActivityModule orionCancelPartyActivityModule, j<ItineraryCacheApiClient> jVar, j<MALineEntitlementToEntitlementDetailsMapper> jVar2, j<n> jVar3, j<o> jVar4) {
        this.module = orionCancelPartyActivityModule;
        this.itineraryCacheApiClientProvider = jVar;
        this.responseMapperProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static OrionCancelPartyActivityModule_ProvideMADetailsEntitlementRepository$orion_ui_releaseFactory create(OrionCancelPartyActivityModule orionCancelPartyActivityModule, j<ItineraryCacheApiClient> jVar, j<MALineEntitlementToEntitlementDetailsMapper> jVar2, j<n> jVar3, j<o> jVar4) {
        return new OrionCancelPartyActivityModule_ProvideMADetailsEntitlementRepository$orion_ui_releaseFactory(orionCancelPartyActivityModule, jVar, jVar2, jVar3, jVar4);
    }

    public static MADetailsEntitlementRepository provideMADetailsEntitlementRepository$orion_ui_release(OrionCancelPartyActivityModule orionCancelPartyActivityModule, ItineraryCacheApiClient itineraryCacheApiClient, MALineEntitlementToEntitlementDetailsMapper mALineEntitlementToEntitlementDetailsMapper, n nVar, o oVar) {
        return (MADetailsEntitlementRepository) i.e(orionCancelPartyActivityModule.provideMADetailsEntitlementRepository$orion_ui_release(itineraryCacheApiClient, mALineEntitlementToEntitlementDetailsMapper, nVar, oVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADetailsEntitlementRepository m604get() {
        return provideMADetailsEntitlementRepository$orion_ui_release(this.module, (ItineraryCacheApiClient) this.itineraryCacheApiClientProvider.get(), (MALineEntitlementToEntitlementDetailsMapper) this.responseMapperProvider.get(), (n) this.parkAppConfigurationProvider.get(), (o) this.crashHelperProvider.get());
    }
}
