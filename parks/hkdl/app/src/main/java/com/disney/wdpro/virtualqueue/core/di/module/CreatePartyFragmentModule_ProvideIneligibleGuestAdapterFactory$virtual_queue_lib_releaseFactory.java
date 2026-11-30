package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.ui.common.IneligibleGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class CreatePartyFragmentModule_ProvideIneligibleGuestAdapterFactory$virtual_queue_lib_releaseFactory implements e<IneligibleGuestAdapter.Factory> {
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final CreatePartyFragmentModule module;

    private CreatePartyFragmentModule_ProvideIneligibleGuestAdapterFactory$virtual_queue_lib_releaseFactory(CreatePartyFragmentModule createPartyFragmentModule, j<LinkedGuestUtils> jVar) {
        this.module = createPartyFragmentModule;
        this.linkedGuestUtilsProvider = jVar;
    }

    public static CreatePartyFragmentModule_ProvideIneligibleGuestAdapterFactory$virtual_queue_lib_releaseFactory create(CreatePartyFragmentModule createPartyFragmentModule, j<LinkedGuestUtils> jVar) {
        return new CreatePartyFragmentModule_ProvideIneligibleGuestAdapterFactory$virtual_queue_lib_releaseFactory(createPartyFragmentModule, jVar);
    }

    public static IneligibleGuestAdapter.Factory provideIneligibleGuestAdapterFactory$virtual_queue_lib_release(CreatePartyFragmentModule createPartyFragmentModule, LinkedGuestUtils linkedGuestUtils) {
        return (IneligibleGuestAdapter.Factory) i.e(createPartyFragmentModule.provideIneligibleGuestAdapterFactory$virtual_queue_lib_release(linkedGuestUtils));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IneligibleGuestAdapter.Factory m137get() {
        return provideIneligibleGuestAdapterFactory$virtual_queue_lib_release(this.module, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
    }
}
