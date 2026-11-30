package com.disney.wdpro.ma.support.itinerary.cache.mapper;

import com.disney.wdpro.ma.support.itinerary.cache.provider.MAEntitlementGuestDetailsProvider;
import jm0.e;
import jm0.j;
import oo.m;

/* JADX INFO: loaded from: classes18.dex */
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
    public MALineEntitlementToEntitlementDetailsMapper m15get() {
        return newInstance((m) this.facilityRepositoryProvider.get(), (MAEntitlementGuestDetailsProvider) this.providerProvider.get());
    }
}
