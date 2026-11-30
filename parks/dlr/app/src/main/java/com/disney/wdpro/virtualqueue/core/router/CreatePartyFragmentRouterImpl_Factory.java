package com.disney.wdpro.virtualqueue.core.router;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class CreatePartyFragmentRouterImpl_Factory implements e<CreatePartyFragmentRouterImpl> {
    private final j<VQTripsFeatureFlag> tripsFeatureFlagProvider;

    private CreatePartyFragmentRouterImpl_Factory(j<VQTripsFeatureFlag> jVar) {
        this.tripsFeatureFlagProvider = jVar;
    }

    public static CreatePartyFragmentRouterImpl_Factory create(j<VQTripsFeatureFlag> jVar) {
        return new CreatePartyFragmentRouterImpl_Factory(jVar);
    }

    public static CreatePartyFragmentRouterImpl newInstance(VQTripsFeatureFlag vQTripsFeatureFlag) {
        return new CreatePartyFragmentRouterImpl(vQTripsFeatureFlag);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CreatePartyFragmentRouterImpl m173get() {
        return newInstance((VQTripsFeatureFlag) this.tripsFeatureFlagProvider.get());
    }
}
