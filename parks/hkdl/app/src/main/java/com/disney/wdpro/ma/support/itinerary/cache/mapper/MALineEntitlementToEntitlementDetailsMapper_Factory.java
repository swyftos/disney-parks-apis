package com.disney.wdpro.ma.support.itinerary.cache.mapper;

import com.disney.wdpro.ma.support.itinerary.cache.provider.MAEntitlementGuestDetailsProvider;
import dl0.e;
import dl0.j;
import js.m;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
public final class MALineEntitlementToEntitlementDetailsMapper_Factory implements e<MALineEntitlementToEntitlementDetailsMapper> {
    private final j<m> facilityRepositoryProvider;
    private final j<MAEntitlementGuestDetailsProvider> providerProvider;

    private MALineEntitlementToEntitlementDetailsMapper_Factory(j<m> jVar, j<MAEntitlementGuestDetailsProvider> jVar2) {
        this.facilityRepositoryProvider = jVar;
        this.providerProvider = jVar2;
    }

    public static MALineEntitlementToEntitlementDetailsMapper_Factory create(j<m> jVar, j<MAEntitlementGuestDetailsProvider> jVar2) {
        return new MALineEntitlementToEntitlementDetailsMapper_Factory(jVar, jVar2);
    }

    public static MALineEntitlementToEntitlementDetailsMapper newInstance(m mVar, MAEntitlementGuestDetailsProvider mAEntitlementGuestDetailsProvider) {
        return new MALineEntitlementToEntitlementDetailsMapper(mVar, mAEntitlementGuestDetailsProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MALineEntitlementToEntitlementDetailsMapper m1get() {
        return newInstance((m) this.facilityRepositoryProvider.get(), (MAEntitlementGuestDetailsProvider) this.providerProvider.get());
    }
}
