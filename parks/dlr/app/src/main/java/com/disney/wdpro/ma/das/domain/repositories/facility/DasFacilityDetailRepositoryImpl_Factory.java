package com.disney.wdpro.ma.das.domain.repositories.facility;

import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;
import yn.c0;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasFacilityDetailRepositoryImpl_Factory implements e<DasFacilityDetailRepositoryImpl> {
    private final j<l> facilityRepositoryProvider;
    private final j<c0> schedulesRepositoryProvider;
    private final j<x> timeProvider;

    private DasFacilityDetailRepositoryImpl_Factory(j<l> jVar, j<c0> jVar2, j<x> jVar3) {
        this.facilityRepositoryProvider = jVar;
        this.schedulesRepositoryProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static DasFacilityDetailRepositoryImpl_Factory create(j<l> jVar, j<c0> jVar2, j<x> jVar3) {
        return new DasFacilityDetailRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static DasFacilityDetailRepositoryImpl newInstance(l lVar, c0 c0Var, x xVar) {
        return new DasFacilityDetailRepositoryImpl(lVar, c0Var, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasFacilityDetailRepositoryImpl m268get() {
        return newInstance((l) this.facilityRepositoryProvider.get(), (c0) this.schedulesRepositoryProvider.get(), (x) this.timeProvider.get());
    }
}
