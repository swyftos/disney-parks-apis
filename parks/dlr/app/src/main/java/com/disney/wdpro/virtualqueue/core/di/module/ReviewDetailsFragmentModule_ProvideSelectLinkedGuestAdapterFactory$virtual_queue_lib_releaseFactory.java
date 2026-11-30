package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.core.router.VQTripsFeatureFlag;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.SelectLinkedGuestAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ReviewDetailsFragmentModule_ProvideSelectLinkedGuestAdapterFactory$virtual_queue_lib_releaseFactory implements e<SelectLinkedGuestAdapter.Factory> {
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final ReviewDetailsFragmentModule module;
    private final j<n> parkAppConfigurationProvider;
    private final j<VQTripsFeatureFlag> tripsFeatureFlagProvider;

    private ReviewDetailsFragmentModule_ProvideSelectLinkedGuestAdapterFactory$virtual_queue_lib_releaseFactory(ReviewDetailsFragmentModule reviewDetailsFragmentModule, j<n> jVar, j<LinkedGuestUtils> jVar2, j<VQTripsFeatureFlag> jVar3) {
        this.module = reviewDetailsFragmentModule;
        this.parkAppConfigurationProvider = jVar;
        this.linkedGuestUtilsProvider = jVar2;
        this.tripsFeatureFlagProvider = jVar3;
    }

    public static ReviewDetailsFragmentModule_ProvideSelectLinkedGuestAdapterFactory$virtual_queue_lib_releaseFactory create(ReviewDetailsFragmentModule reviewDetailsFragmentModule, j<n> jVar, j<LinkedGuestUtils> jVar2, j<VQTripsFeatureFlag> jVar3) {
        return new ReviewDetailsFragmentModule_ProvideSelectLinkedGuestAdapterFactory$virtual_queue_lib_releaseFactory(reviewDetailsFragmentModule, jVar, jVar2, jVar3);
    }

    public static SelectLinkedGuestAdapter.Factory provideSelectLinkedGuestAdapterFactory$virtual_queue_lib_release(ReviewDetailsFragmentModule reviewDetailsFragmentModule, n nVar, LinkedGuestUtils linkedGuestUtils, VQTripsFeatureFlag vQTripsFeatureFlag) {
        return (SelectLinkedGuestAdapter.Factory) i.e(reviewDetailsFragmentModule.provideSelectLinkedGuestAdapterFactory$virtual_queue_lib_release(nVar, linkedGuestUtils, vQTripsFeatureFlag));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelectLinkedGuestAdapter.Factory m146get() {
        return provideSelectLinkedGuestAdapterFactory$virtual_queue_lib_release(this.module, (n) this.parkAppConfigurationProvider.get(), (LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (VQTripsFeatureFlag) this.tripsFeatureFlagProvider.get());
    }
}
