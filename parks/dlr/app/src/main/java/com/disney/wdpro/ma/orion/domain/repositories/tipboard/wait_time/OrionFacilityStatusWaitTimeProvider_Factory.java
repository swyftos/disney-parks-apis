package com.disney.wdpro.ma.orion.domain.repositories.tipboard.wait_time;

import tk0.e;
import tk0.j;
import yn.m;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionFacilityStatusWaitTimeProvider_Factory implements e<OrionFacilityStatusWaitTimeProvider> {
    private final j<m> facilityStatusRepositoryProvider;

    private OrionFacilityStatusWaitTimeProvider_Factory(j<m> jVar) {
        this.facilityStatusRepositoryProvider = jVar;
    }

    public static OrionFacilityStatusWaitTimeProvider_Factory create(j<m> jVar) {
        return new OrionFacilityStatusWaitTimeProvider_Factory(jVar);
    }

    public static OrionFacilityStatusWaitTimeProvider newInstance(m mVar) {
        return new OrionFacilityStatusWaitTimeProvider(mVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFacilityStatusWaitTimeProvider m108get() {
        return newInstance((m) this.facilityStatusRepositoryProvider.get());
    }
}
