package com.disney.wdpro.sag.store_list_uplift.domain.usecase;

import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class GetClosestFacilityLocationUseCase_Factory implements e<GetClosestFacilityLocationUseCase> {
    private final j<ScanAndGoCopyProvider> copyProvider;

    private GetClosestFacilityLocationUseCase_Factory(j<ScanAndGoCopyProvider> jVar) {
        this.copyProvider = jVar;
    }

    public static GetClosestFacilityLocationUseCase_Factory create(j<ScanAndGoCopyProvider> jVar) {
        return new GetClosestFacilityLocationUseCase_Factory(jVar);
    }

    public static GetClosestFacilityLocationUseCase newInstance(ScanAndGoCopyProvider scanAndGoCopyProvider) {
        return new GetClosestFacilityLocationUseCase(scanAndGoCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetClosestFacilityLocationUseCase m306get() {
        return newInstance((ScanAndGoCopyProvider) this.copyProvider.get());
    }
}
