package com.disney.wdpro.ma.detail.domain.repositories.redeem;

import com.disney.wdpro.ma.detail.domain.common.DlrGuestNameFormatter;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsContentAccessor;
import com.disney.wdpro.ma.detail.domain.repositories.details.mappers.DlrGuestToEntitlementGuestDetailsMapper;
import dl0.e;
import dl0.j;
import js.m;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAItineraryRedemptionMapper_Factory implements e<MAItineraryRedemptionMapper> {
    private final j<PassDetailsContentAccessor> contentAccessorProvider;
    private final j<DlrGuestToEntitlementGuestDetailsMapper> dlrGuestToEntitlementGuestDetailsMapperProvider;
    private final j<m> facilityRepositoryProvider;
    private final j<DlrGuestNameFormatter> guestNameFormatterProvider;

    private MAItineraryRedemptionMapper_Factory(j<m> jVar, j<DlrGuestNameFormatter> jVar2, j<DlrGuestToEntitlementGuestDetailsMapper> jVar3, j<PassDetailsContentAccessor> jVar4) {
        this.facilityRepositoryProvider = jVar;
        this.guestNameFormatterProvider = jVar2;
        this.dlrGuestToEntitlementGuestDetailsMapperProvider = jVar3;
        this.contentAccessorProvider = jVar4;
    }

    public static MAItineraryRedemptionMapper_Factory create(j<m> jVar, j<DlrGuestNameFormatter> jVar2, j<DlrGuestToEntitlementGuestDetailsMapper> jVar3, j<PassDetailsContentAccessor> jVar4) {
        return new MAItineraryRedemptionMapper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MAItineraryRedemptionMapper newInstance(m mVar, DlrGuestNameFormatter dlrGuestNameFormatter, DlrGuestToEntitlementGuestDetailsMapper dlrGuestToEntitlementGuestDetailsMapper, PassDetailsContentAccessor passDetailsContentAccessor) {
        return new MAItineraryRedemptionMapper(mVar, dlrGuestNameFormatter, dlrGuestToEntitlementGuestDetailsMapper, passDetailsContentAccessor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAItineraryRedemptionMapper m27get() {
        return newInstance((m) this.facilityRepositoryProvider.get(), (DlrGuestNameFormatter) this.guestNameFormatterProvider.get(), (DlrGuestToEntitlementGuestDetailsMapper) this.dlrGuestToEntitlementGuestDetailsMapperProvider.get(), (PassDetailsContentAccessor) this.contentAccessorProvider.get());
    }
}
