package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.IneligibleGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.SelectLinkedGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.create_party.CreatePartyMainAdapter;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class CreatePartyFragmentModule_ProvideCreatePartyMainAdapterFactory$virtual_queue_lib_releaseFactory implements e<CreatePartyMainAdapter.Factory> {
    private final j<FacilityUtils> facilityUtilsProvider;
    private final j<IneligibleGuestAdapter.Factory> ineligibleGuestAdapterProvider;
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final CreatePartyFragmentModule module;
    private final j<n> parkAppConfigurationProvider;
    private final j<SelectLinkedGuestAdapter.Factory> selectLinkedGuestAdapterProvider;

    private CreatePartyFragmentModule_ProvideCreatePartyMainAdapterFactory$virtual_queue_lib_releaseFactory(CreatePartyFragmentModule createPartyFragmentModule, j<LinkedGuestUtils> jVar, j<n> jVar2, j<FacilityUtils> jVar3, j<SelectLinkedGuestAdapter.Factory> jVar4, j<IneligibleGuestAdapter.Factory> jVar5) {
        this.module = createPartyFragmentModule;
        this.linkedGuestUtilsProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.facilityUtilsProvider = jVar3;
        this.selectLinkedGuestAdapterProvider = jVar4;
        this.ineligibleGuestAdapterProvider = jVar5;
    }

    public static CreatePartyFragmentModule_ProvideCreatePartyMainAdapterFactory$virtual_queue_lib_releaseFactory create(CreatePartyFragmentModule createPartyFragmentModule, j<LinkedGuestUtils> jVar, j<n> jVar2, j<FacilityUtils> jVar3, j<SelectLinkedGuestAdapter.Factory> jVar4, j<IneligibleGuestAdapter.Factory> jVar5) {
        return new CreatePartyFragmentModule_ProvideCreatePartyMainAdapterFactory$virtual_queue_lib_releaseFactory(createPartyFragmentModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static CreatePartyMainAdapter.Factory provideCreatePartyMainAdapterFactory$virtual_queue_lib_release(CreatePartyFragmentModule createPartyFragmentModule, LinkedGuestUtils linkedGuestUtils, n nVar, FacilityUtils facilityUtils, SelectLinkedGuestAdapter.Factory factory, IneligibleGuestAdapter.Factory factory2) {
        return (CreatePartyMainAdapter.Factory) i.e(createPartyFragmentModule.provideCreatePartyMainAdapterFactory$virtual_queue_lib_release(linkedGuestUtils, nVar, facilityUtils, factory, factory2));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CreatePartyMainAdapter.Factory m136get() {
        return provideCreatePartyMainAdapterFactory$virtual_queue_lib_release(this.module, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (n) this.parkAppConfigurationProvider.get(), (FacilityUtils) this.facilityUtilsProvider.get(), (SelectLinkedGuestAdapter.Factory) this.selectLinkedGuestAdapterProvider.get(), (IneligibleGuestAdapter.Factory) this.ineligibleGuestAdapterProvider.get());
    }
}
