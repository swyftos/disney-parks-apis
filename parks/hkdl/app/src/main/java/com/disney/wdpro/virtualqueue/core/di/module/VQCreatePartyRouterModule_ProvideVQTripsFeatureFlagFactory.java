package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.router.VQTripsFeatureFlag;
import com.disney.wdpro.virtualqueue.core.router.VQTripsFeatureFlagImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VQCreatePartyRouterModule_ProvideVQTripsFeatureFlagFactory implements e<VQTripsFeatureFlag> {
    private final j<VQTripsFeatureFlagImpl> implProvider;
    private final VQCreatePartyRouterModule module;

    private VQCreatePartyRouterModule_ProvideVQTripsFeatureFlagFactory(VQCreatePartyRouterModule vQCreatePartyRouterModule, j<VQTripsFeatureFlagImpl> jVar) {
        this.module = vQCreatePartyRouterModule;
        this.implProvider = jVar;
    }

    public static VQCreatePartyRouterModule_ProvideVQTripsFeatureFlagFactory create(VQCreatePartyRouterModule vQCreatePartyRouterModule, j<VQTripsFeatureFlagImpl> jVar) {
        return new VQCreatePartyRouterModule_ProvideVQTripsFeatureFlagFactory(vQCreatePartyRouterModule, jVar);
    }

    public static VQTripsFeatureFlag provideVQTripsFeatureFlag(VQCreatePartyRouterModule vQCreatePartyRouterModule, VQTripsFeatureFlagImpl vQTripsFeatureFlagImpl) {
        return (VQTripsFeatureFlag) i.e(vQCreatePartyRouterModule.provideVQTripsFeatureFlag(vQTripsFeatureFlagImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VQTripsFeatureFlag m173get() {
        return provideVQTripsFeatureFlag(this.module, (VQTripsFeatureFlagImpl) this.implProvider.get());
    }
}
