package com.disney.wdpro.ma.orion.domain.repositories.guest;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma.orion.domain.repositories.guest.cache.OrionGuestsCache;
import com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.MAEntitlementGuestDetailsToDomainGuestModelMapper;
import com.disney.wdpro.ma.orion.domain.repositories.guest.service.OrionGuestService;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardItineraryCacheProviderImpl;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGuestsRepositoryImpl_Factory implements e<OrionGuestsRepositoryImpl> {
    private final j<f> authManagerProvider;
    private final j<OrionGuestService> guestServiceProvider;
    private final j<OrionGuestsCache> guestsCacheProvider;
    private final j<MAEntitlementGuestDetailsToDomainGuestModelMapper> itinGuestMapperProvider;
    private final j<OrionTipBoardItineraryCacheProviderImpl> itineraryCacheProvider;

    private OrionGuestsRepositoryImpl_Factory(j<f> jVar, j<OrionGuestService> jVar2, j<OrionGuestsCache> jVar3, j<OrionTipBoardItineraryCacheProviderImpl> jVar4, j<MAEntitlementGuestDetailsToDomainGuestModelMapper> jVar5) {
        this.authManagerProvider = jVar;
        this.guestServiceProvider = jVar2;
        this.guestsCacheProvider = jVar3;
        this.itineraryCacheProvider = jVar4;
        this.itinGuestMapperProvider = jVar5;
    }

    public static OrionGuestsRepositoryImpl_Factory create(j<f> jVar, j<OrionGuestService> jVar2, j<OrionGuestsCache> jVar3, j<OrionTipBoardItineraryCacheProviderImpl> jVar4, j<MAEntitlementGuestDetailsToDomainGuestModelMapper> jVar5) {
        return new OrionGuestsRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionGuestsRepositoryImpl newInstance(f fVar, OrionGuestService orionGuestService, OrionGuestsCache orionGuestsCache, OrionTipBoardItineraryCacheProviderImpl orionTipBoardItineraryCacheProviderImpl, MAEntitlementGuestDetailsToDomainGuestModelMapper mAEntitlementGuestDetailsToDomainGuestModelMapper) {
        return new OrionGuestsRepositoryImpl(fVar, orionGuestService, orionGuestsCache, orionTipBoardItineraryCacheProviderImpl, mAEntitlementGuestDetailsToDomainGuestModelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestsRepositoryImpl m41get() {
        return newInstance((f) this.authManagerProvider.get(), (OrionGuestService) this.guestServiceProvider.get(), (OrionGuestsCache) this.guestsCacheProvider.get(), (OrionTipBoardItineraryCacheProviderImpl) this.itineraryCacheProvider.get(), (MAEntitlementGuestDetailsToDomainGuestModelMapper) this.itinGuestMapperProvider.get());
    }
}
