package com.disney.wdpro.ma.orion.ui.experiences.wait_times;

import com.disney.wdpro.facilityui.manager.p;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionWaitTimesUseCaseFacilityUiImpl_Factory implements e<OrionWaitTimesUseCaseFacilityUiImpl> {
    private final j<p> facilityUIManagerProvider;

    private OrionWaitTimesUseCaseFacilityUiImpl_Factory(j<p> jVar) {
        this.facilityUIManagerProvider = jVar;
    }

    public static OrionWaitTimesUseCaseFacilityUiImpl_Factory create(j<p> jVar) {
        return new OrionWaitTimesUseCaseFacilityUiImpl_Factory(jVar);
    }

    public static OrionWaitTimesUseCaseFacilityUiImpl newInstance(p pVar) {
        return new OrionWaitTimesUseCaseFacilityUiImpl(pVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionWaitTimesUseCaseFacilityUiImpl m413get() {
        return newInstance((p) this.facilityUIManagerProvider.get());
    }
}
