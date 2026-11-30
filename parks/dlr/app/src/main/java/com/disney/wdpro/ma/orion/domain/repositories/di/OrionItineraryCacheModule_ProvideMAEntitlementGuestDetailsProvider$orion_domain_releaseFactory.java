package com.disney.wdpro.ma.orion.domain.repositories.di;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.DlrGuestToEntitlementGuestDetailsMapper;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.WdwGuestToEntitlementGuestDetailsMapper;
import com.disney.wdpro.ma.support.itinerary.cache.provider.MAEntitlementGuestDetailsProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionItineraryCacheModule_ProvideMAEntitlementGuestDetailsProvider$orion_domain_releaseFactory implements e<MAEntitlementGuestDetailsProvider> {
    private final j<DlrGuestToEntitlementGuestDetailsMapper> dlrGuestMapperProvider;
    private final OrionItineraryCacheModule module;
    private final j<n> parkAppConfigurationProvider;
    private final j<WdwGuestToEntitlementGuestDetailsMapper> wdwGuestMapperProvider;

    private OrionItineraryCacheModule_ProvideMAEntitlementGuestDetailsProvider$orion_domain_releaseFactory(OrionItineraryCacheModule orionItineraryCacheModule, j<n> jVar, j<WdwGuestToEntitlementGuestDetailsMapper> jVar2, j<DlrGuestToEntitlementGuestDetailsMapper> jVar3) {
        this.module = orionItineraryCacheModule;
        this.parkAppConfigurationProvider = jVar;
        this.wdwGuestMapperProvider = jVar2;
        this.dlrGuestMapperProvider = jVar3;
    }

    public static OrionItineraryCacheModule_ProvideMAEntitlementGuestDetailsProvider$orion_domain_releaseFactory create(OrionItineraryCacheModule orionItineraryCacheModule, j<n> jVar, j<WdwGuestToEntitlementGuestDetailsMapper> jVar2, j<DlrGuestToEntitlementGuestDetailsMapper> jVar3) {
        return new OrionItineraryCacheModule_ProvideMAEntitlementGuestDetailsProvider$orion_domain_releaseFactory(orionItineraryCacheModule, jVar, jVar2, jVar3);
    }

    public static MAEntitlementGuestDetailsProvider provideMAEntitlementGuestDetailsProvider$orion_domain_release(OrionItineraryCacheModule orionItineraryCacheModule, n nVar, WdwGuestToEntitlementGuestDetailsMapper wdwGuestToEntitlementGuestDetailsMapper, DlrGuestToEntitlementGuestDetailsMapper dlrGuestToEntitlementGuestDetailsMapper) {
        return (MAEntitlementGuestDetailsProvider) i.e(orionItineraryCacheModule.provideMAEntitlementGuestDetailsProvider$orion_domain_release(nVar, wdwGuestToEntitlementGuestDetailsMapper, dlrGuestToEntitlementGuestDetailsMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAEntitlementGuestDetailsProvider m24get() {
        return provideMAEntitlementGuestDetailsProvider$orion_domain_release(this.module, (n) this.parkAppConfigurationProvider.get(), (WdwGuestToEntitlementGuestDetailsMapper) this.wdwGuestMapperProvider.get(), (DlrGuestToEntitlementGuestDetailsMapper) this.dlrGuestMapperProvider.get());
    }
}
