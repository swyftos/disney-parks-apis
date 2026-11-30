package com.disney.wdpro.virtualqueue.ui.create_party;

import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.SelectLinkedGuestAdapter;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class TripsCreatePartyMainAdapter_Factory_Factory implements tk0.e<TripsCreatePartyMainAdapter.Factory> {
    private final j<FacilityUtils> facilityUtilsProvider;
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final j<SelectLinkedGuestAdapter.Factory> selectLinkedGuestAdapterFactoryProvider;
    private final j<TripsIneligibleGuestAdapter.Factory> tripsIneligibleGuestAdapterFactoryProvider;

    private TripsCreatePartyMainAdapter_Factory_Factory(j<LinkedGuestUtils> jVar, j<MAParkAppConfiguration> jVar2, j<FacilityUtils> jVar3, j<SelectLinkedGuestAdapter.Factory> jVar4, j<TripsIneligibleGuestAdapter.Factory> jVar5) {
        this.linkedGuestUtilsProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.facilityUtilsProvider = jVar3;
        this.selectLinkedGuestAdapterFactoryProvider = jVar4;
        this.tripsIneligibleGuestAdapterFactoryProvider = jVar5;
    }

    public static TripsCreatePartyMainAdapter_Factory_Factory create(j<LinkedGuestUtils> jVar, j<MAParkAppConfiguration> jVar2, j<FacilityUtils> jVar3, j<SelectLinkedGuestAdapter.Factory> jVar4, j<TripsIneligibleGuestAdapter.Factory> jVar5) {
        return new TripsCreatePartyMainAdapter_Factory_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static TripsCreatePartyMainAdapter.Factory newInstance(LinkedGuestUtils linkedGuestUtils, MAParkAppConfiguration mAParkAppConfiguration, FacilityUtils facilityUtils, SelectLinkedGuestAdapter.Factory factory, TripsIneligibleGuestAdapter.Factory factory2) {
        return new TripsCreatePartyMainAdapter.Factory(linkedGuestUtils, mAParkAppConfiguration, facilityUtils, factory, factory2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TripsCreatePartyMainAdapter.Factory m249get() {
        return newInstance((LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get(), (FacilityUtils) this.facilityUtilsProvider.get(), (SelectLinkedGuestAdapter.Factory) this.selectLinkedGuestAdapterFactoryProvider.get(), (TripsIneligibleGuestAdapter.Factory) this.tripsIneligibleGuestAdapterFactoryProvider.get());
    }
}
