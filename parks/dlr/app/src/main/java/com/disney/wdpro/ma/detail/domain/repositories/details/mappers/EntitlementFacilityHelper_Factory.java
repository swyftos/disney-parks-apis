package com.disney.wdpro.ma.detail.domain.repositories.details.mappers;

import tk0.e;
import tk0.j;
import yn.c0;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class EntitlementFacilityHelper_Factory implements e<EntitlementFacilityHelper> {
    private final j<l> facilityRepositoryProvider;
    private final j<c0> schedulesRepositoryProvider;

    private EntitlementFacilityHelper_Factory(j<l> jVar, j<c0> jVar2) {
        this.facilityRepositoryProvider = jVar;
        this.schedulesRepositoryProvider = jVar2;
    }

    public static EntitlementFacilityHelper_Factory create(j<l> jVar, j<c0> jVar2) {
        return new EntitlementFacilityHelper_Factory(jVar, jVar2);
    }

    public static EntitlementFacilityHelper newInstance(l lVar, c0 c0Var) {
        return new EntitlementFacilityHelper(lVar, c0Var);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EntitlementFacilityHelper m22get() {
        return newInstance((l) this.facilityRepositoryProvider.get(), (c0) this.schedulesRepositoryProvider.get());
    }
}
