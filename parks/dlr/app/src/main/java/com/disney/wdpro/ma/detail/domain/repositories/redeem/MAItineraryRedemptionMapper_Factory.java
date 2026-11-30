package com.disney.wdpro.ma.detail.domain.repositories.redeem;

import com.disney.wdpro.ma.detail.domain.common.DlrGuestNameFormatter;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsContentAccessor;
import com.disney.wdpro.ma.detail.domain.repositories.details.mappers.DlrGuestToEntitlementGuestDetailsMapper;
import tk0.e;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MAItineraryRedemptionMapper_Factory implements e<MAItineraryRedemptionMapper> {
    private final j<PassDetailsContentAccessor> contentAccessorProvider;
    private final j<DlrGuestToEntitlementGuestDetailsMapper> dlrGuestToEntitlementGuestDetailsMapperProvider;
    private final j<l> facilityRepositoryProvider;
    private final j<DlrGuestNameFormatter> guestNameFormatterProvider;

    private MAItineraryRedemptionMapper_Factory(j<l> jVar, j<DlrGuestNameFormatter> jVar2, j<DlrGuestToEntitlementGuestDetailsMapper> jVar3, j<PassDetailsContentAccessor> jVar4) {
        this.facilityRepositoryProvider = jVar;
        this.guestNameFormatterProvider = jVar2;
        this.dlrGuestToEntitlementGuestDetailsMapperProvider = jVar3;
        this.contentAccessorProvider = jVar4;
    }

    public static MAItineraryRedemptionMapper_Factory create(j<l> jVar, j<DlrGuestNameFormatter> jVar2, j<DlrGuestToEntitlementGuestDetailsMapper> jVar3, j<PassDetailsContentAccessor> jVar4) {
        return new MAItineraryRedemptionMapper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MAItineraryRedemptionMapper newInstance(l lVar, DlrGuestNameFormatter dlrGuestNameFormatter, DlrGuestToEntitlementGuestDetailsMapper dlrGuestToEntitlementGuestDetailsMapper, PassDetailsContentAccessor passDetailsContentAccessor) {
        return new MAItineraryRedemptionMapper(lVar, dlrGuestNameFormatter, dlrGuestToEntitlementGuestDetailsMapper, passDetailsContentAccessor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAItineraryRedemptionMapper m27get() {
        return newInstance((l) this.facilityRepositoryProvider.get(), (DlrGuestNameFormatter) this.guestNameFormatterProvider.get(), (DlrGuestToEntitlementGuestDetailsMapper) this.dlrGuestToEntitlementGuestDetailsMapperProvider.get(), (PassDetailsContentAccessor) this.contentAccessorProvider.get());
    }
}
