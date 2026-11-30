package com.disney.wdpro.virtualqueue.ui.common;

import com.disney.wdpro.virtualqueue.core.router.VQTripsFeatureFlag;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class SelectLinkedGuestAdapter_Factory_Factory implements tk0.e<SelectLinkedGuestAdapter.Factory> {
    private final tk0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final tk0.j<VQTripsFeatureFlag> tripsFeatureFlagProvider;

    private SelectLinkedGuestAdapter_Factory_Factory(tk0.j<com.disney.wdpro.commons.n> jVar, tk0.j<LinkedGuestUtils> jVar2, tk0.j<VQTripsFeatureFlag> jVar3) {
        this.parkAppConfigurationProvider = jVar;
        this.linkedGuestUtilsProvider = jVar2;
        this.tripsFeatureFlagProvider = jVar3;
    }

    public static SelectLinkedGuestAdapter_Factory_Factory create(tk0.j<com.disney.wdpro.commons.n> jVar, tk0.j<LinkedGuestUtils> jVar2, tk0.j<VQTripsFeatureFlag> jVar3) {
        return new SelectLinkedGuestAdapter_Factory_Factory(jVar, jVar2, jVar3);
    }

    public static SelectLinkedGuestAdapter.Factory newInstance(com.disney.wdpro.commons.n nVar, LinkedGuestUtils linkedGuestUtils, VQTripsFeatureFlag vQTripsFeatureFlag) {
        return new SelectLinkedGuestAdapter.Factory(nVar, linkedGuestUtils, vQTripsFeatureFlag);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelectLinkedGuestAdapter.Factory m238get() {
        return newInstance((com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (VQTripsFeatureFlag) this.tripsFeatureFlagProvider.get());
    }
}
