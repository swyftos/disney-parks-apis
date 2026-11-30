package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.core.router.VQTripsFeatureFlag;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.SelectLinkedGuestAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class TripsCreatePartyFragmentModule_ProvideSelectLinkedGuestAdapterFactory$virtual_queue_lib_releaseFactory implements e<SelectLinkedGuestAdapter.Factory> {
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final TripsCreatePartyFragmentModule module;
    private final j<n> parkAppConfigurationProvider;
    private final j<VQTripsFeatureFlag> tripsFeatureFlagProvider;

    private TripsCreatePartyFragmentModule_ProvideSelectLinkedGuestAdapterFactory$virtual_queue_lib_releaseFactory(TripsCreatePartyFragmentModule tripsCreatePartyFragmentModule, j<n> jVar, j<LinkedGuestUtils> jVar2, j<VQTripsFeatureFlag> jVar3) {
        this.module = tripsCreatePartyFragmentModule;
        this.parkAppConfigurationProvider = jVar;
        this.linkedGuestUtilsProvider = jVar2;
        this.tripsFeatureFlagProvider = jVar3;
    }

    public static TripsCreatePartyFragmentModule_ProvideSelectLinkedGuestAdapterFactory$virtual_queue_lib_releaseFactory create(TripsCreatePartyFragmentModule tripsCreatePartyFragmentModule, j<n> jVar, j<LinkedGuestUtils> jVar2, j<VQTripsFeatureFlag> jVar3) {
        return new TripsCreatePartyFragmentModule_ProvideSelectLinkedGuestAdapterFactory$virtual_queue_lib_releaseFactory(tripsCreatePartyFragmentModule, jVar, jVar2, jVar3);
    }

    public static SelectLinkedGuestAdapter.Factory provideSelectLinkedGuestAdapterFactory$virtual_queue_lib_release(TripsCreatePartyFragmentModule tripsCreatePartyFragmentModule, n nVar, LinkedGuestUtils linkedGuestUtils, VQTripsFeatureFlag vQTripsFeatureFlag) {
        return (SelectLinkedGuestAdapter.Factory) i.e(tripsCreatePartyFragmentModule.provideSelectLinkedGuestAdapterFactory$virtual_queue_lib_release(nVar, linkedGuestUtils, vQTripsFeatureFlag));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelectLinkedGuestAdapter.Factory m152get() {
        return provideSelectLinkedGuestAdapterFactory$virtual_queue_lib_release(this.module, (n) this.parkAppConfigurationProvider.get(), (LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (VQTripsFeatureFlag) this.tripsFeatureFlagProvider.get());
    }
}
