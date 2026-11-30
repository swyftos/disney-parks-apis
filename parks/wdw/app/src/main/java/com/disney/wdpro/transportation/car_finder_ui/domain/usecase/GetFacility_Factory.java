package com.disney.wdpro.transportation.car_finder_ui.domain.usecase;

import jm0.e;
import jm0.j;
import oo.m;

/* JADX INFO: loaded from: classes29.dex */
public final class GetFacility_Factory implements e<GetFacility> {
    private final j<m> facilityRepositoryProvider;
    private final j<com.disney.wdpro.facilityui.manager.m> facilityTypeContainerProvider;

    private GetFacility_Factory(j<m> jVar, j<com.disney.wdpro.facilityui.manager.m> jVar2) {
        this.facilityRepositoryProvider = jVar;
        this.facilityTypeContainerProvider = jVar2;
    }

    public static GetFacility_Factory create(j<m> jVar, j<com.disney.wdpro.facilityui.manager.m> jVar2) {
        return new GetFacility_Factory(jVar, jVar2);
    }

    public static GetFacility newInstance(m mVar, com.disney.wdpro.facilityui.manager.m mVar2) {
        return new GetFacility(mVar, mVar2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetFacility m95get() {
        return newInstance((m) this.facilityRepositoryProvider.get(), (com.disney.wdpro.facilityui.manager.m) this.facilityTypeContainerProvider.get());
    }
}
