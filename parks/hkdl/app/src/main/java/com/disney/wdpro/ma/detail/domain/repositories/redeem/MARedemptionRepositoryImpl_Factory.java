package com.disney.wdpro.ma.detail.domain.repositories.redeem;

import com.disney.wdpro.commons.n;
import dl0.e;
import dl0.j;
import mw.t;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MARedemptionRepositoryImpl_Factory implements e<MARedemptionRepositoryImpl> {
    private final j<t> itineraryCacheApiClientProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<MAItineraryRedemptionMapper> redemptionMapperProvider;

    private MARedemptionRepositoryImpl_Factory(j<t> jVar, j<MAItineraryRedemptionMapper> jVar2, j<n> jVar3) {
        this.itineraryCacheApiClientProvider = jVar;
        this.redemptionMapperProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static MARedemptionRepositoryImpl_Factory create(j<t> jVar, j<MAItineraryRedemptionMapper> jVar2, j<n> jVar3) {
        return new MARedemptionRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MARedemptionRepositoryImpl newInstance(t tVar, MAItineraryRedemptionMapper mAItineraryRedemptionMapper, n nVar) {
        return new MARedemptionRepositoryImpl(tVar, mAItineraryRedemptionMapper, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MARedemptionRepositoryImpl m28get() {
        return newInstance((t) this.itineraryCacheApiClientProvider.get(), (MAItineraryRedemptionMapper) this.redemptionMapperProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
