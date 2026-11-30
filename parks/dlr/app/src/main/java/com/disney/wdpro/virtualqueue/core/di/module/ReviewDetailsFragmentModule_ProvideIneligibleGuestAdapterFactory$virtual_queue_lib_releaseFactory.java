package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.ui.common.IneligibleGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ReviewDetailsFragmentModule_ProvideIneligibleGuestAdapterFactory$virtual_queue_lib_releaseFactory implements e<IneligibleGuestAdapter.Factory> {
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final ReviewDetailsFragmentModule module;

    private ReviewDetailsFragmentModule_ProvideIneligibleGuestAdapterFactory$virtual_queue_lib_releaseFactory(ReviewDetailsFragmentModule reviewDetailsFragmentModule, j<LinkedGuestUtils> jVar) {
        this.module = reviewDetailsFragmentModule;
        this.linkedGuestUtilsProvider = jVar;
    }

    public static ReviewDetailsFragmentModule_ProvideIneligibleGuestAdapterFactory$virtual_queue_lib_releaseFactory create(ReviewDetailsFragmentModule reviewDetailsFragmentModule, j<LinkedGuestUtils> jVar) {
        return new ReviewDetailsFragmentModule_ProvideIneligibleGuestAdapterFactory$virtual_queue_lib_releaseFactory(reviewDetailsFragmentModule, jVar);
    }

    public static IneligibleGuestAdapter.Factory provideIneligibleGuestAdapterFactory$virtual_queue_lib_release(ReviewDetailsFragmentModule reviewDetailsFragmentModule, LinkedGuestUtils linkedGuestUtils) {
        return (IneligibleGuestAdapter.Factory) i.e(reviewDetailsFragmentModule.provideIneligibleGuestAdapterFactory$virtual_queue_lib_release(linkedGuestUtils));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IneligibleGuestAdapter.Factory m145get() {
        return provideIneligibleGuestAdapterFactory$virtual_queue_lib_release(this.module, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
    }
}
