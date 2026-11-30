package com.disney.wdpro.ma.detail.domain.repositories.details.mappers.itinerary;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.detail.domain.repositories.details.mappers.DlrGuestToEntitlementGuestDetailsMapper;
import com.disney.wdpro.ma.detail.domain.repositories.details.mappers.EntitlementFacilityHelper;
import com.disney.wdpro.ma.detail.domain.repositories.details.mappers.WdwGuestToEntitlementGuestDetailsMapper;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class LineEntitlementToEntitlementDetailsMapper_Factory implements e<LineEntitlementToEntitlementDetailsMapper> {
    private final j<DlrGuestToEntitlementGuestDetailsMapper> dlrGuestMapperProvider;
    private final j<EntitlementFacilityHelper> entitlementFacilityHelperProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<WdwGuestToEntitlementGuestDetailsMapper> wdwGuestMapperProvider;

    private LineEntitlementToEntitlementDetailsMapper_Factory(j<EntitlementFacilityHelper> jVar, j<n> jVar2, j<WdwGuestToEntitlementGuestDetailsMapper> jVar3, j<DlrGuestToEntitlementGuestDetailsMapper> jVar4) {
        this.entitlementFacilityHelperProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.wdwGuestMapperProvider = jVar3;
        this.dlrGuestMapperProvider = jVar4;
    }

    public static LineEntitlementToEntitlementDetailsMapper_Factory create(j<EntitlementFacilityHelper> jVar, j<n> jVar2, j<WdwGuestToEntitlementGuestDetailsMapper> jVar3, j<DlrGuestToEntitlementGuestDetailsMapper> jVar4) {
        return new LineEntitlementToEntitlementDetailsMapper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static LineEntitlementToEntitlementDetailsMapper newInstance(EntitlementFacilityHelper entitlementFacilityHelper, n nVar, WdwGuestToEntitlementGuestDetailsMapper wdwGuestToEntitlementGuestDetailsMapper, DlrGuestToEntitlementGuestDetailsMapper dlrGuestToEntitlementGuestDetailsMapper) {
        return new LineEntitlementToEntitlementDetailsMapper(entitlementFacilityHelper, nVar, wdwGuestToEntitlementGuestDetailsMapper, dlrGuestToEntitlementGuestDetailsMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LineEntitlementToEntitlementDetailsMapper m26get() {
        return newInstance((EntitlementFacilityHelper) this.entitlementFacilityHelperProvider.get(), (n) this.parkAppConfigurationProvider.get(), (WdwGuestToEntitlementGuestDetailsMapper) this.wdwGuestMapperProvider.get(), (DlrGuestToEntitlementGuestDetailsMapper) this.dlrGuestMapperProvider.get());
    }
}
