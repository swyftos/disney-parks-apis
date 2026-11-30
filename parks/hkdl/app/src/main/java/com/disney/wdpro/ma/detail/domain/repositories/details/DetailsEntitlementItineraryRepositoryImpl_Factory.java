package com.disney.wdpro.ma.detail.domain.repositories.details;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.detail.domain.repositories.details.mappers.itinerary.LineEntitlementToEntitlementDetailsMapper;
import dl0.e;
import dl0.j;
import mw.t;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class DetailsEntitlementItineraryRepositoryImpl_Factory implements e<DetailsEntitlementItineraryRepositoryImpl> {
    private final j<t> itineraryCacheApiClientProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<LineEntitlementToEntitlementDetailsMapper> responseMapperProvider;

    private DetailsEntitlementItineraryRepositoryImpl_Factory(j<t> jVar, j<LineEntitlementToEntitlementDetailsMapper> jVar2, j<n> jVar3) {
        this.itineraryCacheApiClientProvider = jVar;
        this.responseMapperProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static DetailsEntitlementItineraryRepositoryImpl_Factory create(j<t> jVar, j<LineEntitlementToEntitlementDetailsMapper> jVar2, j<n> jVar3) {
        return new DetailsEntitlementItineraryRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static DetailsEntitlementItineraryRepositoryImpl newInstance(t tVar, LineEntitlementToEntitlementDetailsMapper lineEntitlementToEntitlementDetailsMapper, n nVar) {
        return new DetailsEntitlementItineraryRepositoryImpl(tVar, lineEntitlementToEntitlementDetailsMapper, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DetailsEntitlementItineraryRepositoryImpl m17get() {
        return newInstance((t) this.itineraryCacheApiClientProvider.get(), (LineEntitlementToEntitlementDetailsMapper) this.responseMapperProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
