package com.disney.wdpro.transportation.car_finder_ui.domain.usecase;

import com.disney.wdpro.facilityui.manager.k;
import tk0.e;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class GetFacility_Factory implements e<GetFacility> {
    private final j<l> facilityRepositoryProvider;
    private final j<k> facilityTypeContainerProvider;

    private GetFacility_Factory(j<l> jVar, j<k> jVar2) {
        this.facilityRepositoryProvider = jVar;
        this.facilityTypeContainerProvider = jVar2;
    }

    public static GetFacility_Factory create(j<l> jVar, j<k> jVar2) {
        return new GetFacility_Factory(jVar, jVar2);
    }

    public static GetFacility newInstance(l lVar, k kVar) {
        return new GetFacility(lVar, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetFacility m88get() {
        return newInstance((l) this.facilityRepositoryProvider.get(), (k) this.facilityTypeContainerProvider.get());
    }
}
