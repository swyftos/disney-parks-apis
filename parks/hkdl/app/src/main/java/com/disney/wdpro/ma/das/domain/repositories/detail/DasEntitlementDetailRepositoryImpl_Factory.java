package com.disney.wdpro.ma.das.domain.repositories.detail;

import com.disney.wdpro.ma.das.domain.repositories.detail.mapper.DasBookingDetailResponseMapper;
import com.disney.wdpro.ma.das.services.client.DasVasApiClient;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasEntitlementDetailRepositoryImpl_Factory implements e<DasEntitlementDetailRepositoryImpl> {
    private final j<DasVasApiClient> apiClientProvider;
    private final j<DasBookingDetailResponseMapper> responseMapperProvider;

    private DasEntitlementDetailRepositoryImpl_Factory(j<DasVasApiClient> jVar, j<DasBookingDetailResponseMapper> jVar2) {
        this.apiClientProvider = jVar;
        this.responseMapperProvider = jVar2;
    }

    public static DasEntitlementDetailRepositoryImpl_Factory create(j<DasVasApiClient> jVar, j<DasBookingDetailResponseMapper> jVar2) {
        return new DasEntitlementDetailRepositoryImpl_Factory(jVar, jVar2);
    }

    public static DasEntitlementDetailRepositoryImpl newInstance(DasVasApiClient dasVasApiClient, DasBookingDetailResponseMapper dasBookingDetailResponseMapper) {
        return new DasEntitlementDetailRepositoryImpl(dasVasApiClient, dasBookingDetailResponseMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasEntitlementDetailRepositoryImpl m16get() {
        return newInstance((DasVasApiClient) this.apiClientProvider.get(), (DasBookingDetailResponseMapper) this.responseMapperProvider.get());
    }
}
