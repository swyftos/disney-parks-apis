package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.ui.my_queues.PartyGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.my_queues.PartyListAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
public final class DetailFragmentModule_ProvidesPartyListAdapterFactory$virtual_queue_lib_releaseFactory implements e<PartyListAdapter.Factory> {
    private final DetailFragmentModule module;
    private final j<PartyGuestAdapter.Factory> partyGuestAdapterFactoryProvider;

    private DetailFragmentModule_ProvidesPartyListAdapterFactory$virtual_queue_lib_releaseFactory(DetailFragmentModule detailFragmentModule, j<PartyGuestAdapter.Factory> jVar) {
        this.module = detailFragmentModule;
        this.partyGuestAdapterFactoryProvider = jVar;
    }

    public static DetailFragmentModule_ProvidesPartyListAdapterFactory$virtual_queue_lib_releaseFactory create(DetailFragmentModule detailFragmentModule, j<PartyGuestAdapter.Factory> jVar) {
        return new DetailFragmentModule_ProvidesPartyListAdapterFactory$virtual_queue_lib_releaseFactory(detailFragmentModule, jVar);
    }

    public static PartyListAdapter.Factory providesPartyListAdapterFactory$virtual_queue_lib_release(DetailFragmentModule detailFragmentModule, PartyGuestAdapter.Factory factory) {
        return (PartyListAdapter.Factory) i.e(detailFragmentModule.providesPartyListAdapterFactory$virtual_queue_lib_release(factory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyListAdapter.Factory m28get() {
        return providesPartyListAdapterFactory$virtual_queue_lib_release(this.module, (PartyGuestAdapter.Factory) this.partyGuestAdapterFactoryProvider.get());
    }
}
