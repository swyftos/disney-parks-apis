package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.ui.my_queues.PartyGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.my_queues.PartyListAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
public final class MyQueueFragmentModule_ProvidesPartyListAdapterFactory$virtual_queue_lib_releaseFactory implements e<PartyListAdapter.Factory> {
    private final MyQueueFragmentModule module;
    private final j<PartyGuestAdapter.Factory> partyGuestAdapterFactoryProvider;

    private MyQueueFragmentModule_ProvidesPartyListAdapterFactory$virtual_queue_lib_releaseFactory(MyQueueFragmentModule myQueueFragmentModule, j<PartyGuestAdapter.Factory> jVar) {
        this.module = myQueueFragmentModule;
        this.partyGuestAdapterFactoryProvider = jVar;
    }

    public static MyQueueFragmentModule_ProvidesPartyListAdapterFactory$virtual_queue_lib_releaseFactory create(MyQueueFragmentModule myQueueFragmentModule, j<PartyGuestAdapter.Factory> jVar) {
        return new MyQueueFragmentModule_ProvidesPartyListAdapterFactory$virtual_queue_lib_releaseFactory(myQueueFragmentModule, jVar);
    }

    public static PartyListAdapter.Factory providesPartyListAdapterFactory$virtual_queue_lib_release(MyQueueFragmentModule myQueueFragmentModule, PartyGuestAdapter.Factory factory) {
        return (PartyListAdapter.Factory) i.e(myQueueFragmentModule.providesPartyListAdapterFactory$virtual_queue_lib_release(factory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyListAdapter.Factory m42get() {
        return providesPartyListAdapterFactory$virtual_queue_lib_release(this.module, (PartyGuestAdapter.Factory) this.partyGuestAdapterFactoryProvider.get());
    }
}
