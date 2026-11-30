package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.my_queues.PartyGuestAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VirtualQueueConfirmationFragmentModule_ProvidesPartyGuestAdapterFactory$virtual_queue_lib_releaseFactory implements e<PartyGuestAdapter.Factory> {
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final VirtualQueueConfirmationFragmentModule module;
    private final j<n> parkAppConfigurationProvider;

    private VirtualQueueConfirmationFragmentModule_ProvidesPartyGuestAdapterFactory$virtual_queue_lib_releaseFactory(VirtualQueueConfirmationFragmentModule virtualQueueConfirmationFragmentModule, j<n> jVar, j<LinkedGuestUtils> jVar2) {
        this.module = virtualQueueConfirmationFragmentModule;
        this.parkAppConfigurationProvider = jVar;
        this.linkedGuestUtilsProvider = jVar2;
    }

    public static VirtualQueueConfirmationFragmentModule_ProvidesPartyGuestAdapterFactory$virtual_queue_lib_releaseFactory create(VirtualQueueConfirmationFragmentModule virtualQueueConfirmationFragmentModule, j<n> jVar, j<LinkedGuestUtils> jVar2) {
        return new VirtualQueueConfirmationFragmentModule_ProvidesPartyGuestAdapterFactory$virtual_queue_lib_releaseFactory(virtualQueueConfirmationFragmentModule, jVar, jVar2);
    }

    public static PartyGuestAdapter.Factory providesPartyGuestAdapterFactory$virtual_queue_lib_release(VirtualQueueConfirmationFragmentModule virtualQueueConfirmationFragmentModule, n nVar, LinkedGuestUtils linkedGuestUtils) {
        return (PartyGuestAdapter.Factory) i.e(virtualQueueConfirmationFragmentModule.providesPartyGuestAdapterFactory$virtual_queue_lib_release(nVar, linkedGuestUtils));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyGuestAdapter.Factory m159get() {
        return providesPartyGuestAdapterFactory$virtual_queue_lib_release(this.module, (n) this.parkAppConfigurationProvider.get(), (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
    }
}
