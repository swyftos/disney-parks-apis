package com.disney.wdpro.ma.detail.domain.repositories.details.mappers;

import dl0.e;
import dl0.j;
import js.d0;
import js.m;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class EntitlementFacilityHelper_Factory implements e<EntitlementFacilityHelper> {
    private final j<m> facilityRepositoryProvider;
    private final j<d0> schedulesRepositoryProvider;

    private EntitlementFacilityHelper_Factory(j<m> jVar, j<d0> jVar2) {
        this.facilityRepositoryProvider = jVar;
        this.schedulesRepositoryProvider = jVar2;
    }

    public static EntitlementFacilityHelper_Factory create(j<m> jVar, j<d0> jVar2) {
        return new EntitlementFacilityHelper_Factory(jVar, jVar2);
    }

    public static EntitlementFacilityHelper newInstance(m mVar, d0 d0Var) {
        return new EntitlementFacilityHelper(mVar, d0Var);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EntitlementFacilityHelper m22get() {
        return newInstance((m) this.facilityRepositoryProvider.get(), (d0) this.schedulesRepositoryProvider.get());
    }
}
