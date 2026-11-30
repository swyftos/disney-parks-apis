package com.disney.wdpro.ma.orion.ui.experiences.wait_times;

import com.disney.wdpro.facilityui.manager.n;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionWaitTimesUseCaseFacilityUiImpl_Factory implements e<OrionWaitTimesUseCaseFacilityUiImpl> {
    private final j<n> facilityUIManagerProvider;

    private OrionWaitTimesUseCaseFacilityUiImpl_Factory(j<n> jVar) {
        this.facilityUIManagerProvider = jVar;
    }

    public static OrionWaitTimesUseCaseFacilityUiImpl_Factory create(j<n> jVar) {
        return new OrionWaitTimesUseCaseFacilityUiImpl_Factory(jVar);
    }

    public static OrionWaitTimesUseCaseFacilityUiImpl newInstance(n nVar) {
        return new OrionWaitTimesUseCaseFacilityUiImpl(nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionWaitTimesUseCaseFacilityUiImpl m413get() {
        return newInstance((n) this.facilityUIManagerProvider.get());
    }
}
