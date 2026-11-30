package com.disney.wdpro.virtualqueue.ui.common;

import com.disney.wdpro.virtualqueue.core.router.VQTripsFeatureFlag;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class SelectLinkedGuestAdapter_Factory_Factory implements dl0.e<SelectLinkedGuestAdapter.Factory> {
    private final dl0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final dl0.j<VQTripsFeatureFlag> tripsFeatureFlagProvider;

    private SelectLinkedGuestAdapter_Factory_Factory(dl0.j<com.disney.wdpro.commons.n> jVar, dl0.j<LinkedGuestUtils> jVar2, dl0.j<VQTripsFeatureFlag> jVar3) {
        this.parkAppConfigurationProvider = jVar;
        this.linkedGuestUtilsProvider = jVar2;
        this.tripsFeatureFlagProvider = jVar3;
    }

    public static SelectLinkedGuestAdapter_Factory_Factory create(dl0.j<com.disney.wdpro.commons.n> jVar, dl0.j<LinkedGuestUtils> jVar2, dl0.j<VQTripsFeatureFlag> jVar3) {
        return new SelectLinkedGuestAdapter_Factory_Factory(jVar, jVar2, jVar3);
    }

    public static SelectLinkedGuestAdapter.Factory newInstance(com.disney.wdpro.commons.n nVar, LinkedGuestUtils linkedGuestUtils, VQTripsFeatureFlag vQTripsFeatureFlag) {
        return new SelectLinkedGuestAdapter.Factory(nVar, linkedGuestUtils, vQTripsFeatureFlag);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelectLinkedGuestAdapter.Factory m255get() {
        return newInstance((com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (VQTripsFeatureFlag) this.tripsFeatureFlagProvider.get());
    }
}
