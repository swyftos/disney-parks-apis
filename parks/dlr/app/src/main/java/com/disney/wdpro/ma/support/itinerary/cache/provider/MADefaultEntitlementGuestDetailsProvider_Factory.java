package com.disney.wdpro.ma.support.itinerary.cache.provider;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.DlrGuestToEntitlementGuestDetailsMapper;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.WdwGuestToEntitlementGuestDetailsMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
public final class MADefaultEntitlementGuestDetailsProvider_Factory implements e<MADefaultEntitlementGuestDetailsProvider> {
    private final j<DlrGuestToEntitlementGuestDetailsMapper> dlrGuestMapperProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<WdwGuestToEntitlementGuestDetailsMapper> wdwGuestMapperProvider;

    private MADefaultEntitlementGuestDetailsProvider_Factory(j<n> jVar, j<WdwGuestToEntitlementGuestDetailsMapper> jVar2, j<DlrGuestToEntitlementGuestDetailsMapper> jVar3) {
        this.parkAppConfigurationProvider = jVar;
        this.wdwGuestMapperProvider = jVar2;
        this.dlrGuestMapperProvider = jVar3;
    }

    public static MADefaultEntitlementGuestDetailsProvider_Factory create(j<n> jVar, j<WdwGuestToEntitlementGuestDetailsMapper> jVar2, j<DlrGuestToEntitlementGuestDetailsMapper> jVar3) {
        return new MADefaultEntitlementGuestDetailsProvider_Factory(jVar, jVar2, jVar3);
    }

    public static MADefaultEntitlementGuestDetailsProvider newInstance(n nVar, WdwGuestToEntitlementGuestDetailsMapper wdwGuestToEntitlementGuestDetailsMapper, DlrGuestToEntitlementGuestDetailsMapper dlrGuestToEntitlementGuestDetailsMapper) {
        return new MADefaultEntitlementGuestDetailsProvider(nVar, wdwGuestToEntitlementGuestDetailsMapper, dlrGuestToEntitlementGuestDetailsMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultEntitlementGuestDetailsProvider m17get() {
        return newInstance((n) this.parkAppConfigurationProvider.get(), (WdwGuestToEntitlementGuestDetailsMapper) this.wdwGuestMapperProvider.get(), (DlrGuestToEntitlementGuestDetailsMapper) this.dlrGuestMapperProvider.get());
    }
}
