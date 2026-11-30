package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.IneligibleGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.SelectLinkedGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.create_party.CreatePartyMainAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ReviewDetailsFragmentModule_ProvideCreatePartyMainAdapterFactory$virtual_queue_lib_releaseFactory implements e<CreatePartyMainAdapter.Factory> {
    private final j<FacilityUtils> facilityUtilsProvider;
    private final j<IneligibleGuestAdapter.Factory> ineligibleGuestAdapterProvider;
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final ReviewDetailsFragmentModule module;
    private final j<n> parkAppConfigurationProvider;
    private final j<SelectLinkedGuestAdapter.Factory> selectLinkedGuestAdapterProvider;

    private ReviewDetailsFragmentModule_ProvideCreatePartyMainAdapterFactory$virtual_queue_lib_releaseFactory(ReviewDetailsFragmentModule reviewDetailsFragmentModule, j<LinkedGuestUtils> jVar, j<n> jVar2, j<FacilityUtils> jVar3, j<SelectLinkedGuestAdapter.Factory> jVar4, j<IneligibleGuestAdapter.Factory> jVar5) {
        this.module = reviewDetailsFragmentModule;
        this.linkedGuestUtilsProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.facilityUtilsProvider = jVar3;
        this.selectLinkedGuestAdapterProvider = jVar4;
        this.ineligibleGuestAdapterProvider = jVar5;
    }

    public static ReviewDetailsFragmentModule_ProvideCreatePartyMainAdapterFactory$virtual_queue_lib_releaseFactory create(ReviewDetailsFragmentModule reviewDetailsFragmentModule, j<LinkedGuestUtils> jVar, j<n> jVar2, j<FacilityUtils> jVar3, j<SelectLinkedGuestAdapter.Factory> jVar4, j<IneligibleGuestAdapter.Factory> jVar5) {
        return new ReviewDetailsFragmentModule_ProvideCreatePartyMainAdapterFactory$virtual_queue_lib_releaseFactory(reviewDetailsFragmentModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static CreatePartyMainAdapter.Factory provideCreatePartyMainAdapterFactory$virtual_queue_lib_release(ReviewDetailsFragmentModule reviewDetailsFragmentModule, LinkedGuestUtils linkedGuestUtils, n nVar, FacilityUtils facilityUtils, SelectLinkedGuestAdapter.Factory factory, IneligibleGuestAdapter.Factory factory2) {
        return (CreatePartyMainAdapter.Factory) i.e(reviewDetailsFragmentModule.provideCreatePartyMainAdapterFactory$virtual_queue_lib_release(linkedGuestUtils, nVar, facilityUtils, factory, factory2));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CreatePartyMainAdapter.Factory m144get() {
        return provideCreatePartyMainAdapterFactory$virtual_queue_lib_release(this.module, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (n) this.parkAppConfigurationProvider.get(), (FacilityUtils) this.facilityUtilsProvider.get(), (SelectLinkedGuestAdapter.Factory) this.selectLinkedGuestAdapterProvider.get(), (IneligibleGuestAdapter.Factory) this.ineligibleGuestAdapterProvider.get());
    }
}
