package com.disney.wdpro.ma.support.itinerary.cache.mapper;

import com.disney.wdpro.ma.support.itinerary.cache.provider.MAEntitlementGuestDetailsProvider;
import tk0.e;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
public final class MALineEntitlementToEntitlementDetailsMapper_Factory implements e<MALineEntitlementToEntitlementDetailsMapper> {
    private final j<l> facilityRepositoryProvider;
    private final j<MAEntitlementGuestDetailsProvider> providerProvider;

    private MALineEntitlementToEntitlementDetailsMapper_Factory(j<l> jVar, j<MAEntitlementGuestDetailsProvider> jVar2) {
        this.facilityRepositoryProvider = jVar;
        this.providerProvider = jVar2;
    }

    public static MALineEntitlementToEntitlementDetailsMapper_Factory create(j<l> jVar, j<MAEntitlementGuestDetailsProvider> jVar2) {
        return new MALineEntitlementToEntitlementDetailsMapper_Factory(jVar, jVar2);
    }

    public static MALineEntitlementToEntitlementDetailsMapper newInstance(l lVar, MAEntitlementGuestDetailsProvider mAEntitlementGuestDetailsProvider) {
        return new MALineEntitlementToEntitlementDetailsMapper(lVar, mAEntitlementGuestDetailsProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MALineEntitlementToEntitlementDetailsMapper m15get() {
        return newInstance((l) this.facilityRepositoryProvider.get(), (MAEntitlementGuestDetailsProvider) this.providerProvider.get());
    }
}
