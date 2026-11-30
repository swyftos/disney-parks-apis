package com.disney.wdpro.ma.das.domain.repositories.facility;

import com.disney.wdpro.commons.x;
import dl0.e;
import dl0.j;
import js.d0;
import js.m;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasFacilityDetailRepositoryImpl_Factory implements e<DasFacilityDetailRepositoryImpl> {
    private final j<m> facilityRepositoryProvider;
    private final j<d0> schedulesRepositoryProvider;
    private final j<x> timeProvider;

    private DasFacilityDetailRepositoryImpl_Factory(j<m> jVar, j<d0> jVar2, j<x> jVar3) {
        this.facilityRepositoryProvider = jVar;
        this.schedulesRepositoryProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static DasFacilityDetailRepositoryImpl_Factory create(j<m> jVar, j<d0> jVar2, j<x> jVar3) {
        return new DasFacilityDetailRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static DasFacilityDetailRepositoryImpl newInstance(m mVar, d0 d0Var, x xVar) {
        return new DasFacilityDetailRepositoryImpl(mVar, d0Var, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasFacilityDetailRepositoryImpl m22get() {
        return newInstance((m) this.facilityRepositoryProvider.get(), (d0) this.schedulesRepositoryProvider.get(), (x) this.timeProvider.get());
    }
}
