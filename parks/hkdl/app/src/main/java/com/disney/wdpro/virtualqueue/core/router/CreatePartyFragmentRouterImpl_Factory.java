package com.disney.wdpro.virtualqueue.core.router;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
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
    public CreatePartyFragmentRouterImpl m190get() {
        return newInstance((VQTripsFeatureFlag) this.tripsFeatureFlagProvider.get());
    }
}
