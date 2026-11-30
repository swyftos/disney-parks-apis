package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.SelectLinkedGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.create_party.TripsCreatePartyMainAdapter;
import com.disney.wdpro.virtualqueue.ui.create_party.TripsIneligibleGuestAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class TripsCreatePartyFragmentModule_ProvideTripsCreatePartyMainAdapterFactory$virtual_queue_lib_releaseFactory implements e<TripsCreatePartyMainAdapter.Factory> {
    private final j<FacilityUtils> facilityUtilsProvider;
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final TripsCreatePartyFragmentModule module;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final j<SelectLinkedGuestAdapter.Factory> selectLinkedGuestAdapterProvider;
    private final j<TripsIneligibleGuestAdapter.Factory> tripsIneligibleGuestAdapterProvider;

    private TripsCreatePartyFragmentModule_ProvideTripsCreatePartyMainAdapterFactory$virtual_queue_lib_releaseFactory(TripsCreatePartyFragmentModule tripsCreatePartyFragmentModule, j<LinkedGuestUtils> jVar, j<MAParkAppConfiguration> jVar2, j<FacilityUtils> jVar3, j<SelectLinkedGuestAdapter.Factory> jVar4, j<TripsIneligibleGuestAdapter.Factory> jVar5) {
        this.module = tripsCreatePartyFragmentModule;
        this.linkedGuestUtilsProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.facilityUtilsProvider = jVar3;
        this.selectLinkedGuestAdapterProvider = jVar4;
        this.tripsIneligibleGuestAdapterProvider = jVar5;
    }

    public static TripsCreatePartyFragmentModule_ProvideTripsCreatePartyMainAdapterFactory$virtual_queue_lib_releaseFactory create(TripsCreatePartyFragmentModule tripsCreatePartyFragmentModule, j<LinkedGuestUtils> jVar, j<MAParkAppConfiguration> jVar2, j<FacilityUtils> jVar3, j<SelectLinkedGuestAdapter.Factory> jVar4, j<TripsIneligibleGuestAdapter.Factory> jVar5) {
        return new TripsCreatePartyFragmentModule_ProvideTripsCreatePartyMainAdapterFactory$virtual_queue_lib_releaseFactory(tripsCreatePartyFragmentModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static TripsCreatePartyMainAdapter.Factory provideTripsCreatePartyMainAdapterFactory$virtual_queue_lib_release(TripsCreatePartyFragmentModule tripsCreatePartyFragmentModule, LinkedGuestUtils linkedGuestUtils, MAParkAppConfiguration mAParkAppConfiguration, FacilityUtils facilityUtils, SelectLinkedGuestAdapter.Factory factory, TripsIneligibleGuestAdapter.Factory factory2) {
        return (TripsCreatePartyMainAdapter.Factory) i.e(tripsCreatePartyFragmentModule.provideTripsCreatePartyMainAdapterFactory$virtual_queue_lib_release(linkedGuestUtils, mAParkAppConfiguration, facilityUtils, factory, factory2));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TripsCreatePartyMainAdapter.Factory m153get() {
        return provideTripsCreatePartyMainAdapterFactory$virtual_queue_lib_release(this.module, (LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get(), (FacilityUtils) this.facilityUtilsProvider.get(), (SelectLinkedGuestAdapter.Factory) this.selectLinkedGuestAdapterProvider.get(), (TripsIneligibleGuestAdapter.Factory) this.tripsIneligibleGuestAdapterProvider.get());
    }
}
