package com.disney.wdpro.ma.das.domain.repositories.facility;

import com.disney.wdpro.commons.x;
import jm0.e;
import jm0.j;
import oo.e0;
import oo.m;

/* JADX INFO: loaded from: classes5.dex */
public final class DasFacilityDetailRepositoryImpl_Factory implements e<DasFacilityDetailRepositoryImpl> {
    private final j<m> facilityRepositoryProvider;
    private final j<e0> schedulesRepositoryProvider;
    private final j<x> timeProvider;

    private DasFacilityDetailRepositoryImpl_Factory(j<m> jVar, j<e0> jVar2, j<x> jVar3) {
        this.facilityRepositoryProvider = jVar;
        this.schedulesRepositoryProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static DasFacilityDetailRepositoryImpl_Factory create(j<m> jVar, j<e0> jVar2, j<x> jVar3) {
        return new DasFacilityDetailRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static DasFacilityDetailRepositoryImpl newInstance(m mVar, e0 e0Var, x xVar) {
        return new DasFacilityDetailRepositoryImpl(mVar, e0Var, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasFacilityDetailRepositoryImpl m268get() {
        return newInstance((m) this.facilityRepositoryProvider.get(), (e0) this.schedulesRepositoryProvider.get(), (x) this.timeProvider.get());
    }
}
