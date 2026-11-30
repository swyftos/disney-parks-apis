package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.my_queues.PartyGuestAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class MyQueueFragmentModule_ProvidesPartyGuestAdapterFactory$virtual_queue_lib_releaseFactory implements e<PartyGuestAdapter.Factory> {
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final MyQueueFragmentModule module;
    private final j<n> parkAppConfigurationProvider;

    private MyQueueFragmentModule_ProvidesPartyGuestAdapterFactory$virtual_queue_lib_releaseFactory(MyQueueFragmentModule myQueueFragmentModule, j<n> jVar, j<LinkedGuestUtils> jVar2) {
        this.module = myQueueFragmentModule;
        this.parkAppConfigurationProvider = jVar;
        this.linkedGuestUtilsProvider = jVar2;
    }

    public static MyQueueFragmentModule_ProvidesPartyGuestAdapterFactory$virtual_queue_lib_releaseFactory create(MyQueueFragmentModule myQueueFragmentModule, j<n> jVar, j<LinkedGuestUtils> jVar2) {
        return new MyQueueFragmentModule_ProvidesPartyGuestAdapterFactory$virtual_queue_lib_releaseFactory(myQueueFragmentModule, jVar, jVar2);
    }

    public static PartyGuestAdapter.Factory providesPartyGuestAdapterFactory$virtual_queue_lib_release(MyQueueFragmentModule myQueueFragmentModule, n nVar, LinkedGuestUtils linkedGuestUtils) {
        return (PartyGuestAdapter.Factory) i.e(myQueueFragmentModule.providesPartyGuestAdapterFactory$virtual_queue_lib_release(nVar, linkedGuestUtils));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyGuestAdapter.Factory m138get() {
        return providesPartyGuestAdapterFactory$virtual_queue_lib_release(this.module, (n) this.parkAppConfigurationProvider.get(), (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
    }
}
