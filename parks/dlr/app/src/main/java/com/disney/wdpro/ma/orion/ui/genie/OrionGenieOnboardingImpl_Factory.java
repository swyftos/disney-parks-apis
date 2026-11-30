package com.disney.wdpro.ma.orion.ui.genie;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGenieOnboardingImpl_Factory implements e<OrionGenieOnboardingImpl> {
    private final j<OrionOnboardingParkList> orionOnboardingParkListProvider;

    private OrionGenieOnboardingImpl_Factory(j<OrionOnboardingParkList> jVar) {
        this.orionOnboardingParkListProvider = jVar;
    }

    public static OrionGenieOnboardingImpl_Factory create(j<OrionOnboardingParkList> jVar) {
        return new OrionGenieOnboardingImpl_Factory(jVar);
    }

    public static OrionGenieOnboardingImpl newInstance(OrionOnboardingParkList orionOnboardingParkList) {
        return new OrionGenieOnboardingImpl(orionOnboardingParkList);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGenieOnboardingImpl m414get() {
        return newInstance((OrionOnboardingParkList) this.orionOnboardingParkListProvider.get());
    }
}
