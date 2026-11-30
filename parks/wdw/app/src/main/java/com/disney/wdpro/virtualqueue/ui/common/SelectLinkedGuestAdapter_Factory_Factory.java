package com.disney.wdpro.virtualqueue.ui.common;

import com.disney.wdpro.virtualqueue.core.router.VQTripsFeatureFlag;

/* JADX INFO: loaded from: classes30.dex */
public final class SelectLinkedGuestAdapter_Factory_Factory implements jm0.e<SelectLinkedGuestAdapter.Factory> {
    private final jm0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<VQTripsFeatureFlag> tripsFeatureFlagProvider;

    private SelectLinkedGuestAdapter_Factory_Factory(jm0.j<com.disney.wdpro.commons.n> jVar, jm0.j<LinkedGuestUtils> jVar2, jm0.j<VQTripsFeatureFlag> jVar3) {
        this.parkAppConfigurationProvider = jVar;
        this.linkedGuestUtilsProvider = jVar2;
        this.tripsFeatureFlagProvider = jVar3;
    }

    public static SelectLinkedGuestAdapter_Factory_Factory create(jm0.j<com.disney.wdpro.commons.n> jVar, jm0.j<LinkedGuestUtils> jVar2, jm0.j<VQTripsFeatureFlag> jVar3) {
        return new SelectLinkedGuestAdapter_Factory_Factory(jVar, jVar2, jVar3);
    }

    public static SelectLinkedGuestAdapter.Factory newInstance(com.disney.wdpro.commons.n nVar, LinkedGuestUtils linkedGuestUtils, VQTripsFeatureFlag vQTripsFeatureFlag) {
        return new SelectLinkedGuestAdapter.Factory(nVar, linkedGuestUtils, vQTripsFeatureFlag);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelectLinkedGuestAdapter.Factory m141get() {
        return newInstance((com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (VQTripsFeatureFlag) this.tripsFeatureFlagProvider.get());
    }
}
