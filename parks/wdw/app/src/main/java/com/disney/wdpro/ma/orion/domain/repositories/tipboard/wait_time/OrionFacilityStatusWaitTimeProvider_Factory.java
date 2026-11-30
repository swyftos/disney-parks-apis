package com.disney.wdpro.ma.orion.domain.repositories.tipboard.wait_time;

import jm0.e;
import jm0.j;
import oo.n;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionFacilityStatusWaitTimeProvider_Factory implements e<OrionFacilityStatusWaitTimeProvider> {
    private final j<n> facilityStatusRepositoryProvider;

    private OrionFacilityStatusWaitTimeProvider_Factory(j<n> jVar) {
        this.facilityStatusRepositoryProvider = jVar;
    }

    public static OrionFacilityStatusWaitTimeProvider_Factory create(j<n> jVar) {
        return new OrionFacilityStatusWaitTimeProvider_Factory(jVar);
    }

    public static OrionFacilityStatusWaitTimeProvider newInstance(n nVar) {
        return new OrionFacilityStatusWaitTimeProvider(nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFacilityStatusWaitTimeProvider m108get() {
        return newInstance((n) this.facilityStatusRepositoryProvider.get());
    }
}
