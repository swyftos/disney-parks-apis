package com.disney.wdpro.ma.detail.domain.repositories.details.mappers;

import jm0.e;
import jm0.j;
import oo.e0;
import oo.m;

/* JADX INFO: loaded from: classes8.dex */
public final class EntitlementFacilityHelper_Factory implements e<EntitlementFacilityHelper> {
    private final j<m> facilityRepositoryProvider;
    private final j<e0> schedulesRepositoryProvider;

    private EntitlementFacilityHelper_Factory(j<m> jVar, j<e0> jVar2) {
        this.facilityRepositoryProvider = jVar;
        this.schedulesRepositoryProvider = jVar2;
    }

    public static EntitlementFacilityHelper_Factory create(j<m> jVar, j<e0> jVar2) {
        return new EntitlementFacilityHelper_Factory(jVar, jVar2);
    }

    public static EntitlementFacilityHelper newInstance(m mVar, e0 e0Var) {
        return new EntitlementFacilityHelper(mVar, e0Var);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EntitlementFacilityHelper m22get() {
        return newInstance((m) this.facilityRepositoryProvider.get(), (e0) this.schedulesRepositoryProvider.get());
    }
}
