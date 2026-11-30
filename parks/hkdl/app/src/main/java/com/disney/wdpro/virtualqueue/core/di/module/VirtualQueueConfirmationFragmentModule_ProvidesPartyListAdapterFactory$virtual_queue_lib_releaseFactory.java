package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.ui.my_queues.PartyGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.my_queues.PartyListAdapter;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VirtualQueueConfirmationFragmentModule_ProvidesPartyListAdapterFactory$virtual_queue_lib_releaseFactory implements e<PartyListAdapter.Factory> {
    private final VirtualQueueConfirmationFragmentModule module;
    private final j<PartyGuestAdapter.Factory> partyGuestAdapterFactoryProvider;

    private VirtualQueueConfirmationFragmentModule_ProvidesPartyListAdapterFactory$virtual_queue_lib_releaseFactory(VirtualQueueConfirmationFragmentModule virtualQueueConfirmationFragmentModule, j<PartyGuestAdapter.Factory> jVar) {
        this.module = virtualQueueConfirmationFragmentModule;
        this.partyGuestAdapterFactoryProvider = jVar;
    }

    public static VirtualQueueConfirmationFragmentModule_ProvidesPartyListAdapterFactory$virtual_queue_lib_releaseFactory create(VirtualQueueConfirmationFragmentModule virtualQueueConfirmationFragmentModule, j<PartyGuestAdapter.Factory> jVar) {
        return new VirtualQueueConfirmationFragmentModule_ProvidesPartyListAdapterFactory$virtual_queue_lib_releaseFactory(virtualQueueConfirmationFragmentModule, jVar);
    }

    public static PartyListAdapter.Factory providesPartyListAdapterFactory$virtual_queue_lib_release(VirtualQueueConfirmationFragmentModule virtualQueueConfirmationFragmentModule, PartyGuestAdapter.Factory factory) {
        return (PartyListAdapter.Factory) i.e(virtualQueueConfirmationFragmentModule.providesPartyListAdapterFactory$virtual_queue_lib_release(factory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyListAdapter.Factory m177get() {
        return providesPartyListAdapterFactory$virtual_queue_lib_release(this.module, (PartyGuestAdapter.Factory) this.partyGuestAdapterFactoryProvider.get());
    }
}
