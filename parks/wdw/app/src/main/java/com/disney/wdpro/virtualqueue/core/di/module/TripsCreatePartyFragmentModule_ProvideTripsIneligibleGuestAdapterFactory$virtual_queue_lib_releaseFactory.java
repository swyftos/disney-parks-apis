package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.create_party.TripsIneligibleGuestAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
public final class TripsCreatePartyFragmentModule_ProvideTripsIneligibleGuestAdapterFactory$virtual_queue_lib_releaseFactory implements e<TripsIneligibleGuestAdapter.Factory> {
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final TripsCreatePartyFragmentModule module;

    private TripsCreatePartyFragmentModule_ProvideTripsIneligibleGuestAdapterFactory$virtual_queue_lib_releaseFactory(TripsCreatePartyFragmentModule tripsCreatePartyFragmentModule, j<LinkedGuestUtils> jVar) {
        this.module = tripsCreatePartyFragmentModule;
        this.linkedGuestUtilsProvider = jVar;
    }

    public static TripsCreatePartyFragmentModule_ProvideTripsIneligibleGuestAdapterFactory$virtual_queue_lib_releaseFactory create(TripsCreatePartyFragmentModule tripsCreatePartyFragmentModule, j<LinkedGuestUtils> jVar) {
        return new TripsCreatePartyFragmentModule_ProvideTripsIneligibleGuestAdapterFactory$virtual_queue_lib_releaseFactory(tripsCreatePartyFragmentModule, jVar);
    }

    public static TripsIneligibleGuestAdapter.Factory provideTripsIneligibleGuestAdapterFactory$virtual_queue_lib_release(TripsCreatePartyFragmentModule tripsCreatePartyFragmentModule, LinkedGuestUtils linkedGuestUtils) {
        return (TripsIneligibleGuestAdapter.Factory) i.e(tripsCreatePartyFragmentModule.provideTripsIneligibleGuestAdapterFactory$virtual_queue_lib_release(linkedGuestUtils));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TripsIneligibleGuestAdapter.Factory m57get() {
        return provideTripsIneligibleGuestAdapterFactory$virtual_queue_lib_release(this.module, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
    }
}
