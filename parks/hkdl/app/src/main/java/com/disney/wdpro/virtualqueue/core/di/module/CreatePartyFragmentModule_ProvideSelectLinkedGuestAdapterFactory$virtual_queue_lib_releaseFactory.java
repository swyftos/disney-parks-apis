package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.core.router.VQTripsFeatureFlag;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.SelectLinkedGuestAdapter;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class CreatePartyFragmentModule_ProvideSelectLinkedGuestAdapterFactory$virtual_queue_lib_releaseFactory implements e<SelectLinkedGuestAdapter.Factory> {
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final CreatePartyFragmentModule module;
    private final j<n> parkAppConfigurationProvider;
    private final j<VQTripsFeatureFlag> tripsFeatureFlagProvider;

    private CreatePartyFragmentModule_ProvideSelectLinkedGuestAdapterFactory$virtual_queue_lib_releaseFactory(CreatePartyFragmentModule createPartyFragmentModule, j<n> jVar, j<LinkedGuestUtils> jVar2, j<VQTripsFeatureFlag> jVar3) {
        this.module = createPartyFragmentModule;
        this.parkAppConfigurationProvider = jVar;
        this.linkedGuestUtilsProvider = jVar2;
        this.tripsFeatureFlagProvider = jVar3;
    }

    public static CreatePartyFragmentModule_ProvideSelectLinkedGuestAdapterFactory$virtual_queue_lib_releaseFactory create(CreatePartyFragmentModule createPartyFragmentModule, j<n> jVar, j<LinkedGuestUtils> jVar2, j<VQTripsFeatureFlag> jVar3) {
        return new CreatePartyFragmentModule_ProvideSelectLinkedGuestAdapterFactory$virtual_queue_lib_releaseFactory(createPartyFragmentModule, jVar, jVar2, jVar3);
    }

    public static SelectLinkedGuestAdapter.Factory provideSelectLinkedGuestAdapterFactory$virtual_queue_lib_release(CreatePartyFragmentModule createPartyFragmentModule, n nVar, LinkedGuestUtils linkedGuestUtils, VQTripsFeatureFlag vQTripsFeatureFlag) {
        return (SelectLinkedGuestAdapter.Factory) i.e(createPartyFragmentModule.provideSelectLinkedGuestAdapterFactory$virtual_queue_lib_release(nVar, linkedGuestUtils, vQTripsFeatureFlag));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelectLinkedGuestAdapter.Factory m138get() {
        return provideSelectLinkedGuestAdapterFactory$virtual_queue_lib_release(this.module, (n) this.parkAppConfigurationProvider.get(), (LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (VQTripsFeatureFlag) this.tripsFeatureFlagProvider.get());
    }
}
